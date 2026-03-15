package queue;

import java.util.LinkedList;
import java.util.Queue;

public class LoginQueue {

    Queue<String> loginQueue = new LinkedList<>();

    public void addCandidate(String id){
        loginQueue.add(id);
    }

    public void processQueue(){

        while(!loginQueue.isEmpty()){
            System.out.println("Processing login: " + loginQueue.poll());
        }
    }
}