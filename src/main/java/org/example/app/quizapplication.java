// quizapplication.java
package org.example.app;
import org.example.core.quiz;
import org.example.models.question;
import org.example.models.user;
import java.util.Scanner;
import java.util.List;

public class quizapplication {
    quiz quiz;
    user user;
    private Scanner scanner;

    public quizapplication(user user) {
        this.user = user;
        this.quiz = new quiz();
        this.scanner = new Scanner(System.in);
    }

    public quiz getQuiz() {
        return quiz;
    }

    public void setQuiz(quiz quiz) {
        this.quiz = quiz;
    }

    public user getUser() {
        return user;
    }

    public void setUser(user user) {
        this.user = user;
    }

    public void startQuiz() {
        List<question> questions = quiz.getQuestions();
        int score = 0;

        System.out.println("\nThe quiz will now begin. Good luck!");
        System.out.println("----------------------------------------");

        for (int i = 0; i < questions.size(); i++) {
            question currentQuestion = questions.get(i);
            System.out.println("\nQuestion " + (i + 1) + ": " + currentQuestion.getName());

            String[] answers = currentQuestion.getAnswer();
            for (int j = 0; j < answers.length; j++) {
                System.out.println((j + 1) + ") " + answers[j]);
            }

            int userAnswer = getUserAnswer(answers.length);

            if (userAnswer == currentQuestion.getCorrectanswerIndex() + 1) {
                System.out.println("Correct! ✓");
                score++;
            } else {
                System.out.println("Incorrect! ✗");
                System.out.println("The correct answer was: " + answers[currentQuestion.getCorrectanswerIndex()]);
            }
        }

        displayFinalScore(score, questions.size());
    }

    private int getUserAnswer(int maxOptions) {
        while (true) {
            System.out.print("\nEnter your answer (1-" + maxOptions + "): ");
            try {
                int answer = Integer.parseInt(scanner.nextLine().trim());
                if (answer >= 1 && answer <= maxOptions) {
                    return answer;
                }
            } catch (NumberFormatException e) {
                // Ignore and continue loop
            }
            System.out.println("Invalid input! Please enter a number between 1 and " + maxOptions);
        }
    }

    private void displayFinalScore(int score, int total) {
        System.out.println("\n========================================");
        System.out.println("Quiz Complete!");
        System.out.println("Your final score: " + score + "/" + total);
        double percentage = (score * 100.0) / total;
        System.out.println("Percentage: " + String.format("%.1f%%", percentage));
        System.out.println("========================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Quiz Application!");
        System.out.print("Please enter your name: ");
        String userName = scanner.nextLine();

        user user = new user(userName);
        quizapplication app = new quizapplication(user);
        System.out.println("\nWelcome " + app.getUser().getName() + "!");

        app.startQuiz();
        scanner.close();
    }
}