import java.util.Scanner;

public class OnlineExamSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        User user = new User("student01", "pass123", "John Kumar");

        System.out.println("Welcome to the Online Examination System");
        System.out.print("Enter username: ");
        String inputUser = scanner.nextLine();
        System.out.print("Enter password: ");
        String inputPass = scanner.nextLine();

        if (!user.authenticate(inputUser, inputPass)) {
            System.out.println("Invalid credentials. Exiting...");
            return;
        }

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Update Profile");
            System.out.println("2. Change Password");
            System.out.println("3. Start Exam");
            System.out.println("4. Logout");

            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter new full name: ");
                    String newName = scanner.nextLine();
                    user.setFullName(newName);
                    System.out.println("Profile updated.");
                    break;
                case 2:
                    System.out.print("Enter new password: ");
                    String newPass = scanner.nextLine();
                    user.setPassword(newPass);
                    System.out.println("Password changed.");
                    break;
                case 3:
                    Exam exam = new Exam(scanner);
                    exam.startExam();
                    break;
                case 4:
                    System.out.println("Session closed. Logged out.");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}