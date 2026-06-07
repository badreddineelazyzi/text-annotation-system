package com.nlp.annotation.service;

import com.nlp.annotation.domain.dto.AnnotatorProgressDto;
import com.nlp.annotation.domain.dto.DatasetListDto;
import com.nlp.annotation.domain.entity.Dataset;
import com.nlp.annotation.domain.entity.TextPair;
import com.nlp.annotation.domain.enums.TaskStatus;
import com.nlp.annotation.repository.AnnotationRepository;
import com.nlp.annotation.repository.AnnotationTaskRepository;
import com.nlp.annotation.repository.DatasetRepository;
import com.nlp.annotation.repository.TextPairRepository;
import com.nlp.annotation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Service layer for Dataset management.
 * Handles file storage and dataset CRUD operations.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DatasetService {

    private final DatasetRepository datasetRepository;
    private final DatasetParserService parserService;
    private final TextPairRepository textPairRepository;
    private final AnnotationTaskRepository annotationTaskRepository;
    private final AnnotationRepository annotationRepository;
    private final UserRepository userRepository;

    @Value("${app.upload.dir:uploads/datasets}")
    private String uploadDir;

    // ──────────────────────────────────────────────
    //  CREATE
    // ──────────────────────────────────────────────

    /**
     * Creates a new dataset: stores the uploaded file on disk and persists the metadata.
     *
     * @param name        dataset display name
     * @param description optional description
     * @param classesList semicolon-separated classification classes (e.g. "positive;negative")
     * @param file        uploaded CSV or JSON file
     * @return the persisted Dataset entity
     * @throws IOException if file storage fails
     * @throws IllegalArgumentException if file is empty or has invalid extension
     */
    @Transactional
    public Dataset createDataset(String name, String description, String classesList,
                                 MultipartFile file) throws IOException {

        // Validate file
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is required. Please upload a CSV or JSON file.");
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.isBlank()) {
            throw new IllegalArgumentException("File name is invalid.");
        }

        String extension = getFileExtension(originalFilename).toLowerCase();
        if (!extension.equals("csv") && !extension.equals("json")) {
            throw new IllegalArgumentException("Unsupported file format '" + extension + "'. Only CSV and JSON files are accepted.");
        }

        // Validate classes
        if (classesList == null || classesList.trim().isEmpty()) {
            throw new IllegalArgumentException("At least one classification class is required.");
        }

        // Store file on disk
        String storedFilename = UUID.randomUUID() + "." + extension;
        Path uploadPath = Paths.get(uploadDir);
        Files.createDirectories(uploadPath);
        Path filePath = uploadPath.resolve(storedFilename);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        log.info("Stored uploaded file '{}' as '{}'", originalFilename, filePath);

        // Persist dataset metadata
        Dataset dataset = Dataset.builder()
                .name(name.trim())
                .description(description != null ? description.trim() : null)
                .classesList(classesList.trim())
                .filePath(filePath.toString())
                .build();

        Dataset saved = datasetRepository.save(dataset);
        log.info("Created dataset '{}' (id={}, file={})", saved.getName(), saved.getId(), storedFilename);

        // Parse the uploaded file and persist TextPair entities
        try (var parseStream = Files.newInputStream(filePath)) {
            int count = parserService.parseAndPersist(parseStream, extension, saved);
            log.info("Parsed {} text entries from '{}'", count, originalFilename);
        }

        return saved;
    }

    // ──────────────────────────────────────────────
    //  READ
    // ──────────────────────────────────────────────

    public List<Dataset> findAll() {
        return datasetRepository.findAll();
    }

    /**
     * Returns all datasets with computed statistics for the list view.
     */
    public List<DatasetListDto> getDatasetsList() {
        return datasetRepository.findAll().stream()
                .map(ds -> {
                    long textCount = textPairRepository.countByDatasetId(ds.getId());
                    long totalTasks = annotationTaskRepository.countByDatasetId(ds.getId());
                    long completedTasks = annotationTaskRepository.countByDatasetIdAndStatus(ds.getId(), TaskStatus.COMPLETED);
                    long annotatorCount = annotationTaskRepository.countDistinctAnnotatorsByDatasetId(ds.getId());
                    return new DatasetListDto(
                            ds.getId(), ds.getName(), ds.getDescription(),
                            ds.getClassesList(), ds.getCreatedAt(),
                            textCount, annotatorCount, completedTasks, totalTasks
                    );
                })
                .toList();
    }

    public Optional<Dataset> findById(Long id) {
        return datasetRepository.findById(id);
    }

    /**
     * Returns a paginated list of text pairs for a given dataset.
     */
    public Page<TextPair> getTextPairsPage(Long datasetId, int page, int size) {
        return textPairRepository.findByDatasetId(datasetId, PageRequest.of(page, size));
    }

    /**
     * Returns per-annotator progress stats for a given dataset.
     */
    public List<AnnotatorProgressDto> getAnnotatorProgress(Long datasetId) {
        List<Long> annotatorIds = annotationTaskRepository.findDistinctAnnotatorIdsByDatasetId(datasetId);
        return annotatorIds.stream()
                .map(annotatorId -> {
                    String username = userRepository.findById(annotatorId)
                            .map(u -> u.getUsername())
                            .orElse("Unknown");
                    long total = annotationTaskRepository.countByDatasetIdAndAnnotatorId(datasetId, annotatorId);
                    long completed = annotationTaskRepository.countByDatasetIdAndAnnotatorIdAndStatus(datasetId, annotatorId, TaskStatus.COMPLETED);
                    return new AnnotatorProgressDto(annotatorId, username, total, completed);
                })
                .toList();
    }

    // ──────────────────────────────────────────────
    //  UPDATE
    // ──────────────────────────────────────────────

    /**
     * Unassigns an annotator from a dataset by nullifying the FK.
     * Existing annotations are preserved.
     */
    @Transactional
    public void unassignAnnotator(Long datasetId, Long annotatorId) {
        annotationTaskRepository.nullifyAnnotatorByDatasetIdAndAnnotatorId(datasetId, annotatorId);
        log.info("Unassigned annotator id={} from dataset id={}", annotatorId, datasetId);
    }

    // ──────────────────────────────────────────────
    //  DELETE
    // ──────────────────────────────────────────────

    /**
     * Deletes a dataset and all associated data in the correct order:
     * 1. Annotations (linked to tasks)
     * 2. Annotation tasks
     * 3. Text pairs
     * 4. Dataset entity
     * 5. Uploaded file from disk
     */
    @Transactional
    public void deleteDataset(Long datasetId) {
        Dataset dataset = datasetRepository.findById(datasetId)
                .orElseThrow(() -> new IllegalArgumentException("Dataset not found with id: " + datasetId));

        String datasetName = dataset.getName();
        String filePath = dataset.getFilePath();

        // 1. Delete annotations linked to this dataset's tasks
        annotationRepository.deleteByDatasetId(datasetId);

        // 2. Delete annotation tasks
        annotationTaskRepository.deleteByDatasetId(datasetId);

        // 3. Delete text pairs
        textPairRepository.deleteByDatasetId(datasetId);

        // 4. Delete dataset entity
        datasetRepository.delete(dataset);

        // 5. Delete uploaded file from disk
        if (filePath != null && !filePath.isBlank()) {
            try {
                Path path = Paths.get(filePath);
                if (Files.exists(path)) {
                    Files.delete(path);
                    log.info("Deleted uploaded file: {}", filePath);
                }
            } catch (IOException e) {
                log.warn("Failed to delete uploaded file '{}': {}", filePath, e.getMessage());
                // Don't throw — DB cleanup is more important
            }
        }

        log.info("Deleted dataset '{}' (id={}) and all associated data", datasetName, datasetId);
    }

    // ──────────────────────────────────────────────
    //  PRIVATE HELPERS
    // ──────────────────────────────────────────────

    private String getFileExtension(String filename) {
        int lastDot = filename.lastIndexOf('.');
        if (lastDot < 0) {
            return "";
        }
        return filename.substring(lastDot + 1);
    }
}
