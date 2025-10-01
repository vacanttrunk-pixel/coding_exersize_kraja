package com.example.solid.obesrver;

/**
 * Concrete observer for parents; single responsibility is to notify parents about their child's result.
 */
public class ParentsAppObserver implements ResultObserver {
    private final String parentId;
    private final String childStudentId;

    public ParentsAppObserver(String parentId, String childStudentId) {
        this.parentId = parentId;
        this.childStudentId = childStudentId;
    }

    public void update(Result result) {
        Integer marks = result.getMarksByStudentId().get(childStudentId);
        System.out.println("[ParentsApp:" + parentId + "] Child(" + childStudentId + ") -> " +
                (marks == null ? "N/A" : marks) + " for " + result.getExamName());
    }

    @Override
    public String observerId() {
        return "ParentsApp-" + parentId;
    }
}
