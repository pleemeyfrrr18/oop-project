package intranet.management;

import intranet.auth.ObservableService;
import intranet.research.ResearchPaper;
import intranet.research.ResearchProject;
import intranet.research.Researcher;
import intranet.users.User;

import java.util.Comparator;
import java.util.List;

public class ResearchManagement extends ObservableService {
    public void addPaper(Researcher researcher, ResearchPaper paper, User actor) {
        researcher.addPaper(paper);
        notifyObservers("ADD_PAPER " + paper.getTitle(), actor);
    }

    public void joinProject(User user, ResearchProject project) throws Exception {
        project.addParticipant(user);
        notifyObservers("JOIN_PROJECT " + project.getTopic(), user);
    }

    public void addParticipant(Researcher researcher, ResearchProject project, User actor) {
        project.addParticipant(researcher);
        notifyObservers("ADD_PROJECT_PARTICIPANT " + project.getTopic(), actor);
    }

    public List<ResearchPaper> comparePapers(List<ResearchPaper> papers, Comparator<ResearchPaper> comparator) {
        return papers.stream().sorted(comparator).toList();
    }

    public void printPapers(Researcher researcher, Comparator<ResearchPaper> comparator) {
        researcher.printPapers(comparator);
    }
}
