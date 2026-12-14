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

    // Constructor with main attributes
    public Post(Profile author, String content) {
        this.id = nextId++;
        this.author = author;
        this.content = content;
        this.likes = 0;
        this.createdAt = LocalDateTime.now();
    }

    public Post(Profile author, String content, int likes) {
        this(author, content);
        this.likes = Math.max(0, likes);
    }

}

