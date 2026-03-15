package evaluation;

import java.util.Stack;

public class EvaluationStack {

    Stack<Integer> marksStack = new Stack<>();

    public void addMarks(int marks){
        marksStack.push(marks);
    }

    public void undoLastEvaluation(){

        if(!marksStack.isEmpty()){
            System.out.println("Undo marks: " + marksStack.pop());
        }
    }

    public void showMarks(){
        System.out.println("Current Marks: " + marksStack);
    }
}