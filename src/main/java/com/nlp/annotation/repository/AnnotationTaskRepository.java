package com.nlp.annotation.repository;

import com.nlp.annotation.domain.entity.AnnotationTask;
import com.nlp.annotation.domain.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnnotationTaskRepository extends JpaRepository<AnnotationTask, Long> {
    long countByAnnotatorId(Long annotatorId);

    long countByDatasetId(Long datasetId);

    long countByDatasetIdAndStatus(Long datasetId, TaskStatus status);

    @Query("SELECT COUNT(DISTINCT t.annotator.id) FROM AnnotationTask t WHERE t.dataset.id = :datasetId AND t.annotator IS NOT NULL")
    long countDistinctAnnotatorsByDatasetId(@Param("datasetId") Long datasetId);

    // Per-annotator stats within a dataset
    @Query("SELECT DISTINCT t.annotator.id FROM AnnotationTask t WHERE t.dataset.id = :datasetId AND t.annotator IS NOT NULL")
    List<Long> findDistinctAnnotatorIdsByDatasetId(@Param("datasetId") Long datasetId);

    long countByDatasetIdAndAnnotatorId(Long datasetId, Long annotatorId);

    long countByDatasetIdAndAnnotatorIdAndStatus(Long datasetId, Long annotatorId, TaskStatus status);

    // Unassign annotator from a specific dataset (preserve annotations)
    @Modifying
    @Query("UPDATE AnnotationTask t SET t.annotator = null WHERE t.dataset.id = :datasetId AND t.annotator.id = :annotatorId")
    void nullifyAnnotatorByDatasetIdAndAnnotatorId(@Param("datasetId") Long datasetId, @Param("annotatorId") Long annotatorId);

    // Global unassign (used when deleting annotator account)
    @Modifying
    @Query("UPDATE AnnotationTask t SET t.annotator = null WHERE t.annotator.id = :annotatorId")
    void nullifyAnnotatorByAnnotatorId(@Param("annotatorId") Long annotatorId);

    // Cascade delete tasks for a dataset
    void deleteByDatasetId(Long datasetId);
}
