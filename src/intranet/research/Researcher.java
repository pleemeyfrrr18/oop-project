package intranet.research;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public interface Researcher extends Serializable {
    List<ResearchPaper> getResearchPapers();

    Set<ResearchProject> getResearchProjects();

    String getResearcherName();

    String getSchool();

    default void addPaper(ResearchPaper paper) {
        getResearchPapers().add(paper);
    }

    default void joinProject(ResearchProject project) {
        getResearchProjects().add(project);
    }

    default void printPapers(Comparator<ResearchPaper> comparator) {
        List<ResearchPaper> sorted = new ArrayList<>(getResearchPapers());
        sorted.sort(comparator);
        sorted.forEach(System.out::println);
    }

    default int getTotalCitations() {
        return getResearchPapers().stream().mapToInt(ResearchPaper::getCitations).sum();
    }

    default int getHIndex() {
        List<Integer> citations = getResearchPapers().stream()
                .map(ResearchPaper::getCitations)
                .sorted(Comparator.reverseOrder())
                .toList();
        int hIndex = 0;
        for (int i = 0; i < citations.size(); i++) {
            if (citations.get(i) >= i + 1) {
                hIndex = i + 1;
            }
        }
        return hIndex;
    }
}
