package intranet.users;

import intranet.factory.UserType;

import java.time.LocalDate;

public class Manager extends Employee {
    private static final long serialVersionUID = 1L;

    private final ManageType manageType;

    public Manager(int id, String username, String password, String fullName, String school,
                   String employeeId, LocalDate hireDate, double salary, ManageType manageType) {
        super(id, username, password, fullName, school, employeeId, hireDate, salary);
        this.manageType = manageType;
    }

    public ManageType getManageType() {
        return manageType;
    }

    @Override
    public UserType getUserType() {
        return UserType.MANAGER;
    }
}
