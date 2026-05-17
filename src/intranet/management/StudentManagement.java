package intranet.management;

import intranet.course.Course;
import intranet.course.Mark;
import intranet.users.Student;
import intranet.users.Teacher;

import java.util.List;
import java.util.Map;

public class StudentManagement {
    private final List<Course> allCourses;

    public StudentManagement(List<Course> allCourses) {
        this.allCourses = allCourses;
    }

    public List<Course> viewAvailableCourses(Student student) {
        return allCourses.stream()
                .filter(course -> !student.getEnrolledCourses().contains(course))
                .toList();
    }

    public String viewTeacherInfo(Course course) {
        return course.getInstructors().stream()
                .map(Teacher::getFullName)
                .reduce((left, right) -> left + ", " + right)
                .orElse("No instructor assigned");
    }

    public Map<Course, Mark> viewMarks(Student student) {
        return student.getTranscript().getMarks();
    }
}
