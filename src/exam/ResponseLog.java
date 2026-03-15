package exam;

import java.util.LinkedList;

public class ResponseLog {

    LinkedList<String> responses = new LinkedList<>();

    public void addResponse(String response){
        responses.add(response);
    }

    public void showResponses(){

        for(String r : responses){
            System.out.println(r);
        }
    }
}