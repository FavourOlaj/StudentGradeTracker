import java.util.ArrayList;

public class Student {
    private String id;
    private String name;
    private ArrayList<Double> grades;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.grades = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Double> getGrades() {
        return grades;
    }

    public void addGrade(double grade) {
        grades.add(grade);
    }

    public double getAverage() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (double g : grades) {
            sum += g;
        }
        return sum / grades.size();
    }

    public double getHighest() {
        double highest = 0.0;
        for (double g : grades) {
            if (g > highest) {
                highest = g;
            }
        }
        return highest;
    }

    public double getLowest() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double lowest = grades.get(0);
        for (double g : grades) {
            if (g < lowest) {
                lowest = g;
            }
        }
        return lowest;
    }

    public String getLetterGrade() {
        double avg = getAverage();
        if (avg >= 90) {
            return "A";
        } else if (avg >= 80) {
            return "B";
        } else if (avg >= 70) {
            return "C";
        } else if (avg >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public String toFileLine() {
        String line = id + "," + name;
        for (double g : grades) {
            line += "," + g;
        }
        return line;
    }

    @Override
    public String toString() {
        return String.format("%-8s %-20s %6.2f   %s", id, name, getAverage(), getLetterGrade());
    }
}
