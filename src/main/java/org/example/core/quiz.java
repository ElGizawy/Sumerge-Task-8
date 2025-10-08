package org.example.core;

import org.example.models.question;

import java.util.ArrayList;
import java.util.List;

public class quiz {
    List<question> questions = new ArrayList<>();
    int score=0;

    public void fillquiz(){
        String[] answers1 = {"3","4","5","6"};
        question q1 = new question("What is 2+2?",answers1,1);
        String[] answers2 = {"3","4","5","6"};
        question q2 = new question("What is 3+3?",answers2,3);
        String[] answers3 = {"3","4","5","6"};
        question q3 = new question("What is 1+4?",answers3,2);
        questions.add(q1);
        questions.add(q2);
        questions.add(q3);
    }
    public quiz() {
        fillquiz();
    }
    public List<question> getQuestions() {
        return questions;
    }
    public void setQuestions(List<question> questions) {
        this.questions = questions;
    }
}
