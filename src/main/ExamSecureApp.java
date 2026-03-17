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
        LoginQueue loginQueue = new LoginQueue();

        System.out.println("===== ExamSecure System =====");


        // SIMULATE MULTIPLE USERS
        System.out.println("\nSimulating multiple student logins...");

        for(int i = 1; i <= 10; i++){
            loginQueue.addCandidate("Student" + i);
        }

        loginQueue.processQueue();


        // STUDENT REGISTRATION
        System.out.println("\n--- Student Registration ---");

        System.out.print("Enter Student ID: ");
        String studentId = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        auth.register(studentId,password);

        System.out.println("Registration Successful");


        // LOGIN QUEUE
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


        // ADMIN CREATES QUESTION BANK (15 QUESTIONS)
        System.out.println("\n--- Admin Creating Question Bank ---");

        admin.addQuestionToBank(new Question(1,"What is Java?"));
        admin.addQuestionToBank(new Question(2,"Explain Object Oriented Programming."));
        admin.addQuestionToBank(new Question(3,"What is a Stack data structure?"));
        admin.addQuestionToBank(new Question(4,"Explain Queue data structure."));
        admin.addQuestionToBank(new Question(5,"What is LinkedList in Java?"));
        admin.addQuestionToBank(new Question(6,"Define Hashing."));
        admin.addQuestionToBank(new Question(7,"What is Binary Search?"));
        admin.addQuestionToBank(new Question(8,"Explain Time Complexity."));
        admin.addQuestionToBank(new Question(9,"What is a Heap data structure?"));
        admin.addQuestionToBank(new Question(10,"Explain Priority Queue."));
        admin.addQuestionToBank(new Question(11,"What is Recursion?"));
        admin.addQuestionToBank(new Question(12,"Explain Merge Sort algorithm."));
        admin.addQuestionToBank(new Question(13,"What is Quick Sort?"));
        admin.addQuestionToBank(new Question(14,"Explain Circular Queue."));
        admin.addQuestionToBank(new Question(15,"What is a HashMap in Java?"));

        admin.showQuestionBank();


        // ADMIN SELECTS QUESTIONS FOR EXAM
        System.out.print("\nHow many questions should be in the exam: ");
        int n = sc.nextInt();

        List<Question> selectedQuestions = new ArrayList<>();

        for(int i = 0; i < n; i++){

            System.out.print("Enter Question ID to assign: ");
            int qid = sc.nextInt();

            Question q = admin.getQuestionById(qid);

            if(q != null){
                selectedQuestions.add(q);
            }
            else{
                System.out.println("Invalid ID, try again");
                i--;
            }
        }

        sc.nextLine();


        // ADMIN SCHEDULES EXAM
        System.out.print("\nEnter Exam Start Time: ");
        String time = sc.nextLine();

        Exam exam = admin.scheduleExam("EX101","DSA Exam",time,selectedQuestions);

        System.out.println("Exam Scheduled Successfully");


        // EXAM DEADLINE MANAGER
        ExamDeadlineManager deadlineManager = new ExamDeadlineManager();

        deadlineManager.addExam(exam);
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


        // EXAM SUBMISSION
        System.out.println("\nExam Submitted Successfully");

        log.showResponses();


        // PROCTOR MONITORING SYSTEM
        CheatingAlertSystem alertSystem = new CheatingAlertSystem();

        alertSystem.simulateMonitoring();

        alertSystem.processAlerts();


        // ADMIN EVALUATION
        System.out.println("\n--- Admin Evaluation Panel ---");

        EvaluationStack evaluation = new EvaluationStack();

        for(int i = 0; i < exam.getQuestions().size(); i++){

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