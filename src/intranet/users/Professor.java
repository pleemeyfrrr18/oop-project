package intranet.users;

import intranet.course.TeacherTitle;
import intranet.factory.UserType;

import java.time.LocalDate;

public class Professor extends Lecturer {
    private static final long serialVersionUID = 1L;

    public Professor(int id, String username, String password, String fullName, String school,
                     String employeeId, LocalDate hireDate, double salary, String teacherId) {
        super(id, username, password, fullName, school, employeeId, hireDate, salary, teacherId,
                TeacherTitle.PROFESSOR);
    }

    @Override
    public UserType getUserType() {
        return UserType.PROFESSOR;
    }
}
