package model;

import java.util.List;

public class Exam {

    private String examId;
    private String examTitle;
    private String startTime;
    private int remainingTime;
    private List<Question> questions;

    public Exam(String examId, String examTitle, String startTime,
                int remainingTime, List<Question> questions) {

        this.examId = examId;
        this.examTitle = examTitle;
        this.startTime = startTime;
        this.remainingTime = remainingTime;
        this.questions = questions;
    }

    public String getExamTitle() {
        return examTitle;
    }

    public int getRemainingTime() {
        return remainingTime;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void displayExamDetails() {

        System.out.println("\nExam: " + examTitle);
        System.out.println("Start Time: " + startTime);

        System.out.println("\nQuestions:");

        for (Question q : questions) {
            System.out.println(q.getQuestionText());
        }
    }
}