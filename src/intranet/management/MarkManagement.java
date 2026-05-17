package intranet.management;

import intranet.auth.ObservableService;
import intranet.course.Course;
import intranet.course.Mark;
import intranet.exceptions.UnauthorizedAccessException;
import intranet.users.Student;
import intranet.users.Teacher;

public class MarkManagement extends ObservableService {
    public void putMark(Teacher teacher, Student student, Course course, Mark mark)
            throws UnauthorizedAccessException {
        if (!course.getInstructors().contains(teacher)) {
            throw new UnauthorizedAccessException(
                    "Teacher " + teacher.getUsername() + " is not assigned to course " + course.getCourseCode());
        }
        if (!course.getStudents().contains(student)) {
            throw new UnauthorizedAccessException(
                    "Student " + student.getUsername() + " is not enrolled in " + course.getCourseCode());
        }
        student.getTranscript().putMark(course, mark);
        student.updateGpaFromTranscript();
        if ("F".equals(mark.getGrade())) {
            student.incrementFailCount();
        }
        notifyObservers("PUT_MARK " + student.getUsername() + " in " + course.getCourseCode(), teacher);
    }

    public double calculateFinal(Student student) {
        student.updateGpaFromTranscript();
        return student.getGpa();
    }
}
