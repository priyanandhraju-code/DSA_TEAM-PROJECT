package admin;

import model.Question;
import model.Exam;

import java.util.ArrayList;
import java.util.List;

public class AdminService {

    private List<Question> questionBank = new ArrayList<>();


    // Add question to question bank
    public void addQuestionToBank(Question q) {

        questionBank.add(q);
    }


    // Show all questions in bank
    public void showQuestionBank() {

        System.out.println("\nAvailable Questions:");

        for (Question q : questionBank) {

            System.out.println(q.getId() + " " + q.getQuestionText());
        }
    }


    // Get question by ID
    public Question getQuestionById(int id) {

        for (Question q : questionBank) {

            if (q.getId() == id) {

                return q;
            }
        }

        return null;
    }


    // Schedule exam
    public Exam scheduleExam(String id, String title, String time, List<Question> questions) {

        int remainingTime = 10; // Example duration for exam (minutes)

        return new Exam(id, title, time, remainingTime, questions);
    }

}