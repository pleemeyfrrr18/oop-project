package intranet.comparators;

import intranet.research.ResearchPaper;

import java.util.Comparator;

public class DateComparator implements Comparator<ResearchPaper> {
    @Override
    public int compare(ResearchPaper first, ResearchPaper second) {
        return second.getPublicationDate().compareTo(first.getPublicationDate());
    }
}
