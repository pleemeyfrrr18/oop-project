package intranet.research;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ResearchPaper implements Comparable<ResearchPaper>, Serializable {
    private static final long serialVersionUID = 1L;

    private final String title;
    private final List<String> authors;
    private final String journal;
    private final int pages;
    private final LocalDate publicationDate;
    private final String doi;
    private final int citations;

    public ResearchPaper(String title, List<String> authors, String journal, int pages,
                         LocalDate publicationDate, String doi, int citations) {
        this.title = title;
        this.authors = new ArrayList<>(authors);
        this.journal = journal;
        this.pages = pages;
        this.publicationDate = publicationDate;
        this.doi = doi;
        this.citations = citations;
    }

    public String getTitle() {
        return title;
    }

    public List<String> getAuthors() {
        return List.copyOf(authors);
    }

    public String getJournal() {
        return journal;
    }

    public int getPages() {
        return pages;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public String getDoi() {
        return doi;
    }

    public int getCitations() {
        return citations;
    }

    @Override
    public int compareTo(ResearchPaper other) {
        return this.publicationDate.compareTo(other.publicationDate);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResearchPaper other)) {
            return false;
        }
        return Objects.equals(doi, other.doi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(doi);
    }

    @Override
    public String toString() {
        return "ResearchPaper{title='%s', journal='%s', pages=%d, date=%s, doi='%s', citations=%d}"
                .formatted(title, journal, pages, publicationDate, doi, citations);
    }
}
