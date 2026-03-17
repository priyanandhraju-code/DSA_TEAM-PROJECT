package queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.ArrayList;
import java.util.List;

public class LoginQueue {

    private Queue<String> loginQueue = new LinkedList<>();

    public void addCandidate(String id){
        loginQueue.add(id);
    }

    public void processQueue(){

        List<Thread> threads = new ArrayList<>();

        while(!loginQueue.isEmpty()){

            String student = loginQueue.poll();

            Thread t = new Thread(new StudentLoginTask(student));

            threads.add(t);
            t.start();
        }

        // wait for all threads to finish
        for(Thread t : threads){
            try{
                t.join();
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}