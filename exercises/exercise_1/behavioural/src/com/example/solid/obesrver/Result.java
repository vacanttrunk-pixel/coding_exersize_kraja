package com.example.solid.obesrver;

import java.time.Instant;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/**
 * Immutable domain object representing published exam results.
 * Single responsibility: just holds result data.
 */
public final class Result {
    private final String examName;
    private final Map<String, Integer> marksByStudentId;
    private final Instant publishedAt;

    public Result(String examName, Map<String, Integer> marksByStudentId) {
        this.examName = Objects.requireNonNull(examName, "examName");
        this.marksByStudentId = Collections.unmodifiableMap(Objects.requireNonNull(marksByStudentId, "marks"));
        this.publishedAt = Instant.now();
    }

    public String getExamName() { return examName; }
    public Map<String, Integer> getMarksByStudentId() { return marksByStudentId; }
    public Instant getPublishedAt() { return publishedAt; }
}