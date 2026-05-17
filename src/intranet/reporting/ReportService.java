package intranet.reporting;

import intranet.course.Course;
import intranet.course.Mark;
import intranet.research.ResearchPaper;
import intranet.research.Researcher;
import intranet.users.User;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Optional;

public class ReportService {
    public String generateTranscriptReport(intranet.users.Student student) {
        return student.getTranscript().toString();
    }

    public String generateMarkStatistics(Course course) {
        DoubleSummaryStatistics stats = course.getStudents().stream()
                .map(student -> student.getTranscript().getMarks().get(course))
                .filter(mark -> mark != null)
                .mapToDouble(Mark::overallGrade)
                .summaryStatistics();

        if (stats.getCount() == 0) {
            return "No marks recorded for course " + course.getCourseCode();
        }

        return """
                Mark statistics for %s
                Students graded: %d
                Average: %.2f
                Highest: %.2f
                Lowest: %.2f
                """.formatted(course.getCourseCode(), stats.getCount(), stats.getAverage(), stats.getMax(), stats.getMin());
    }

    public List<ResearchPaper> getAllResearchPapersSorted(List<? extends Researcher> researchers,
                                                          Comparator<ResearchPaper> comparator) {
        return researchers.stream()
                .flatMap(researcher -> researcher.getResearchPapers().stream())
                .distinct()
                .sorted(comparator)
                .toList();
    }

    public Optional<Researcher> getTopCitedResearcherBySchoolAndYear(List<User> users, String school, int year) {
        return users.stream()
                .filter(Researcher.class::isInstance)
                .map(Researcher.class::cast)
                .filter(researcher -> researcher.getSchool().equalsIgnoreCase(school))
                .filter(researcher -> researcher.getResearchPapers().stream()
                        .anyMatch(paper -> paper.getPublicationDate().getYear() == year))
                .max(Comparator.comparingInt(Researcher::getTotalCitations));
    }
}
