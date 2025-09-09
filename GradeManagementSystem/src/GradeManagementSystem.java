import java.io.*;
import java.util.*;

public class GradeManagementSystem {

    private static final String DATA_FILE = "data/students.txt";
    private static List<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadStudents();
        printHeader();

        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> calculateAverage();
                case 4 -> saveStudents();
                case 5 -> {
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void printHeader() {
        System.out.println("===================================");
        System.out.println(" Welcome to Grade Management System");
        System.out.println("===================================\n");
    }

    private static void showMenu() {
        System.out.println("\n1. Add Student");
        System.out.println("2. View All Students and Grades");
        System.out.println("3. Calculate Class Average");
        System.out.println("4. Save Data");
        System.out.println("5. Exit");
        System.out.print("\nChoose an option: ");
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter student score (0 - 100): ");
        double score = Double.parseDouble(scanner.nextLine().trim());

        String grade = calculateGrade(score);
        students.add(new Student(name, score, grade));

        System.out.println("Student added: " + name + " | Score: " + score + " | Grade: " + grade);
    }

    private static void viewStudents() {
        System.out.println("\n List of Students:");
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : students) {
                System.out.println("- " + s.name + " | Score: " + s.score + " | Grade: " + s.grade);
            }
        }
    }

    private static void calculateAverage() {
        if (students.isEmpty()) {
            System.out.println("No students to calculate average.");
            return;
        }

        double sum = 0;
        for (Student s : students) {
            sum += s.score;
        }

        double avg = sum / students.size();
        System.out.printf("Class Average Score: %.2f\n", avg);
    }

    private static String calculateGrade(double score) {
        if (score >= 90) return "A";
        else if (score >= 80) return "B";
        else if (score >= 70) return "C";
        else if (score >= 60) return "D";
        else return "F";
    }

   private static void saveStudents() {
    try {
        File folder = new File("data");
        if (!folder.exists()) {
            folder.mkdir(); // Create folder if it doesn't exist
        }

        BufferedWriter writer = new BufferedWriter(new FileWriter("data/students.txt"));
        for (Student s : students) {
            writer.write(s.name + "," + s.score + "," + s.grade);
            writer.newLine();
        }
        writer.close();
        System.out.println("Data saved to data/students.txt");
    } catch (IOException e) {
        System.out.println("Error saving data: " + e.getMessage());
    }
}

    private static void loadStudents() {
        File file = new File(DATA_FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    students.add(new Student(parts[0], Double.parseDouble(parts[1]), parts[2]));
                }
            }
        } catch (IOException e) {
            System.out.println(" Error loading data: " + e.getMessage());
        }
    }

    private static class Student {
        String name;
        double score;
        String grade;

        Student(String name, double score, String grade) {
            this.name = name;
            this.score = score;
            this.grade = grade;
        }
    }
}
