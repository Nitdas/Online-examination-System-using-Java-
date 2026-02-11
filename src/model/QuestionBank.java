package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Manages a collection of questions for examinations.
 * Uses ArrayList for efficient storage and retrieval.
 */
public class QuestionBank {
    private List<Question> questions;

    public QuestionBank() {
        this.questions = new ArrayList<>();
        loadSampleQuestions();
    }

    /**
     * Loads sample questions for demonstration purposes.
     */
    private void loadSampleQuestions() {
        questions.add(new Question(1, 
            "What is the default value of a boolean variable in Java?",
            Arrays.asList("true", "false", "null", "0"),
            1));

        questions.add(new Question(2,
            "Which keyword is used to inherit a class in Java?",
            Arrays.asList("implements", "extends", "inherits", "super"),
            1));

        questions.add(new Question(3,
            "Which collection class allows duplicate elements?",
            Arrays.asList("HashSet", "TreeSet", "ArrayList", "HashMap"),
            2));

        questions.add(new Question(4,
            "What is the size of an int variable in Java?",
            Arrays.asList("8 bits", "16 bits", "32 bits", "64 bits"),
            2));

        questions.add(new Question(5,
            "Which method is the entry point of a Java application?",
            Arrays.asList("start()", "run()", "main()", "init()"),
            2));

        questions.add(new Question(6,
            "What does JVM stand for?",
            Arrays.asList("Java Virtual Machine", "Java Variable Method", "Java Visual Mode", "Java Version Manager"),
            0));

        questions.add(new Question(7,
            "Which of the following is not a primitive data type in Java?",
            Arrays.asList("int", "boolean", "String", "char"),
            2));

        questions.add(new Question(8,
            "What is the parent class of all classes in Java?",
            Arrays.asList("Class", "Object", "Parent", "Root"),
            1));

        questions.add(new Question(9,
            "Which access modifier makes a member accessible only within the same class?",
            Arrays.asList("public", "protected", "default", "private"),
            3));

        questions.add(new Question(10,
            "What keyword is used to create an object in Java?",
            Arrays.asList("create", "new", "object", "instance"),
            1));
    }

    /**
     * Gets all questions in the bank.
     * @return Unmodifiable list of all questions
     */
    public List<Question> getAllQuestions() {
        return Collections.unmodifiableList(questions);
    }

    /**
     * Gets a random subset of questions for an exam.
     * @param count Number of questions to retrieve
     * @return List of randomly selected questions
     */
    public List<Question> getRandomQuestions(int count) {
        List<Question> shuffled = new ArrayList<>(questions);
        Collections.shuffle(shuffled);
        return shuffled.subList(0, Math.min(count, shuffled.size()));
    }

    /**
     * Gets the total number of questions available.
     * @return Total question count
     */
    public int getTotalQuestions() {
        return questions.size();
    }

    /**
     * Adds a new question to the bank.
     * @param question The question to add
     */
    public void addQuestion(Question question) {
        questions.add(question);
    }
}
