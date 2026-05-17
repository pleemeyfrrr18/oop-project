package intranet.factory;

import intranet.course.TeacherTitle;
import intranet.users.Admin;
import intranet.users.Employee;
import intranet.users.Lecturer;
import intranet.users.ManageType;
import intranet.users.Manager;
import intranet.users.Professor;
import intranet.users.ResearchEmployee;
import intranet.users.ResearchStudent;
import intranet.users.Student;
import intranet.users.User;

import java.time.LocalDate;

public final class UserFactory {
    private UserFactory() {
    }

    public static User createUser(UserType type, int id, String username, String password,
                                  String fullName, String school) {
        return switch (type) {
            case STUDENT -> new Student(id, username, password, fullName, school,
                    "S" + id, 2, "Computer Science");
            case RESEARCH_STUDENT -> new ResearchStudent(id, username, password, fullName, school,
                    "RS" + id, 4, "Computer Science");
            case TEACHER -> new Lecturer(id, username, password, fullName, school,
                    "E" + id, LocalDate.now().minusYears(3), 420000, "T" + id, TeacherTitle.LECTOR);
            case PROFESSOR -> new Professor(id, username, password, fullName, school,
                    "E" + id, LocalDate.now().minusYears(8), 650000, "P" + id);
            case ADMIN -> new Admin(id, username, password, fullName, school);
            case MANAGER -> new Manager(id, username, password, fullName, school,
                    "E" + id, LocalDate.now().minusYears(5), 500000, ManageType.DEPARTMENT);
            case EMPLOYEE -> new Employee(id, username, password, fullName, school,
                    "E" + id, LocalDate.now().minusYears(2), 300000);
            case RESEARCH_EMPLOYEE -> new ResearchEmployee(id, username, password, fullName, school,
                    "E" + id, LocalDate.now().minusYears(4), 380000);
        };
    }
}
