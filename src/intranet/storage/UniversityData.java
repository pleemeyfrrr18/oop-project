package intranet.storage;

import intranet.course.Course;
import intranet.research.ResearchProject;
import intranet.users.Student;
import intranet.users.User;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class UniversityData implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<User> users = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();
    private final List<ResearchProject> researchProjects = new ArrayList<>();
    private final List<String> logs = new ArrayList<>();

    public List<User> getUsers() {
        return users;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<ResearchProject> getResearchProjects() {
        return researchProjects;
    }

    public List<String> getLogs() {
        return logs;
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void removeUser(User user) {
        users.remove(user);
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void addResearchProject(ResearchProject project) {
        researchProjects.add(project);
    }

    public Optional<User> findUserByUsername(String username) {
        return users.stream().filter(user -> user.getUsername().equalsIgnoreCase(username)).findFirst();
    }

    public Optional<Course> findCourseByCode(String code) {
        return courses.stream().filter(course -> course.getCourseCode().equalsIgnoreCase(code)).findFirst();
    }

    public Optional<Student> findStudentById(String studentId) {
        return users.stream()
                .filter(Student.class::isInstance)
                .map(Student.class::cast)
                .filter(student -> student.getStudentId().equalsIgnoreCase(studentId))
                .findFirst();
    }

    public List<User> getUsersView() {
        return Collections.unmodifiableList(users);
    }
}
