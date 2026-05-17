package intranet.users;

import intranet.course.Course;
import intranet.course.TeacherTitle;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Teacher extends Employee {
    private static final long serialVersionUID = 1L;

    private final String teacherId;
    private final TeacherTitle title;
    private final List<Course> courses = new ArrayList<>();

    protected Teacher(int id, String username, String password, String fullName, String school,
                      String employeeId, LocalDate hireDate, double salary,
                      String teacherId, TeacherTitle title) {
        super(id, username, password, fullName, school, employeeId, hireDate, salary);
        this.teacherId = teacherId;
        this.title = title;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public TeacherTitle getTitle() {
        return title;
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public void assignCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }
}
