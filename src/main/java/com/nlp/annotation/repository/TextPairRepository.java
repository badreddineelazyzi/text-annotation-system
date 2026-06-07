package com.nlp.annotation.repository;

import com.nlp.annotation.domain.entity.TextPair;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TextPairRepository extends JpaRepository<TextPair, Long> {
    long countByDatasetId(Long datasetId);

    Page<TextPair> findByDatasetId(Long datasetId, Pageable pageable);

    void deleteByDatasetId(Long datasetId);
}
