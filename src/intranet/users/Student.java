package intranet.users;

import intranet.course.Course;
import intranet.course.Transcript;
import intranet.exceptions.CreditLimitExceededException;
import intranet.exceptions.LowHIndexSupervisorException;
import intranet.factory.UserType;
import intranet.research.Researcher;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student extends User {
    private static final long serialVersionUID = 1L;

    public static final int MAX_CREDITS = 21;

    private final String studentId;
    private int credits;
    private int failCount;
    private final int year;
    private double gpa;
    private final String major;
    private final List<Course> enrolledCourses = new ArrayList<>();
    private final Transcript transcript;
    private Researcher supervisor;

    public Student(int id, String username, String password, String fullName, String school,
                   String studentId, int year, String major) {
        super(id, username, password, fullName, school);
        this.studentId = studentId;
        this.year = year;
        this.major = major;
        this.transcript = new Transcript(this);
    }

    public String getStudentId() {
        return studentId;
    }

    public int getCredits() {
        return credits;
    }

    public int getFailCount() {
        return failCount;
    }

    public int getYear() {
        return year;
    }

    public double getGpa() {
        return gpa;
    }

    public String getMajor() {
        return major;
    }

    public List<Course> getEnrolledCourses() {
        return Collections.unmodifiableList(enrolledCourses);
    }

    public Transcript getTranscript() {
        return transcript;
    }

    public Researcher getSupervisor() {
        return supervisor;
    }

    public void updateGpaFromTranscript() {
        this.gpa = transcript.getGPA();
    }

    public void incrementFailCount() {
        failCount++;
    }

    public void enrollCourse(Course course) throws CreditLimitExceededException {
        if (credits + course.getCredits() > MAX_CREDITS) {
            throw new CreditLimitExceededException("Credit limit exceeded for student " + getUsername());
        }
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            credits += course.getCredits();
        }
    }

    public void dropCourse(Course course) {
        if (enrolledCourses.remove(course)) {
            credits -= course.getCredits();
        }
    }

    public void assignSupervisor(Researcher supervisor) throws LowHIndexSupervisorException {
        if (year == 4) {
            if (supervisor == null) {
                throw new LowHIndexSupervisorException("Fourth-year students must have a research supervisor.");
            }
            if (supervisor.getHIndex() < 3) {
                throw new LowHIndexSupervisorException(
                        "Supervisor h-index is too low: " + supervisor.getHIndex());
            }
        }
        this.supervisor = supervisor;
    }

    public void ensureResearchSupervisorRequirement() throws LowHIndexSupervisorException {
        if (year == 4 && supervisor == null) {
            throw new LowHIndexSupervisorException(
                    "Fourth-year students must have a research supervisor with h-index >= 3.");
        }
    }

    @Override
    public UserType getUserType() {
        return UserType.STUDENT;
    }
}
