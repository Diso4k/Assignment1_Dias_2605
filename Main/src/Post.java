import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Post {
    private static int nextId = 1;
    private int id;
    private String content;
    private int likes;
    private LocalDateTime createdAt;
    private Profile author;
}
