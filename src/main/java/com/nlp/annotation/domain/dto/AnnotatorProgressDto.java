package com.nlp.annotation.domain.dto;

/**
 * DTO for showing per-annotator progress within a dataset detail page.
 *
 * @param annotatorId    the annotator's user ID
 * @param username       the annotator's username
 * @param totalTasks     total tasks assigned to this annotator for this dataset
 * @param completedTasks tasks completed by this annotator for this dataset
 */
public record AnnotatorProgressDto(
        Long annotatorId,
        String username,
        long totalTasks,
        long completedTasks
) {
    public int progressPercent() {
        if (totalTasks == 0) return 0;
        return (int) Math.round((double) completedTasks / totalTasks * 100);
    }
}
