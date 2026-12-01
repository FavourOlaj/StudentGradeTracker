import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    static final String FILE_NAME = "grades.txt";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GradeTracker tracker = new GradeTracker();
        int choice;

        System.out.println("=================================");
        System.out.println("     STUDENT GRADE TRACKER");
        System.out.println("=================================");

        do {
            printMenu();
            choice = readInt(input, "Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent(input, tracker);
                    break;
                case 2:
                    addGrade(input, tracker);
                    break;
                case 3:
                    viewStudent(input, tracker);
                    break;
                case 4:
                    viewAll(tracker);
                    break;
                case 5:
                    removeStudent(input, tracker);
                    break;
                case 6:
                    classReport(tracker);
                    break;
                case 7:
                    save(tracker);
                    break;
                case 8:
                    load(tracker);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please pick 0-8.");
            }
        } while (choice != 0);

        input.close();
    }

    public static void printMenu() {
        System.out.println();
        System.out.println("1. Add student");
        System.out.println("2. Add grade to student");
        System.out.println("3. View one student");
        System.out.println("4. View all students");
        System.out.println("5. Remove student");
        System.out.println("6. Class report");
        System.out.println("7. Save to file");
        System.out.println("8. Load from file");
        System.out.println("0. Exit");
    }

    public static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    public static double readGrade(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                double grade = Double.parseDouble(line);
                if (grade >= 0 && grade <= 100) {
                    return grade;
                }
                System.out.println("Grade must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    public static String readText(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            if (!line.isEmpty() && !line.contains(",")) {
                return line;
            }
            System.out.println("Input cannot be empty or contain commas.");
        }
    }

    public static void addStudent(Scanner input, GradeTracker tracker) {
        String id = readText(input, "Enter student ID: ");
        String name = readText(input, "Enter student name: ");
        if (tracker.addStudent(id, name)) {
            System.out.println(name + " was added.");
        } else {
            System.out.println("A student with ID " + id + " already exists.");
        }
    }

    public static void addGrade(Scanner input, GradeTracker tracker) {
        String id = readText(input, "Enter student ID: ");
        Student s = tracker.findStudent(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        double grade = readGrade(input, "Enter grade (0-100): ");
        s.addGrade(grade);
        System.out.println("Grade added for " + s.getName() + ".");
    }

    public static void viewStudent(Scanner input, GradeTracker tracker) {
        String id = readText(input, "Enter student ID: ");
        Student s = tracker.findStudent(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Name:    " + s.getName());
        System.out.println("ID:      " + s.getId());
        System.out.println("Grades:  " + s.getGrades());
        System.out.printf("Average: %.2f%n", s.getAverage());
        System.out.printf("Highest: %.2f%n", s.getHighest());
        System.out.printf("Lowest:  %.2f%n", s.getLowest());
        System.out.println("Letter:  " + s.getLetterGrade());
    }

    public static void viewAll(GradeTracker tracker) {
        if (tracker.getStudents().isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        System.out.printf("%-8s %-20s %6s   %s%n", "ID", "Name", "Avg", "Letter");
        System.out.println("----------------------------------------");
        for (Student s : tracker.getStudents()) {
            System.out.println(s);
        }
    }

    public static void removeStudent(Scanner input, GradeTracker tracker) {
        String id = readText(input, "Enter student ID to remove: ");
        if (tracker.removeStudent(id)) {
            System.out.println("Student removed.");
        } else {
            System.out.println("Student not found.");
        }
    }

    public static void classReport(GradeTracker tracker) {
        if (tracker.getStudents().isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        int[] counts = new int[5];
        String[] letters = {"A", "B", "C", "D", "F"};
        for (Student s : tracker.getStudents()) {
            String letter = s.getLetterGrade();
            for (int i = 0; i < letters.length; i++) {
                if (letters[i].equals(letter)) {
                    counts[i]++;
                }
            }
        }
        System.out.println("Total students: " + tracker.getStudents().size());
        System.out.printf("Class average:  %.2f%n", tracker.getClassAverage());
        Student top = tracker.getTopStudent();
        System.out.printf("Top student:    %s (%.2f)%n", top.getName(), top.getAverage());
        System.out.println("Grade breakdown:");
        for (int i = 0; i < letters.length; i++) {
            System.out.println("  " + letters[i] + ": " + counts[i]);
        }
    }

    public static void save(GradeTracker tracker) {
        try {
            tracker.saveToFile(FILE_NAME);
            System.out.println("Saved to " + FILE_NAME + ".");
        } catch (FileNotFoundException e) {
            System.out.println("Could not save file.");
        }
    }

    public static void load(GradeTracker tracker) {
        try {
            int count = tracker.loadFromFile(FILE_NAME);
            System.out.println("Loaded " + count + " students from " + FILE_NAME + ".");
        } catch (FileNotFoundException e) {
            System.out.println("No saved file found.");
        } catch (Exception e) {
            System.out.println("The saved file is not in the right format.");
        }
    }
}
