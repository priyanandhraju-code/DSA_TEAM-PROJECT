package queue;

public class ProctorAssignment {

    String proctors[] = {"P1","P2","P3"};

    int index = 0;

    public String assignProctor(){

        String p = proctors[index];

        index = (index + 1) % proctors.length;

        return p;
    }
}