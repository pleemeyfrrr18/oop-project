package intranet.comparators;

import intranet.research.ResearchPaper;

import java.util.Comparator;

public class CitationComparator implements Comparator<ResearchPaper> {
    @Override
    public int compare(ResearchPaper first, ResearchPaper second) {
        return Integer.compare(second.getCitations(), first.getCitations());
    }
}
