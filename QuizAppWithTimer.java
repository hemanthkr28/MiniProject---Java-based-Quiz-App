import java.util.*;
import java.io.*;

public class QuizAppWithTimer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Question> questions = loadQuestionsFromFile("questions.txt");

        if (questions.isEmpty()) {
            System.out.println("No questions found. Please check questions.txt");
            return;
        }

        int score = 0;
        System.out.println("=== Welcome to the Java Quiz ===");
        System.out.println("You have 10 seconds for each question.");
        System.out.println("Enter your answer as A, B, C, or D\n");

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println((i + 1) + ". " + q.questionText);
            for (String opt : q.options) {
                System.out.println(opt);
            }

            String answer = getTimedAnswer(sc, 10); // 10 seconds limit
            if (answer == null) {
                System.out.println("Time's up! No answer given.");
                System.out.println("Correct answer: " + q.correctOption + "\n");
            } else if (q.isCorrect(answer.charAt(0))) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! Correct answer: " + q.correctOption + "\n");
            }
        }

        System.out.println("=== Quiz Completed ===");
        System.out.println("Your Score: " + score + "/" + questions.size());
        if (score == questions.size()) {
            System.out.println("Excellent! Perfect score!");
        } else if (score >= questions.size() / 2) {
            System.out.println("Good job! You passed.");
        } else {
            System.out.println("Keep practicing to improve!");
        }

        sc.close();
    }

    // Reads questions from file
    public static List<Question> loadQuestionsFromFile(String filename) {
        List<Question> questions = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String questionText = line;
                List<String> options = new ArrayList<>();
                for (int i = 0; i < 4; i++) {
                    options.add(br.readLine());
                }
                char correctOption = br.readLine().trim().charAt(0);
                questions.add(new Question(questionText, options, correctOption));
                br.readLine(); // skip blank line
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return questions;
    }

    // Timer method
    public static String getTimedAnswer(Scanner sc, int seconds) {
        Timer timer = new Timer();
        final String[] answer = {null};

        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("\n Time's up!");
                try {
                    System.in.skip(System.in.available()); // clear buffer
                } catch (IOException ignored) {}
                timer.cancel();
            }
        }, seconds * 1000);

        try {
            if (sc.hasNextLine()) {
                answer[0] = sc.nextLine().trim();
            }
        } catch (NoSuchElementException e) {
            return null;
        }

        timer.cancel();
        return answer[0].isEmpty() ? null : answer[0];
    }
}