package exam;

import model.Exam;

import java.util.PriorityQueue;

public class ExamDeadlineManager {

    private PriorityQueue<Exam> examQueue =
            new PriorityQueue<>((a,b) -> a.getRemainingTime() - b.getRemainingTime());

    public void addExam(Exam exam){
        examQueue.add(exam);
    }

    public void processDeadlines(){

        System.out.println("\nExams Nearing Deadline:");

        while(!examQueue.isEmpty()){

            Exam e = examQueue.poll();

            System.out.println("Exam: " + e.getExamTitle() +
                    " | Remaining Time: " + e.getRemainingTime() + " minutes");
        }
    }
}