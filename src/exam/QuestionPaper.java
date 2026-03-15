package exam;

public class QuestionPaper {

    String questions[];

    public QuestionPaper(String questions[]){
        this.questions = questions;
    }

    public void displayQuestions(){

        for(String q : questions){
            System.out.println(q);
        }
    }
}