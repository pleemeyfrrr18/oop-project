package intranet.users;

import intranet.factory.UserType;
import intranet.research.ResearchPaper;
import intranet.research.ResearchProject;
import intranet.research.Researcher;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class ResearchEmployee extends Employee implements Researcher {
    private static final long serialVersionUID = 1L;

    private final List<ResearchPaper> papers = new ArrayList<>();
    private final Set<ResearchProject> projects = new LinkedHashSet<>();

    public ResearchEmployee(int id, String username, String password, String fullName, String school,
                            String employeeId, LocalDate hireDate, double salary) {
        super(id, username, password, fullName, school, employeeId, hireDate, salary);
    }

    @Override
    public List<ResearchPaper> getResearchPapers() {
        return papers;
    }

    @Override
    public Set<ResearchProject> getResearchProjects() {
        return projects;
    }

    @Override
    public String getResearcherName() {
        return getFullName();
    }

    @Override
    public UserType getUserType() {
        return UserType.RESEARCH_EMPLOYEE;
    }
}
