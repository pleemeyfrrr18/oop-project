package intranet.registration;

import intranet.auth.ObservableService;
import intranet.course.Course;
import intranet.exceptions.CreditLimitExceededException;
import intranet.exceptions.LowHIndexSupervisorException;
import intranet.users.Student;

public class RegistrationManager extends ObservableService {
    public void registerCourse(Student student, Course course)
            throws CreditLimitExceededException, LowHIndexSupervisorException {
        student.ensureResearchSupervisorRequirement();
        student.enrollCourse(course);
        course.addStudent(student);
        notifyObservers("REGISTER_COURSE " + course.getCourseCode(), student);
    }
}
