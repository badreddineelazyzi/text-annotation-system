package com.nlp.annotation.domain.dto;

import java.time.LocalDateTime;

/**
 * Lightweight projection carrying annotator profile data
 * plus the count of tasks assigned to them.
 */
public record AnnotatorDto(
    Long id,
    String username,
    String email,
    LocalDateTime createdAt,
    long taskCount
) {}
