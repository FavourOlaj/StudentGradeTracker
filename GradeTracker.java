import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class GradeTracker {
    private ArrayList<Student> students;

    public GradeTracker() {
        students = new ArrayList<>();
    }

    public boolean addStudent(String id, String name) {
        if (findStudent(id) != null) {
            return false;
        }
        students.add(new Student(id, name));
        return true;
    }

    public Student findStudent(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public boolean removeStudent(String id) {
        Student s = findStudent(id);
        if (s == null) {
            return false;
        }
        students.remove(s);
        return true;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public double getClassAverage() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Student s : students) {
            sum += s.getAverage();
        }
        return sum / students.size();
    }

    public Student getTopStudent() {
        Student top = null;
        for (Student s : students) {
            if (top == null || s.getAverage() > top.getAverage()) {
                top = s;
            }
        }
        return top;
    }

    public void saveToFile(String fileName) throws FileNotFoundException {
        PrintWriter out = new PrintWriter(fileName);
        for (Student s : students) {
            out.println(s.toFileLine());
        }
        out.close();
    }

    public int loadFromFile(String fileName) throws FileNotFoundException {
        Scanner fileIn = new Scanner(new File(fileName));
        students.clear();
        int count = 0;
        while (fileIn.hasNextLine()) {
            String line = fileIn.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split(",");
            Student s = new Student(parts[0], parts[1]);
            for (int i = 2; i < parts.length; i++) {
                s.addGrade(Double.parseDouble(parts[i]));
            }
            students.add(s);
            count++;
        }
        fileIn.close();
        return count;
    }
}
