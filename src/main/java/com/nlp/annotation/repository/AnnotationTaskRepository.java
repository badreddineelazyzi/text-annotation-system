package com.nlp.annotation.repository;

import com.nlp.annotation.domain.entity.AnnotationTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AnnotationTaskRepository extends JpaRepository<AnnotationTask, Long> {
    long countByAnnotatorId(Long annotatorId);

    @Modifying
    @Query("UPDATE AnnotationTask t SET t.annotator = null WHERE t.annotator.id = :annotatorId")
    void nullifyAnnotatorByAnnotatorId(@Param("annotatorId") Long annotatorId);
}
