package queue;

public class StudentLoginTask implements Runnable {

    private String studentId;

    public StudentLoginTask(String studentId) {
        this.studentId = studentId;
    }

    @Override
    public void run() {

        System.out.println("Student logged in: " + studentId);

        try {
            Thread.sleep(100); // simulate server processing
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}