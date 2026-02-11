import exam.Exam;
import model.QuestionBank;
import model.Result;
import model.User;
import model.UserRepository;

import java.util.Scanner;

/**
 * Main application class for the Online Examination System.
 * Provides console-based UI for login and examination.
 */
public class ExamSystem {
    private static final int DEFAULT_QUESTION_COUNT = 5;
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    private UserRepository userRepository;
    private QuestionBank questionBank;
    private Scanner scanner;

    public ExamSystem() {
        this.userRepository = new UserRepository();
        this.questionBank = new QuestionBank();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Starts the examination system.
     */
    public void start() {
        displayWelcome();
        
        User user = performLogin();
        if (user == null) {
            System.out.println("\nToo many failed login attempts. Exiting...");
            return;
        }

        boolean continueExam = true;
        while (continueExam) {
            int questionCount = selectQuestionCount();
            
            Exam exam = new Exam(user, questionBank, questionCount, scanner);
            Result result = exam.conduct();
            result.displayResult();

            continueExam = askToRetake();
        }

        displayGoodbye();
    }

    /**
     * Displays welcome banner.
     */
    private void displayWelcome() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("     WELCOME TO ONLINE EXAMINATION SYSTEM");
        System.out.println("=".repeat(50));
        System.out.println("\nDefault Credentials for Testing:");
        System.out.println("  Username: student1  |  Password: pass123");
        System.out.println("  Username: student2  |  Password: pass456");
        System.out.println("=".repeat(50));
    }

    /**
     * Handles user authentication.
     * @return Authenticated User object, or null if authentication fails
     */
    private User performLogin() {
        int attempts = 0;

        while (attempts < MAX_LOGIN_ATTEMPTS) {
            System.out.println("\n--- LOGIN ---");
            System.out.print("Username: ");
            String username = scanner.nextLine().trim();
            
            System.out.print("Password: ");
            String password = scanner.nextLine().trim();

            User user = userRepository.authenticate(username, password);
            
            if (user != null) {
                System.out.println("\nLogin successful! Welcome, " + user.getFullName() + "!");
                return user;
            }

            attempts++;
            int remaining = MAX_LOGIN_ATTEMPTS - attempts;
            if (remaining > 0) {
                System.out.println("\nInvalid credentials. " + remaining + " attempt(s) remaining.");
            }
        }

        return null;
    }

    /**
     * Allows user to select number of questions for the exam.
     * @return Selected question count
     */
    private int selectQuestionCount() {
        int maxQuestions = questionBank.getTotalQuestions();
        
        System.out.println("\n--- EXAM SETUP ---");
        System.out.println("Available questions: " + maxQuestions);
        System.out.print("Enter number of questions (1-" + maxQuestions + ") or press ENTER for default (" + 
            DEFAULT_QUESTION_COUNT + "): ");
        
        String input = scanner.nextLine().trim();
        
        if (input.isEmpty()) {
            return Math.min(DEFAULT_QUESTION_COUNT, maxQuestions);
        }

        try {
            int count = Integer.parseInt(input);
            if (count >= 1 && count <= maxQuestions) {
                return count;
            }
            System.out.println("Invalid input. Using default: " + DEFAULT_QUESTION_COUNT);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Using default: " + DEFAULT_QUESTION_COUNT);
        }

        return Math.min(DEFAULT_QUESTION_COUNT, maxQuestions);
    }

    /**
     * Asks if user wants to take another exam.
     * @return true if user wants to retake, false otherwise
     */
    private boolean askToRetake() {
        System.out.print("\nWould you like to take another exam? (Y/N): ");
        String input = scanner.nextLine().trim().toUpperCase();
        return input.equals("Y") || input.equals("YES");
    }

    /**
     * Displays goodbye message.
     */
    private void displayGoodbye() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("   Thank you for using Online Examination System");
        System.out.println("                    Goodbye!");
        System.out.println("=".repeat(50) + "\n");
    }

    /**
     * Main entry point.
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        ExamSystem system = new ExamSystem();
        system.start();
    }
}
