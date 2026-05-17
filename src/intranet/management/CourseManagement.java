package intranet.management;

import intranet.auth.ObservableService;
import intranet.course.Course;
import intranet.course.Lesson;
import intranet.users.Student;
import intranet.users.Teacher;

public class CourseManagement extends ObservableService {
    public void addInstructor(Course course, Teacher teacher) {
        course.addInstructor(teacher);
        notifyObservers("ADD_INSTRUCTOR " + course.getCourseCode(), teacher);
    }

    public void assignRoom(Course course, String room, Teacher actor) {
        course.setRoom(room);
        notifyObservers("ASSIGN_ROOM " + course.getCourseCode() + " -> " + room, actor);
    }

    public void addStudent(Course course, Student student, Teacher actor) {
        course.addStudent(student);
        notifyObservers("ADD_STUDENT " + student.getUsername() + " -> " + course.getCourseCode(), actor);
    }

    public void addLesson(Course course, Lesson lesson, Teacher actor) {
        course.addLesson(lesson);
        notifyObservers("ADD_LESSON " + lesson.getTopic() + " -> " + course.getCourseCode(), actor);
    }
}
