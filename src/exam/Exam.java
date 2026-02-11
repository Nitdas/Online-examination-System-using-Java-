package exam;

import model.Question;
import model.QuestionBank;
import model.Result;
import model.User;

import java.util.List;
import java.util.Scanner;

/**
 * Conducts the examination for a user.
 * Handles question presentation, answer collection, and result calculation.
 */
public class Exam {
    private QuestionBank questionBank;
    private User user;
    private int numberOfQuestions;
    private Scanner scanner;

    public Exam(User user, QuestionBank questionBank, int numberOfQuestions, Scanner scanner) {
        this.user = user;
        this.questionBank = questionBank;
        this.numberOfQuestions = numberOfQuestions;
        this.scanner = scanner;
    }

    /**
     * Starts and conducts the examination.
     * @return The Result object containing exam results
     */
    public Result conduct() {
        List<Question> examQuestions = questionBank.getRandomQuestions(numberOfQuestions);
        Result result = new Result(user, examQuestions.size());

        displayInstructions(examQuestions.size());

        for (int i = 0; i < examQuestions.size(); i++) {
            Question question = examQuestions.get(i);
            System.out.println("\n[Question " + (i + 1) + " of " + examQuestions.size() + "]");
            question.display();

            int answer = getAnswer(question.getOptions().size());
            
            if (answer >= 0) {
                boolean isCorrect = question.isCorrectAnswer(answer);
                result.recordAnswer(isCorrect);
                
                if (isCorrect) {
                    System.out.println("✓ Correct!");
                } else {
                    System.out.println("✗ Incorrect. The correct answer was: " + 
                        (char)('A' + question.getCorrectOptionIndex()));
                }
            } else {
                System.out.println("Question skipped.");
            }
        }

        return result;
    }

    /**
     * Displays exam instructions.
     * @param totalQuestions Total number of questions in the exam
     */
    private void displayInstructions(int totalQuestions) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("        ONLINE EXAMINATION SYSTEM");
        System.out.println("=".repeat(50));
        System.out.println("Welcome, " + user.getFullName() + "!");
        System.out.println("\nInstructions:");
        System.out.println("1. This exam contains " + totalQuestions + " multiple-choice questions.");
        System.out.println("2. Enter A, B, C, or D to select your answer.");
        System.out.println("3. Press S to skip a question.");
        System.out.println("4. Each correct answer awards 1 point.");
        System.out.println("5. There is no negative marking.");
        System.out.println("6. Passing score is 60%.");
        System.out.println("\nPress ENTER to start the exam...");
        scanner.nextLine();
    }

    /**
     * Gets the user's answer for a question.
     * @param optionCount Number of options available
     * @return 0-based index of selected option, or -1 if skipped
     */
    private int getAnswer(int optionCount) {
        while (true) {
            System.out.print("\nYour answer (A-" + (char)('A' + optionCount - 1) + ") or S to skip: ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.isEmpty()) {
                System.out.println("Please enter an answer.");
                continue;
            }

            if (input.equals("S")) {
                return -1; // Skipped
            }

            if (input.length() == 1) {
                char answer = input.charAt(0);
                if (answer >= 'A' && answer < ('A' + optionCount)) {
                    return answer - 'A';
                }
            }

            System.out.println("Invalid input. Please enter a letter between A and " + 
                (char)('A' + optionCount - 1) + ", or S to skip.");
        }
    }
}
