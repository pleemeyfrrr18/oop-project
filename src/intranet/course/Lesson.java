package intranet.course;

import java.io.Serializable;
import java.time.LocalDate;

public class Lesson implements Serializable {
    private static final long serialVersionUID = 1L;

    private final LessonType lessonType;
    private final String topic;
    private final LocalDate date;

    public Lesson(LessonType lessonType, String topic, LocalDate date) {
        this.lessonType = lessonType;
        this.topic = topic;
        this.date = date;
    }

    public LessonType getLessonType() {
        return lessonType;
    }

    public String getTopic() {
        return topic;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Lesson{type=%s, topic='%s', date=%s}".formatted(lessonType, topic, date);
    }
}
