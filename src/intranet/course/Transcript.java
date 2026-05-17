package intranet.course;

import intranet.users.Student;

import java.io.Serializable;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Transcript implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Student student;
    private final Map<Course, Mark> marks = new LinkedHashMap<>();

    public Transcript(Student student) {
        this.student = student;
    }

    public Student getStudent() {
        return student;
    }

    public Map<Course, Mark> getMarks() {
        return Collections.unmodifiableMap(marks);
    }

    public void putMark(Course course, Mark mark) {
        marks.put(course, mark);
    }

    public double getGPA() {
        double weighted = 0.0;
        int credits = 0;
        for (Map.Entry<Course, Mark> entry : marks.entrySet()) {
            int courseCredits = entry.getKey().getCredits();
            weighted += toPoints(entry.getValue().getGrade()) * courseCredits;
            credits += courseCredits;
        }
        return credits == 0 ? 0.0 : weighted / credits;
    }

    private double toPoints(String grade) {
        return switch (grade) {
            case "A" -> 4.0;
            case "A-" -> 3.67;
            case "B+" -> 3.33;
            case "B" -> 3.0;
            case "B-" -> 2.67;
            case "C+" -> 2.33;
            case "C" -> 2.0;
            case "C-" -> 1.67;
            case "D+" -> 1.33;
            case "D" -> 1.0;
            default -> 0.0;
        };
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("Transcript for ")
                .append(student.getFullName())
                .append(System.lineSeparator());
        marks.forEach((course, mark) -> builder
                .append(course.getCourseCode())
                .append(" - ")
                .append(course.getTitle())
                .append(": ")
                .append(mark)
                .append(System.lineSeparator()));
        builder.append("GPA: ").append(String.format("%.2f", getGPA()));
        return builder.toString();
    }
}
