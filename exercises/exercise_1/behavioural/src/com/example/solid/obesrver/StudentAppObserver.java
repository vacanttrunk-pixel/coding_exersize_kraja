package com.example.solid.obesrver;


/**
 * Concrete observer showing single responsibility: display student-specific result.
 * Liskov-friendly: respects ResultObserver contract.
 */
public class StudentAppObserver implements ResultObserver {
    private final String studentId;

    public StudentAppObserver(String studentId) {
        this.studentId = studentId;
    }

    @Override
    public void update(Result result) {
        Integer marks = result.getMarksByStudentId().get(studentId);
        if (marks == null) {
            System.out.println("[StudentApp:" + studentId + "] No record found for " + result.getExamName());
        } else {
            System.out.println("[StudentApp:" + studentId + "] You scored: " + marks + " in " + result.getExamName());
        }
    }

    @Override
    public String observerId() {
        return "StudentApp-" + studentId;
    }
}