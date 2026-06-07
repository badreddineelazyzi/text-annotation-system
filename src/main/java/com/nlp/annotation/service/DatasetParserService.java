package com.nlp.annotation.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nlp.annotation.domain.entity.Dataset;
import com.nlp.annotation.domain.entity.TextPair;
import com.nlp.annotation.repository.TextPairRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Parses uploaded CSV and JSON files into TextPair entities.
 * <p>
 * Supported formats:
 * <ul>
 *   <li><b>CSV single text</b>: columns {@code text} (or {@code id,text})</li>
 *   <li><b>CSV text pair</b>: columns {@code text1,text2} (or {@code id,text1,text2})</li>
 *   <li><b>JSON single text</b>: array of objects with field {@code text}</li>
 *   <li><b>JSON text pair</b>: array of objects with fields {@code text1,text2}</li>
 * </ul>
 * The parser auto-detects the format (single vs pair) from the columns/fields present.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DatasetParserService {

    private final TextPairRepository textPairRepository;
    private final ObjectMapper objectMapper;

    /**
     * Parses the file at the given input stream and persists TextPair entities linked to the dataset.
     *
     * @param inputStream the file content stream
     * @param extension   file extension ("csv" or "json")
     * @param dataset     the parent Dataset entity (must be persisted)
     * @return the number of text pairs parsed and saved
     */
    @Transactional
    public int parseAndPersist(InputStream inputStream, String extension, Dataset dataset) throws IOException {
        List<TextPair> pairs;

        if ("csv".equalsIgnoreCase(extension)) {
            pairs = parseCsv(inputStream, dataset);
        } else if ("json".equalsIgnoreCase(extension)) {
            pairs = parseJson(inputStream, dataset);
        } else {
            throw new IllegalArgumentException("Unsupported file format: " + extension);
        }

        if (pairs.isEmpty()) {
            throw new IllegalArgumentException("The file contains no data rows. Please check the file content.");
        }

        textPairRepository.saveAll(pairs);
        log.info("Parsed and saved {} text pairs for dataset '{}' (id={})",
                pairs.size(), dataset.getName(), dataset.getId());
        return pairs.size();
    }

    // ──────────────────────────────────────────────
    //  CSV PARSING
    // ──────────────────────────────────────────────

    private List<TextPair> parseCsv(InputStream inputStream, Dataset dataset) throws IOException {
        List<TextPair> pairs = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {

            // Read and parse header
            String headerLine = reader.readLine();
            if (headerLine == null || headerLine.isBlank()) {
                throw new IllegalArgumentException("CSV file is empty or has no header row.");
            }

            String[] headers = splitCsvLine(headerLine);
            // Normalize headers to lowercase and trim
            for (int i = 0; i < headers.length; i++) {
                headers[i] = headers[i].trim().toLowerCase().replace("\"", "");
            }

            // Detect format: find column indices
            int text1Col = findColumnIndex(headers, "text1");
            int text2Col = findColumnIndex(headers, "text2");
            int textCol = findColumnIndex(headers, "text");

            boolean isPairFormat;
            if (text1Col >= 0 && text2Col >= 0) {
                isPairFormat = true;
                log.info("CSV detected as PAIR format (text1, text2)");
            } else if (textCol >= 0) {
                isPairFormat = false;
                text1Col = textCol; // Use 'text' column as text1
                log.info("CSV detected as SINGLE format (text)");
            } else {
                throw new IllegalArgumentException(
                        "CSV header must contain 'text' (single text) or 'text1' and 'text2' (text pair). " +
                        "Found columns: " + String.join(", ", headers));
            }

            // Parse data rows
            String line;
            int lineNum = 1;
            while ((line = reader.readLine()) != null) {
                lineNum++;
                if (line.isBlank()) continue;

                String[] columns = splitCsvLine(line);

                String t1 = getColumnValue(columns, text1Col, lineNum);
                if (t1 == null || t1.isBlank()) continue; // Skip empty rows

                String t2 = null;
                if (isPairFormat) {
                    t2 = getColumnValue(columns, text2Col, lineNum);
                }

                pairs.add(TextPair.builder()
                        .text1(t1.trim())
                        .text2(t2 != null ? t2.trim() : null)
                        .dataset(dataset)
                        .build());
            }
        }

        return pairs;
    }

    // ──────────────────────────────────────────────
    //  JSON PARSING
    // ──────────────────────────────────────────────

    private List<TextPair> parseJson(InputStream inputStream, Dataset dataset) throws IOException {
        List<TextPair> pairs = new ArrayList<>();

        List<Map<String, Object>> records;
        try {
            records = objectMapper.readValue(inputStream, new TypeReference<>() {});
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid JSON format. Expected an array of objects. Error: " + e.getMessage());
        }

        if (records == null || records.isEmpty()) {
            throw new IllegalArgumentException("JSON file contains no records.");
        }

        // Detect format from first record
        Map<String, Object> first = records.get(0);
        boolean isPairFormat = first.containsKey("text1") && first.containsKey("text2");
        boolean isSingleFormat = first.containsKey("text");

        if (!isPairFormat && !isSingleFormat) {
            throw new IllegalArgumentException(
                    "JSON objects must contain 'text' (single) or 'text1'/'text2' (pair). " +
                    "Found keys: " + String.join(", ", first.keySet()));
        }

        log.info("JSON detected as {} format", isPairFormat ? "PAIR" : "SINGLE");

        for (int i = 0; i < records.size(); i++) {
            Map<String, Object> record = records.get(i);

            String t1;
            String t2 = null;

            if (isPairFormat) {
                t1 = getStringValue(record, "text1", i + 1);
                t2 = getStringValue(record, "text2", i + 1);
            } else {
                t1 = getStringValue(record, "text", i + 1);
            }

            if (t1 == null || t1.isBlank()) continue; // Skip empty

            pairs.add(TextPair.builder()
                    .text1(t1.trim())
                    .text2(t2 != null ? t2.trim() : null)
                    .dataset(dataset)
                    .build());
        }

        return pairs;
    }

    // ──────────────────────────────────────────────
    //  PRIVATE HELPERS
    // ──────────────────────────────────────────────

    /**
     * Simple CSV line splitter that handles quoted fields containing commas.
     */
    private String[] splitCsvLine(String line) {
        List<String> fields = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder current = new StringBuilder();

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                fields.add(current.toString());
                current = new StringBuilder();
            } else {
                current.append(c);
            }
        }
        fields.add(current.toString());

        return fields.toArray(new String[0]);
    }

    private int findColumnIndex(String[] headers, String name) {
        for (int i = 0; i < headers.length; i++) {
            if (headers[i].equals(name)) return i;
        }
        return -1;
    }

    private String getColumnValue(String[] columns, int index, int lineNum) {
        if (index < 0 || index >= columns.length) {
            log.warn("CSV line {} has fewer columns than expected (expected index {})", lineNum, index);
            return null;
        }
        String value = columns[index].trim();
        // Strip surrounding quotes
        if (value.startsWith("\"") && value.endsWith("\"") && value.length() >= 2) {
            value = value.substring(1, value.length() - 1);
        }
        return value;
    }

    private String getStringValue(Map<String, Object> record, String key, int index) {
        Object value = record.get(key);
        if (value == null) return null;
        return value.toString();
    }
}
