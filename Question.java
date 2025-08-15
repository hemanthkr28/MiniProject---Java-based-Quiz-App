import java.util.*;
import java.io.*;

class Question {
    String questionText;
    List<String> options;
    char correctOption;

    public Question(String questionText, List<String> options, char correctOption) {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = Character.toUpperCase(correctOption);
    }

    public boolean isCorrect(char answer) {
        return Character.toUpperCase(answer) == correctOption;
    }
}