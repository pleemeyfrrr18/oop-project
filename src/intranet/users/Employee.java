package intranet.users;

import intranet.factory.UserType;

import java.time.LocalDate;

public class Employee extends User {
    private static final long serialVersionUID = 1L;

    private final String employeeId;
    private final LocalDate hireDate;
    private double salary;

    public Employee(int id, String username, String password, String fullName, String school,
                    String employeeId, LocalDate hireDate, double salary) {
        super(id, username, password, fullName, school);
        this.employeeId = employeeId;
        this.hireDate = hireDate;
        this.salary = salary;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public UserType getUserType() {
        return UserType.EMPLOYEE;
    }
}
