package com.nlp.annotation.repository;

import com.nlp.annotation.domain.entity.TrainingRun;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrainingRunRepository extends JpaRepository<TrainingRun, Long> {
}
