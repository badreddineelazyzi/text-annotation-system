package com.nlp.annotation.repository;

import com.nlp.annotation.domain.entity.AnnotationTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnnotationTaskRepository extends JpaRepository<AnnotationTask, Long> {
}
