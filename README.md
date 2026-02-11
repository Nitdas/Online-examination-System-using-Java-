# Online Examination System

A Java-based console application for conducting objective-type examinations with user authentication, multiple-choice questions, and automatic evaluation.

## Features

- **User Authentication**: Secure login system with multiple user accounts
- **Multiple-Choice Questions**: Question bank with 10 Java-related MCQs
- **Random Question Selection**: Configurable number of questions per exam
- **Automatic Evaluation**: Instant grading with percentage and letter grades
- **Detailed Results**: Complete breakdown of attempted, correct, wrong, and skipped questions

## Project Structure

```
online-examination-system/
├── src/
│   ├── ExamSystem.java          # Main application entry point
│   ├── model/
│   │   ├── User.java            # User entity with authentication
│   │   ├── UserRepository.java  # User management and authentication
│   │   ├── Question.java        # MCQ question model
│   │   ├── QuestionBank.java    # Question collection management
│   │   └── Result.java          # Exam result and grading
│   └── exam/
│       └── Exam.java            # Exam conductor logic
└── README.md
```

## How to Compile and Run

### Compile
```bash
cd src
javac -d ../out ExamSystem.java model/*.java exam/*.java
```

### Run
```bash
cd ../out
java ExamSystem
```

## Default Test Credentials

| Username | Password | Name        |
|----------|----------|-------------|
| student1 | pass123  |Pranav kadukar    |
| student2 | pass456  |Guru Kadukar  |
| admin    | admin123 | Administrator |

## Usage

1. Launch the application
2. Log in with valid credentials (max 3 attempts)
3. Select number of questions (1-10) or press Enter for default (5)
4. Answer each question by entering A, B, C, or D
5. Press S to skip a question
6. View your results after completing the exam
7. Choose to retake the exam or exit

## OOP Concepts Demonstrated

- **Encapsulation**: Private fields with public getters/setters
- **Classes and Objects**: Well-defined entity classes
- **Collections**: ArrayList, HashMap for data management
- **Control Structures**: Loops, conditionals, switch statements
- **User Input Handling**: Scanner for console input

## Grading Scale

| Percentage | Grade |
|------------|-------|
| 90-100%    | A     |
| 80-89%     | B     |
| 70-79%     | C     |
| 60-69%     | D     |
| Below 60%  | F     |

Passing score: 60% or above
