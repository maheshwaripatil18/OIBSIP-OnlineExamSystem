import java.util.*;

public class Exam {
    private List<Question> questions;
    private int score = 0;
    private Scanner scanner;

    public Exam(Scanner scanner) {
        this.scanner = scanner;
        questions = new ArrayList<>();
        loadQuestions();
    }

    private void loadQuestions() {
        questions.add(new Question("What is the capital of France?", new String[]{"Berlin", "Paris", "Rome", "Madrid"}, 1));
        questions.add(new Question("Which language runs in a web browser?", new String[]{"Java", "C", "Python", "JavaScript"}, 3));
        questions.add(new Question("Who invented Java?", new String[]{"James Gosling", "Dennis Ritchie", "Bjarne Stroustrup", "Guido van Rossum"}, 0));
    }

    public void startExam() {
        System.out.println("Exam started. You have 60 seconds to complete.");

        long startTime = System.currentTimeMillis();
        long timeLimit = 60000;

        for (Question q : questions) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - startTime > timeLimit) {
                System.out.println("Time's up! Auto-submitting...");
                break;
            }

            q.display();
            System.out.print("Your answer (1-4): ");
            int answer = scanner.nextInt();
            if (q.checkAnswer(answer)) {
                score++;
            }
        }

        System.out.println("Exam submitted. Your score: " + score + "/" + questions.size());
    }
}