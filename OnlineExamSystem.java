package Task4;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.Duration;

// ============================================
// USER CLASS
// ============================================
class User {
    private String userId;
    private String name;
    private String email;
    private String password;
    private LocalDateTime lastLogin;

    public User(String userId, String name, String email, String password) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.lastLogin = LocalDateTime.now();
    }

    public void updateProfile(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void updatePassword(String oldPassword, String newPassword) {
        if (this.password.equals(oldPassword)) {
            this.password = newPassword;
            System.out.println("Password updated successfully!\n");
        } else {
            System.out.println("Current password is incorrect!\n");
        }
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public LocalDateTime getLastLogin() { return lastLogin; }
}

// ============================================
// QUESTION CLASS
// ============================================
class Question {
    private int questionId;
    private String questionText;
    private List<String> options;
    private int correctAnswer; // Index of correct answer (0-3)

    public Question(int questionId, String questionText, List<String> options, int correctAnswer) {
        this.questionId = questionId;
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public int getQuestionId() { return questionId; }
    public String getQuestionText() { return questionText; }
    public List<String> getOptions() { return options; }
    public int getCorrectAnswer() { return correctAnswer; }
}

// ============================================
// EXAM CLASS
// ============================================
class Exam {
    private String examId;
    private String examName;
    private List<Question> questions;
    private int durationMinutes;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private boolean isSubmitted;

    public Exam(String examId, String examName, List<Question> questions, int durationMinutes) {
        this.examId = examId;
        this.examName = examName;
        this.questions = questions;
        this.durationMinutes = durationMinutes;
        this.isSubmitted = false;
    }

    public void startExam() {
        this.startTime = LocalDateTime.now();
        this.endTime = startTime.plusMinutes(durationMinutes);
        System.out.println("Exam Started! You have " + durationMinutes + " minutes.\n");
    }

    public boolean isTimeUp() {
        if (startTime == null) return false;
        return LocalDateTime.now().isAfter(endTime);
    }

    public boolean isSubmitted() { return isSubmitted; }

    public void submitExam() {
        this.isSubmitted = true;
        System.out.println("Exam Submitted Successfully!\n");
    }

    public String getExamId() { return examId; }
    public String getExamName() { return examName; }
    public List<Question> getQuestions() { return questions; }
    public int getDurationMinutes() { return durationMinutes; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
}

// ============================================
// EXAM SYSTEM CLASS
// ============================================
class ExamSystem {
    private Map<String, User> users;
    private Scanner scanner;
    private User currentUser;
    private Exam currentExam;

    public ExamSystem() {
        this.users = new HashMap<>();
        this.scanner = new Scanner(System.in);
        initializeDemoUsers();
    }

    private void initializeDemoUsers() {
        users.put("user1", new User("user1", "John Doe", "john@example.com", "password123"));
        users.put("user2", new User("user2", "Jane Smith", "jane@example.com", "password456"));
    }

    public void start() {
        System.out.println("========================================");
        System.out.println("       ONLINE EXAMINATION SYSTEM");
        System.out.println("========================================\n");
        login();
        while (currentUser != null) {
            showMainMenu();
        }
        System.out.println("\nSession Closed. Thank you for using the system!");
    }

    private void login() {
        System.out.println("--- LOGIN ---");
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        User user = users.get(userId);
        if (user != null && user.getPassword().equals(password)) {
            currentUser = user;
            System.out.println("Login Successful! Welcome, " + currentUser.getName() + ".\n");
        } else {
            System.out.println("Invalid User ID or Password!\n");
            System.out.println("Demo Credentials:");
            System.out.println("  User ID: user1, Password: password123");
            System.out.println("  User ID: user2, Password: password456\n");
            System.exit(0);
        }
    }

    private void showMainMenu() {
        System.out.println("--- MAIN MENU ---");
        System.out.println("1. Take Exam");
        System.out.println("2. Update Profile");
        System.out.println("3. Update Password");
        System.out.println("4. View Profile");
        System.out.println("5. Logout");
        System.out.print("Enter choice: ");

        int choice = 0;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.\n");
            return;
        }

        switch (choice) {
            case 1:
                takeExam();
                break;
            case 2:
                updateProfile();
                break;
            case 3:
                updatePassword();
                break;
            case 4:
                viewProfile();
                break;
            case 5:
                System.out.println("Logging out...");
                currentUser = null;
                break;
            default:
                System.out.println("Invalid choice.\n");
        }
    }

    private void takeExam() {
        if (currentExam != null && !currentExam.isSubmitted()) {
            System.out.println("You already have an ongoing exam. Please complete it first.\n");
            return;
        }

        // Create Demo Exam
        List<Question> questions = new ArrayList<>();
        questions.add(new Question(1, "What is Java?",
                List.of("A programming language", "A car brand", "A food", "A country"), 0));
        questions.add(new Question(2, "Which is correct?",
                List.of("int x = 5;", "int x = '5';", "int x = 5.0;", "int x = \"5\";"), 0));
        questions.add(new Question(3, "What does OOP stand for?",
                List.of("Object Oriented Programming", "Object Oriented Process", "Object Oriented Protocol", "None"), 0));
        questions.add(new Question(4, "Which is NOT a Java keyword?",
                List.of("class", "int", "string", "public"), 2));
        questions.add(new Question(5, "What is the main method signature?",
                List.of("public static void main(String[] args)", "public void main(String[] args)", "static void main(String[] args)", "None"), 0));

        currentExam = new Exam("EXAM001", "Java Programming Test", questions, 10);
        currentExam.startExam();

        // Start Timer Thread
        new Thread(() -> {
            while (!currentExam.isSubmitted() && !currentExam.isTimeUp()) {
                try {
                    Thread.sleep(60000); // Check every minute
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            if (!currentExam.isSubmitted() && currentExam.isTimeUp()) {
                System.out.println("\n⏰ TIME IS UP! Exam auto-submitted.\n");
                currentExam.submitExam();
            }
        }).start();

        // Answer Questions
        List<Integer> userAnswers = new ArrayList<>();
        for (Question q : currentExam.getQuestions()) {
            System.out.println("Q" + q.getQuestionId() + ": " + q.getQuestionText());
            for (int i = 0; i < q.getOptions().size(); i++) {
                System.out.println((i + 1) + ". " + q.getOptions().get(i));
            }
            System.out.print("Enter your answer (1-4): ");
            try {
                int answer = Integer.parseInt(scanner.nextLine()) - 1;
                if (answer >= 0 && answer < q.getOptions().size()) {
                    userAnswers.add(answer);
                } else {
                    System.out.println("Invalid option. Skipping...\n");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Skipping...\n");
            }
        }

        // Submit Exam
        System.out.println("--- SUBMIT EXAM ---");
        System.out.print("Are you sure you want to submit? (yes/no): ");
        String confirm = scanner.nextLine().toLowerCase();
        if (confirm.equals("yes") || confirm.equals("y")) {
            currentExam.submitExam();
            calculateScore(userAnswers);
        } else {
            System.out.println("Exam not submitted. You can continue answering.\n");
        }
    }

    private void calculateScore(List<Integer> userAnswers) {
        int score = 0;
        int total = currentExam.getQuestions().size();
        for (int i = 0; i < userAnswers.size() && i < total; i++) {
            if (userAnswers.get(i) == currentExam.getQuestions().get(i).getCorrectAnswer()) {
                score++;
            }
        }
        double percentage = (score * 100.0) / total;
        System.out.println("========================================");
        System.out.println("           EXAM RESULTS");
        System.out.println("========================================");
        System.out.println("Total Questions: " + total);
        System.out.println("Correct Answers: " + score);
        System.out.println("Score: " + percentage + "%");
        System.out.println("========================================\n");
    }

    private void updateProfile() {
        System.out.println("--- UPDATE PROFILE ---");
        System.out.print("Enter new Name: ");
        String newName = scanner.nextLine();
        System.out.print("Enter new Email: ");
        String newEmail = scanner.nextLine();
        currentUser.updateProfile(newName, newEmail);
        System.out.println("Profile updated successfully!\n");
    }

    private void updatePassword() {
        System.out.println("--- UPDATE PASSWORD ---");
        System.out.print("Enter current password: ");
        String oldPassword = scanner.nextLine();
        System.out.print("Enter new password: ");
        String newPassword = scanner.nextLine();
        currentUser.updatePassword(oldPassword, newPassword);
    }

    private void viewProfile() {
        System.out.println("--- YOUR PROFILE ---");
        System.out.println("User ID: " + currentUser.getUserId());
        System.out.println("Name: " + currentUser.getName());
        System.out.println("Email: " + currentUser.getEmail());
        System.out.println("Last Login: " + currentUser.getLastLogin());
        System.out.println();
    }
}

// ============================================
// MAIN CLASS
// ============================================
public class OnlineExamSystem {
    public static void main(String[] args) {
        ExamSystem system = new ExamSystem();
        system.start();
    }
}