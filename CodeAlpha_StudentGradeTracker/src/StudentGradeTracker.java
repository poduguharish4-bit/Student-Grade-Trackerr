package CodeAlpha_StudentGradeTracker.src;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    // Helper class to represent a Student and their grade
    private static class Student {
        private String name;
        private double grade;

        public Student(String name, double grade) {
            this.name = name;
            this.grade = grade;
        }

        public String getName() {
            return name;
        }

        public double getGrade() {
            return grade;
        }

        public void setGrade(double grade) {
            this.grade = grade;
        }
    }

    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Welcome and loop
        System.out.println("=================================================");
        System.out.println("      Welcome to CodeAlpha Student Grade Tracker  ");
        System.out.println("=================================================");

        boolean exit = false;
        while (!exit) {
            printMenu();
            int choice = getIntInput("Select an option (1-5): ");
            System.out.println();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displaySummaryReport();
                    break;
                case 3:
                    editStudentGrade();
                    break;
                case 4:
                    removeStudent();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Thank you for using Student Grade Tracker. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose between 1 and 5.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("-------------------------------------------------");
        System.out.println("1. Add Student Grade");
        System.out.println("2. View Summary Report & Statistics");
        System.out.println("3. Edit Student Grade");
        System.out.println("4. Remove Student");
        System.out.println("5. Exit Application");
        System.out.println("-------------------------------------------------");
    }

    private static void addStudent() {
        System.out.println("--- Add Student ---");
        String name = "";
        while (name.trim().isEmpty()) {
            System.out.print("Enter Student Name: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Error: Student name cannot be empty.");
            }
        }

        double grade = -1;
        while (grade < 0 || grade > 100) {
            grade = getDoubleInput("Enter Student Grade (0 - 100): ");
            if (grade < 0 || grade > 100) {
                System.out.println("Error: Grade must be between 0.0 and 100.0.");
            }
        }

        students.add(new Student(name, grade));
        System.out.printf("Success: Added student '%s' with grade %.2f.%n", name, grade);
    }

    private static void displaySummaryReport() {
        System.out.println("==================== SUMMARY REPORT ====================");
        if (students.isEmpty()) {
            System.out.println("No student records found. Please add students first.");
            System.out.println("=======================================================");
            return;
        }

        // Print table header
        System.out.printf("%-5s | %-25s | %-10s%n", "No.", "Student Name", "Grade");
        System.out.println("-------------------------------------------------------");

        double total = 0;
        double highest = Double.NEGATIVE_INFINITY;
        double lowest = Double.POSITIVE_INFINITY;
        ArrayList<String> topStudents = new ArrayList<>();
        ArrayList<String> bottomStudents = new ArrayList<>();

        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.printf("%-5d | %-25s | %-10.2f%n", (i + 1), s.getName(), s.getGrade());
            total += s.getGrade();

            // Calculate highest
            if (s.getGrade() > highest) {
                highest = s.getGrade();
                topStudents.clear();
                topStudents.add(s.getName());
            } else if (s.getGrade() == highest) {
                topStudents.add(s.getName());
            }

            // Calculate lowest
            if (s.getGrade() < lowest) {
                lowest = s.getGrade();
                bottomStudents.clear();
                bottomStudents.add(s.getName());
            } else if (s.getGrade() == lowest) {
                bottomStudents.add(s.getName());
            }
        }

        double average = total / students.size();

        System.out.println("-------------------------------------------------------");
        System.out.println("=================== STATISTICS CARD ===================");
        System.out.printf("Total Students : %d%n", students.size());
        System.out.printf("Average Score  : %.2f%n", average);
        System.out.printf("Highest Score  : %.2f (By: %s)%n", highest, String.join(", ", topStudents));
        System.out.printf("Lowest Score   : %.2f (By: %s)%n", lowest, String.join(", ", bottomStudents));
        System.out.println("=======================================================");
    }

    private static void editStudentGrade() {
        System.out.println("--- Edit Student Grade ---");
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        // Display current records briefly
        for (int i = 0; i < students.size(); i++) {
            System.out.printf("[%d] %s (Current Grade: %.2f)%n", (i + 1), students.get(i).getName(), students.get(i).getGrade());
        }

        int index = -1;
        while (index < 1 || index > students.size()) {
            index = getIntInput("Enter the number of the student to edit: ");
            if (index < 1 || index > students.size()) {
                System.out.println("Error: Invalid student number.");
            }
        }

        Student studentToEdit = students.get(index - 1);
        System.out.printf("Selected student: %s%n", studentToEdit.getName());

        double newGrade = -1;
        while (newGrade < 0 || newGrade > 100) {
            newGrade = getDoubleInput("Enter New Grade (0 - 100): ");
            if (newGrade < 0 || newGrade > 100) {
                System.out.println("Error: Grade must be between 0.0 and 100.0.");
            }
        }

        studentToEdit.setGrade(newGrade);
        System.out.printf("Success: Updated grade for %s to %.2f.%n", studentToEdit.getName(), newGrade);
    }

    private static void removeStudent() {
        System.out.println("--- Remove Student ---");
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        // Display current records briefly
        for (int i = 0; i < students.size(); i++) {
            System.out.printf("[%d] %s (Grade: %.2f)%n", (i + 1), students.get(i).getName(), students.get(i).getGrade());
        }

        int index = -1;
        while (index < 1 || index > students.size()) {
            index = getIntInput("Enter the number of the student to remove: ");
            if (index < 1 || index > students.size()) {
                System.out.println("Error: Invalid student number.");
            }
        }

        Student removed = students.remove(index - 1);
        System.out.printf("Success: Removed student '%s' from the tracker.%n", removed.getName());
    }

    // Helper method to parse integer input safely
    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer.");
            }
        }
    }

    // Helper method to parse double input safely
    private static double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid decimal number.");
            }
        }
    }
}
