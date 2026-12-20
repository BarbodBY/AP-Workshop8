import java.io.Serializable;
import java.time.LocalDate;

public class Note implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String title;
    private final String content;
    private final LocalDate date;

    public Note(String title, String content, LocalDate date) {
        this.title = title;
        this.content = content;
        this.date = date;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public LocalDate getDate() {
        return date;
    }
}