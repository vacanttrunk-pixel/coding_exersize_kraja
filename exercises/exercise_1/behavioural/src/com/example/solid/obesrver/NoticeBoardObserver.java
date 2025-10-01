package com.example.solid.obesrver;

import java.util.DoubleSummaryStatistics;

/**
 * Concrete observer summarizing class statistics.
 * Single responsibility: compute and display summary stats.
 */
public class NoticeBoardObserver implements ResultObserver {
    private final String boardId;

    public NoticeBoardObserver(String boardId) {
        this.boardId = boardId;
    }

    @Override
    public void update(Result result) {
        DoubleSummaryStatistics stats = result.getMarksByStudentId().values()
                .stream()
                .mapToDouble(Integer::doubleValue)
                .summaryStatistics();
        System.out.printf("[NoticeBoard:%s] %s -> Avg: %.2f, Min: %.0f, Max: %.0f%n",
                boardId, result.getExamName(), stats.getAverage(), stats.getMin(), stats.getMax());
    }

    @Override
    public String observerId() {
        return "NoticeBoard-" + boardId;
    }
}
