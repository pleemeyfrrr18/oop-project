package intranet.app;

import intranet.auth.AuthenticationService;
import intranet.auth.Logger;
import intranet.comparators.CitationComparator;
import intranet.comparators.DateComparator;
import intranet.comparators.LengthComparator;
import intranet.course.Course;
import intranet.course.Lesson;
import intranet.course.LessonType;
import intranet.course.Mark;
import intranet.course.TeacherTitle;
import intranet.exceptions.CreditLimitExceededException;
import intranet.exceptions.LowHIndexSupervisorException;
import intranet.exceptions.UnauthorizedAccessException;
import intranet.factory.UserFactory;
import intranet.factory.UserType;
import intranet.management.CourseManagement;
import intranet.management.MarkManagement;
import intranet.management.ResearchManagement;
import intranet.management.StudentManagement;
import intranet.registration.RegistrationManager;
import intranet.reporting.ReportService;
import intranet.research.ResearchPaper;
import intranet.research.ResearchProject;
import intranet.research.Researcher;
import intranet.storage.DataStorage;
import intranet.storage.UniversityData;
import intranet.users.Admin;
import intranet.users.Lecturer;
import intranet.users.Manager;
import intranet.users.Professor;
import intranet.users.ResearchStudent;
import intranet.users.Student;
import intranet.users.Teacher;
import intranet.users.User;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class UniversityConsoleApp {
    private static final Path DATA_FILE = Path.of("data", "university-data.ser");

    private final DataStorage dataStorage = DataStorage.getInstance();
    private final AuthenticationService authService = AuthenticationService.getInstance();
    private final CourseManagement courseManagement = new CourseManagement();
    private final MarkManagement markManagement = new MarkManagement();
    private final ResearchManagement researchManagement = new ResearchManagement();
    private final RegistrationManager registrationManager = new RegistrationManager();
    private final ReportService reportService = new ReportService();
    private StudentManagement studentManagement;
    private Logger logger;

    public void run() {
        loadOrSeedData();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println();
                System.out.println("=== UNIVERSITY INTRANET ===");
                System.out.println("1. Login");
                System.out.println("2. Save data");
                System.out.println("0. Exit");
                System.out.print("Select option: ");
                String input = scanner.nextLine();

                switch (input) {
                    case "1" -> loginFlow(scanner);
                    case "2" -> saveData();
                    case "0" -> {
                        saveData();
                        running = false;
                    }
                    default -> System.out.println("Unknown option.");
                }
            }
        }
    }

    private void loadOrSeedData() {
        try {
            dataStorage.load(DATA_FILE);
        } catch (IOException | ClassNotFoundException exception) {
            System.out.println("Could not load saved data. Starting with demo dataset.");
        }

        UniversityData data = dataStorage.getData();
        if (data.getUsers().isEmpty()) {
            seedData(data);
        }

        logger = new Logger(data.getLogs());
        authService.addObserver(logger);
        courseManagement.addObserver(logger);
        markManagement.addObserver(logger);
        researchManagement.addObserver(logger);
        registrationManager.addObserver(logger);
        studentManagement = new StudentManagement(data.getCourses());
    }

    private void seedData(UniversityData data) {
        Admin admin = (Admin) UserFactory.createUser(UserType.ADMIN, 1, "admin", "admin123", "System Admin",
                "Administration");
        admin.addPermission("MANAGE_USERS");
        admin.addPermission("VIEW_LOGS");

        Manager manager = (Manager) UserFactory.createUser(UserType.MANAGER, 2, "manager", "manager123",
                "Department Manager", "Computer Science");
        Lecturer lecturer = new Lecturer(3, "lecturer", "teach123", "Aruzhan Sarsen", "Computer Science",
                "E300", LocalDate.of(2021, 9, 1), 420000, "T300", TeacherTitle.SENIOR_LECTOR);
        Professor professor = new Professor(4, "professor", "prof123", "Dias Omarov", "Computer Science",
                "E400", LocalDate.of(2017, 9, 1), 650000, "P400");
        Student student = new Student(5, "student", "stud123", "Aigerim Nur", "Computer Science",
                "S500", 2, "Software Engineering");
        ResearchStudent researchStudent = new ResearchStudent(6, "research4", "stud123", "Nursultan Bek",
                "Computer Science", "RS600", 4, "Computer Science");

        ResearchPaper paper1 = new ResearchPaper("AI in Education",
                List.of("Dias Omarov", "Aruzhan Sarsen"),
                "KBTU Journal", 12, LocalDate.of(2024, 4, 10), "10.1000/ai-ed-2024", 14);
        ResearchPaper paper2 = new ResearchPaper("Distributed Campus Systems",
                List.of("Dias Omarov"),
                "IEEE Access", 16, LocalDate.of(2023, 11, 3), "10.1000/dcs-2023", 9);
        ResearchPaper paper3 = new ResearchPaper("Secure Intranet Services",
                List.of("Dias Omarov", "Nursultan Bek"),
                "Springer CS", 10, LocalDate.of(2025, 2, 14), "10.1000/sec-intra-2025", 4);

        professor.addPaper(paper1);
        professor.addPaper(paper2);
        professor.addPaper(paper3);
        lecturer.addPaper(new ResearchPaper("Console UX for Learning Systems",
                List.of("Aruzhan Sarsen"),
                "Education Tech Review", 8, LocalDate.of(2024, 9, 20), "10.1000/ux-2024", 5));

        try {
            researchStudent.assignSupervisor(professor);
        } catch (LowHIndexSupervisorException exception) {
            throw new IllegalStateException(exception);
        }

        Course oop = new Course("OOP301", "Object-Oriented Programming", 5);
        Course researchMethods = new Course("RES401", "Research Methods", 4);

        oop.addInstructor(lecturer);
        researchMethods.addInstructor(professor);
        oop.addLesson(new Lesson(LessonType.LECTURE, "Inheritance and Polymorphism", LocalDate.now().plusDays(1)));
        oop.addLesson(new Lesson(LessonType.PRACTICE, "Java Collections", LocalDate.now().plusDays(3)));
        researchMethods.addLesson(new Lesson(LessonType.LECTURE, "Research Metrics", LocalDate.now().plusDays(2)));
        oop.setRoom("B-201");
        researchMethods.setRoom("C-410");

        try {
            student.enrollCourse(oop);
            oop.addStudent(student);
            researchStudent.enrollCourse(researchMethods);
            researchMethods.addStudent(researchStudent);
        } catch (CreditLimitExceededException exception) {
            throw new IllegalStateException(exception);
        }

        ResearchProject project = new ResearchProject("Research-Oriented University Console Application");
        project.addPaper(paper1);
        project.addPaper(paper3);
        project.addParticipant((Researcher) professor);
        project.addParticipant((Researcher) lecturer);
        project.addParticipant((Researcher) researchStudent);

        data.addUser(admin);
        data.addUser(manager);
        data.addUser(lecturer);
        data.addUser(professor);
        data.addUser(student);
        data.addUser(researchStudent);
        data.addCourse(oop);
        data.addCourse(researchMethods);
        data.addResearchProject(project);
    }

    private void loginFlow(Scanner scanner) {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        User user = authService.login(username, password, dataStorage.getData());
        if (user == null) {
            System.out.println("Invalid credentials.");
            return;
        }

        System.out.println("Welcome, " + user.getFullName() + " (" + user.getUserType() + ")");
        try {
            if (user instanceof Admin admin) {
                adminMenu(scanner, admin);
            } else if (user instanceof Manager manager) {
                managerMenu(scanner, manager);
            } else if (user instanceof Teacher teacher) {
                teacherMenu(scanner, teacher);
            } else if (user instanceof Student student) {
                studentMenu(scanner, student);
            } else {
                generalUserMenu(scanner, user);
            }
        } finally {
            authService.logout();
        }
    }

    private void adminMenu(Scanner scanner, Admin admin) {
        boolean active = true;
        while (active) {
            System.out.println();
            System.out.println("1. List users");
            System.out.println("2. Create demo user");
            System.out.println("3. View logs");
            System.out.println("0. Logout");
            System.out.print("Select option: ");
            String input = scanner.nextLine();

            switch (input) {
                case "1" -> dataStorage.getData().getUsers().forEach(System.out::println);
                case "2" -> createUserFlow(scanner, admin);
                case "3" -> admin.viewLogs(dataStorage.getData()).forEach(System.out::println);
                case "0" -> active = false;
                default -> System.out.println("Unknown option.");
            }
        }
    }

    private void createUserFlow(Scanner scanner, Admin admin) {
        System.out.println("Choose type: STUDENT, RESEARCH_STUDENT, TEACHER, PROFESSOR, MANAGER, ADMIN");
        String typeRaw = scanner.nextLine().trim().toUpperCase();
        try {
            UserType type = UserType.valueOf(typeRaw);
            int nextId = dataStorage.getData().getUsers().size() + 100;
            User user = UserFactory.createUser(type, nextId, type.name().toLowerCase() + nextId,
                    "pass123", type.name() + " User", "Computer Science");
            admin.addUser(dataStorage.getData(), user);
            logger.onAction("CREATE_USER " + user.getUsername(), admin);
            System.out.println("Created user: " + user);
            System.out.println("Default password: pass123");
        } catch (IllegalArgumentException exception) {
            System.out.println("Unsupported user type.");
        }
    }

    private void managerMenu(Scanner scanner, Manager manager) {
        boolean active = true;
        while (active) {
            System.out.println();
            System.out.println("1. View courses");
            System.out.println("2. Course mark statistics");
            System.out.println("3. Top cited researcher by school/year");
            System.out.println("4. List research projects");
            System.out.println("0. Logout");
            System.out.print("Select option: ");
            String input = scanner.nextLine();

            switch (input) {
                case "1" -> dataStorage.getData().getCourses().forEach(System.out::println);
                case "2" -> {
                    Course course = promptCourse(scanner);
                    if (course != null) {
                        System.out.println(reportService.generateMarkStatistics(course));
                    }
                }
                case "3" -> {
                    System.out.print("School: ");
                    String school = scanner.nextLine();
                    System.out.print("Year: ");
                    int year = Integer.parseInt(scanner.nextLine());
                    reportService.getTopCitedResearcherBySchoolAndYear(dataStorage.getData().getUsers(), school, year)
                            .ifPresentOrElse(
                                    researcher -> System.out.println(
                                            researcher.getResearcherName() + " | h-index=" + researcher.getHIndex()
                                                    + " | citations=" + researcher.getTotalCitations()),
                                    () -> System.out.println("No researcher found for that filter."));
                }
                case "4" -> dataStorage.getData().getResearchProjects().forEach(System.out::println);
                case "0" -> active = false;
                default -> System.out.println("Unknown option.");
            }
        }
    }

    private void teacherMenu(Scanner scanner, Teacher teacher) {
        boolean active = true;
        while (active) {
            System.out.println();
            System.out.println("1. View my courses");
            System.out.println("2. Add lesson");
            System.out.println("3. Put mark");
            System.out.println("4. Print my papers by citations");
            System.out.println("5. Print my papers by date");
            System.out.println("6. Print my papers by length");
            System.out.println("0. Logout");
            System.out.print("Select option: ");
            String input = scanner.nextLine();

            switch (input) {
                case "1" -> teacher.getCourses().forEach(System.out::println);
                case "2" -> addLessonFlow(scanner, teacher);
                case "3" -> putMarkFlow(scanner, teacher);
                case "4" -> printResearchPapersIfPossible(teacher, new CitationComparator());
                case "5" -> printResearchPapersIfPossible(teacher, new DateComparator());
                case "6" -> printResearchPapersIfPossible(teacher, new LengthComparator());
                case "0" -> active = false;
                default -> System.out.println("Unknown option.");
            }
        }
    }

    private void printResearchPapersIfPossible(Teacher teacher, java.util.Comparator<ResearchPaper> comparator) {
        if (teacher instanceof Researcher researcher) {
            researchManagement.printPapers(researcher, comparator);
            return;
        }
        System.out.println("This teacher is not registered as a researcher.");
    }

    private void addLessonFlow(Scanner scanner, Teacher teacher) {
        Course course = promptTeacherCourse(scanner, teacher);
        if (course == null) {
            return;
        }
        System.out.print("Topic: ");
        String topic = scanner.nextLine();
        System.out.print("Type (LECTURE/PRACTICE): ");
        LessonType type = LessonType.valueOf(scanner.nextLine().trim().toUpperCase());
        courseManagement.addLesson(course, new Lesson(type, topic, LocalDate.now().plusDays(7)), teacher);
        System.out.println("Lesson added.");
    }

    private void putMarkFlow(Scanner scanner, Teacher teacher) {
        Course course = promptTeacherCourse(scanner, teacher);
        if (course == null) {
            return;
        }
        System.out.print("Student ID: ");
        String studentId = scanner.nextLine();
        Student student = dataStorage.getData().findStudentById(studentId).orElse(null);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        try {
            System.out.print("First attestation: ");
            double a1 = Double.parseDouble(scanner.nextLine());
            System.out.print("Second attestation: ");
            double a2 = Double.parseDouble(scanner.nextLine());
            System.out.print("Final exam: ");
            double fin = Double.parseDouble(scanner.nextLine());
            markManagement.putMark(teacher, student, course, new Mark(a1, a2, fin));
            System.out.println("Mark saved.");
        } catch (NumberFormatException exception) {
            System.out.println("Please enter numeric values.");
        } catch (UnauthorizedAccessException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private void studentMenu(Scanner scanner, Student student) {
        boolean active = true;
        while (active) {
            System.out.println();
            System.out.println("1. View available courses");
            System.out.println("2. Register course");
            System.out.println("3. View transcript");
            System.out.println("4. View marks");
            System.out.println("5. View supervisor");
            System.out.println("0. Logout");
            System.out.print("Select option: ");
            String input = scanner.nextLine();

            switch (input) {
                case "1" -> studentManagement.viewAvailableCourses(student).forEach(System.out::println);
                case "2" -> registerCourseFlow(scanner, student);
                case "3" -> System.out.println(reportService.generateTranscriptReport(student));
                case "4" -> printMarks(studentManagement.viewMarks(student));
                case "5" -> {
                    if (student.getSupervisor() == null) {
                        System.out.println("No supervisor assigned.");
                    } else {
                        System.out.println(student.getSupervisor().getResearcherName()
                                + " | h-index=" + student.getSupervisor().getHIndex());
                    }
                }
                case "0" -> active = false;
                default -> System.out.println("Unknown option.");
            }
        }
    }

    private void printMarks(Map<Course, Mark> marks) {
        if (marks.isEmpty()) {
            System.out.println("No marks recorded.");
            return;
        }
        marks.forEach((course, mark) -> System.out.println(course.getCourseCode() + ": " + mark));
    }

    private void registerCourseFlow(Scanner scanner, Student student) {
        Course course = promptCourse(scanner);
        if (course == null) {
            return;
        }
        try {
            registrationManager.registerCourse(student, course);
            System.out.println("Course registered.");
        } catch (CreditLimitExceededException | LowHIndexSupervisorException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private void generalUserMenu(Scanner scanner, User user) {
        boolean active = true;
        while (active) {
            System.out.println();
            System.out.println("1. View profile");
            System.out.println("0. Logout");
            System.out.print("Select option: ");
            String input = scanner.nextLine();
            switch (input) {
                case "1" -> System.out.println(user);
                case "0" -> active = false;
                default -> System.out.println("Unknown option.");
            }
        }
    }

    private Course promptCourse(Scanner scanner) {
        System.out.print("Course code: ");
        String code = scanner.nextLine();
        Course course = dataStorage.getData().findCourseByCode(code).orElse(null);
        if (course == null) {
            System.out.println("Course not found.");
        }
        return course;
    }

    private Course promptTeacherCourse(Scanner scanner, Teacher teacher) {
        System.out.print("Course code: ");
        String code = scanner.nextLine();
        return teacher.getCourses().stream()
                .filter(course -> course.getCourseCode().equalsIgnoreCase(code))
                .findFirst()
                .orElseGet(() -> {
                    System.out.println("That course is not assigned to you.");
                    return null;
                });
    }

    private void saveData() {
        try {
            dataStorage.save(DATA_FILE);
            System.out.println("Data saved to " + DATA_FILE);
        } catch (IOException exception) {
            System.out.println("Failed to save data: " + exception.getMessage());
        }
    }
}
