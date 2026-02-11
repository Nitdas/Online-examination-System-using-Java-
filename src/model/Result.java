package model;

/**
 * Represents the result of an examination.
 * Stores score information and provides result evaluation.
 */
public class Result {
    private User user;
    private int totalQuestions;
    private int correctAnswers;
    private int attemptedQuestions;

    public Result(User user, int totalQuestions) {
        this.user = user;
        this.totalQuestions = totalQuestions;
        this.correctAnswers = 0;
        this.attemptedQuestions = 0;
    }

    public void recordAnswer(boolean isCorrect) {
        attemptedQuestions++;
        if (isCorrect) {
            correctAnswers++;
        }
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getAttemptedQuestions() {
        return attemptedQuestions;
    }

    public int getWrongAnswers() {
        return attemptedQuestions - correctAnswers;
    }

    public int getSkippedQuestions() {
        return totalQuestions - attemptedQuestions;
    }

    /**
     * Calculates the percentage score.
     * @return Percentage score (0-100)
     */
    public double getPercentage() {
        if (totalQuestions == 0) return 0.0;
        return (correctAnswers * 100.0) / totalQuestions;
    }

    /**
     * Determines the grade based on percentage.
     * @return Grade letter (A, B, C, D, or F)
     */
    public String getGrade() {
        double percentage = getPercentage();
        if (percentage >= 90) return "A";
        if (percentage >= 80) return "B";
        if (percentage >= 70) return "C";
        if (percentage >= 60) return "D";
        return "F";
    }

    /**
     * Determines if the user passed the exam (60% or above).
     * @return true if passed, false otherwise
     */
    public boolean isPassed() {
        return getPercentage() >= 60;
    }

    /**
     * Displays the detailed result report.
     */
    public void displayResult() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           EXAMINATION RESULT");
        System.out.println("=".repeat(50));
        System.out.println("Candidate Name: " + user.getFullName());
        System.out.println("-".repeat(50));
        System.out.println("Total Questions:    " + totalQuestions);
        System.out.println("Attempted:          " + attemptedQuestions);
        System.out.println("Correct Answers:    " + correctAnswers);
        System.out.println("Wrong Answers:      " + getWrongAnswers());
        System.out.println("Skipped:            " + getSkippedQuestions());
        System.out.println("-".repeat(50));
        System.out.printf("Percentage:         %.2f%%\n", getPercentage());
        System.out.println("Grade:              " + getGrade());
        System.out.println("Status:             " + (isPassed() ? "PASSED" : "FAILED"));
        System.out.println("=".repeat(50));
    }
}
