package model;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Represents a multiple-choice question.
 * Encapsulates question text, options, and correct answer.
 */
public class Question {
    private int id;
    private String questionText;
    private List<String> options;
    private int correctOptionIndex; // 0-based index

    public Question(int id, String questionText, List<String> options, int correctOptionIndex) {
        this.id = id;
        this.questionText = questionText;
        this.options = new ArrayList<>(options);
        this.correctOptionIndex = correctOptionIndex;
    }

    public int getId() {
        return id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public List<String> getOptions() {
        return Collections.unmodifiableList(options);
    }

    public int getCorrectOptionIndex() {
        return correctOptionIndex;
    }

    /**
     * Checks if the given answer index is correct.
     * @param answerIndex The 0-based index of the selected answer
     * @return true if the answer is correct, false otherwise
     */
    public boolean isCorrectAnswer(int answerIndex) {
        return answerIndex == correctOptionIndex;
    }

    /**
     * Displays the question in a formatted manner.
     */
    public void display() {
        System.out.println("\nQuestion " + id + ": " + questionText);
        for (int i = 0; i < options.size(); i++) {
            System.out.println("  " + (char)('A' + i) + ") " + options.get(i));
        }
    }
}
