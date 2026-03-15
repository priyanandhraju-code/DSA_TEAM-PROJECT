package main;

import auth.AuthenticationService;
import admin.AdminService;
import exam.ResponseLog;
import evaluation.EvaluationStack;
import queue.LoginQueue;
import queue.ProctorAssignment;
import alerts.CheatingAlertSystem;
import exam.ExamDeadlineManager;

import model.Question;
import model.Exam;

import java.util.*;

public class ExamSecureApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AuthenticationService auth = new AuthenticationService();
        AdminService admin = new AdminService();

        System.out.println("===== ExamSecure System =====");


        // STUDENT REGISTRATION
        System.out.println("\n--- Student Registration ---");

        System.out.print("Enter Student ID: ");
        String studentId = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        auth.register(studentId,password);

        System.out.println("Registration Successful");


        // LOGIN QUEUE
        LoginQueue loginQueue = new LoginQueue();
        loginQueue.addCandidate(studentId);

        System.out.println("\nProcessing Login Queue...");
        loginQueue.processQueue();


        // STUDENT LOGIN
        System.out.println("\n--- Student Login ---");

        System.out.print("Enter ID: ");
        String loginId = sc.nextLine();

        System.out.print("Enter Password: ");
        String loginPass = sc.nextLine();

        if(!auth.login(loginId,loginPass)){

            System.out.println("Login Failed");
            return;
        }

        System.out.println("Login Successful");


        // ADMIN CREATES QUESTION BANK
        System.out.println("\n--- Admin Creating Question Bank ---");

        admin.addQuestionToBank(new Question(1,"What is Java?"));
        admin.addQuestionToBank(new Question(2,"Explain Stack"));
        admin.addQuestionToBank(new Question(3,"Define Hashing"));
        admin.addQuestionToBank(new Question(4,"Explain Queue"));
        admin.addQuestionToBank(new Question(5,"Explain LinkedList"));

        admin.showQuestionBank();


        // ADMIN SELECTS QUESTIONS
        System.out.print("\nHow many questions for exam: ");
        int n = sc.nextInt();

        List<Question> selectedQuestions = new ArrayList<>();

        for(int i=0;i<n;i++){

            System.out.print("Select Question ID: ");
            int qid = sc.nextInt();

            Question q = admin.getQuestionById(qid);

            if(q != null){
                selectedQuestions.add(q);
            }
        }

        sc.nextLine();


        // ADMIN SCHEDULES EXAM
        System.out.print("\nEnter Exam Start Time: ");
        String time = sc.nextLine();

        Exam exam = admin.scheduleExam("EX101","DSA Exam",time,selectedQuestions);

        System.out.println("Exam Scheduled Successfully");


        // PRIORITY QUEUE → EXAM DEADLINES
        ExamDeadlineManager deadlineManager = new ExamDeadlineManager();

        deadlineManager.addExam(exam);

        // add extra exams to test priority queue
        deadlineManager.addExam(new Exam("EX102","DBMS","11:00",3,selectedQuestions));
        deadlineManager.addExam(new Exam("EX103","OS","12:00",8,selectedQuestions));

        deadlineManager.processDeadlines();


        // PROCTOR ASSIGNMENT
        ProctorAssignment proctor = new ProctorAssignment();

        System.out.println("\nProctor Assigned: " + proctor.assignProctor());


        // EXAM START
        System.out.println("\n--- Exam Started ---");

        exam.displayExamDetails();


        // STUDENT ANSWERS
        ResponseLog log = new ResponseLog();

        System.out.println("\nWrite Your Answers:");

        for(Question q : exam.getQuestions()){

            System.out.println(q.getQuestionText());

            String ans = sc.nextLine();

            log.addResponse(ans);
        }


        // SUBMISSION
        System.out.println("\nExam Submitted Successfully");

        log.showResponses();


        // CHEATING ALERT SYSTEM
        CheatingAlertSystem alertSystem = new CheatingAlertSystem();

        alertSystem.addAlert(5);
        alertSystem.addAlert(9);
        alertSystem.addAlert(2);

        alertSystem.processAlerts();


        // ADMIN EVALUATION
        System.out.println("\n--- Admin Evaluation Panel ---");

        EvaluationStack evaluation = new EvaluationStack();

        for(int i=0;i<exam.getQuestions().size();i++){

            System.out.print("Enter marks for Question " + (i+1) + ": ");

            int marks = sc.nextInt();

            evaluation.addMarks(marks);
        }

        evaluation.showMarks();


        // UNDO EVALUATION
        while(true){

            System.out.println("\nAdmin Options");
            System.out.println("1 Undo Last Evaluation");
            System.out.println("2 View Marks Stack");
            System.out.println("3 Finish Evaluation");

            int choice = sc.nextInt();

            if(choice == 1){

                evaluation.undoLastEvaluation();

            }
            else if(choice == 2){

                evaluation.showMarks();

            }
            else if(choice == 3){

                break;
            }
        }

        System.out.println("\nEvaluation Completed");

        sc.close();
    }
}