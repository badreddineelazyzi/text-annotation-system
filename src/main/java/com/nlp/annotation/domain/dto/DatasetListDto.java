package com.nlp.annotation.domain.dto;

import java.time.LocalDateTime;

/**
 * DTO for the dataset list view, including computed statistics.
 *
 * @param id              dataset ID
 * @param name            dataset display name
 * @param description     optional description
 * @param classesList     semicolon-separated classification classes
 * @param createdAt       creation timestamp
 * @param textCount       number of text pairs in this dataset
 * @param annotatorCount  number of distinct annotators assigned
 * @param completedTasks  number of tasks with status COMPLETED
 * @param totalTasks      total number of annotation tasks
 */
public record DatasetListDto(
        Long id,
        String name,
        String description,
        String classesList,
        LocalDateTime createdAt,
        long textCount,
        long annotatorCount,
        long completedTasks,
        long totalTasks
) {
    /**
     * Returns the annotation progress as a percentage (0–100).
     */
    public int progressPercent() {
        if (totalTasks == 0) return 0;
        return (int) Math.round((double) completedTasks / totalTasks * 100);
    }
}
