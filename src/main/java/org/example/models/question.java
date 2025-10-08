// org/example/models/question.java
package org.example.models;
public class question {
    String name;
    String [] answer;
    int correctanswerIndex;


    public question(String name, String[] answer, int correctanswerIndex) {
        this.name = name;
        this.answer = answer;
        this.correctanswerIndex = correctanswerIndex;
    }

    public int getCorrectanswerIndex() {
        return correctanswerIndex;
    }

    public void setCorrectanswerIndex(int correctanswerIndex) {
        this.correctanswerIndex = correctanswerIndex;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String[] getAnswer() {
        return answer;
    }
    public void setAnswer(String[] answer) {
        this.answer = answer;
    }
}
