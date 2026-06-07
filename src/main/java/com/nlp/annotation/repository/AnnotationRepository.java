package com.nlp.annotation.repository;

import com.nlp.annotation.domain.entity.Annotation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AnnotationRepository extends JpaRepository<Annotation, Long> {

    @Modifying
    @Query("UPDATE Annotation a SET a.annotator = null WHERE a.annotator.id = :annotatorId")
    void nullifyAnnotatorByAnnotatorId(@Param("annotatorId") Long annotatorId);

    @Modifying
    @Query("DELETE FROM Annotation a WHERE a.task.dataset.id = :datasetId")
    void deleteByDatasetId(@Param("datasetId") Long datasetId);
}
