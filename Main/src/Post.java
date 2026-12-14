import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Abstract parent of all post types (TextPost, PhotoPost, VideoPost).
 * It cannot be instantiated directly: each child defines its own type
 * and its own way to calculate engagement (polymorphism).
 */
public abstract class Post implements Likeable, Comparable<Post> {
    private static int nextId = 1;

    private final int id;
    private final Profile author;
    private final LocalDateTime createdAt;
    private String content;
    private int likes;

    protected Post(Profile author, String content) {
        this(author, content, LocalDateTime.now());
    }

    protected Post(Profile author, String content, LocalDateTime createdAt) {
        if (author == null) {
            throw new IllegalArgumentException("Author cannot be null");
        }
        if (createdAt == null) {
            throw new IllegalArgumentException("Creation time cannot be null");
        }
        validateContent(content);
        this.id = nextId++;
        this.author = author;
        this.content = content.trim();
        this.createdAt = createdAt;
        this.likes = 0;
    }

    // ----- Abstract methods: every child MUST implement them -----
    public abstract String getPostType();

    public abstract double calculateEngagementScore();

    // ----- Likeable -----
    @Override
    public void like() {
        likes++;
    }

    @Override
    public void unlike() {
        if (likes > 0) {
            likes--;
        }
    }

    @Override
    public int getLikes() {
        return likes;
    }

    /** Returns true if this post has more likes than the other one. */
    public boolean isMorePopularThan(Post other) {
        return this.likes > other.likes;
    }

    // ----- Getters and setters (with validation = encapsulation) -----
    public int getId() { return id; }

    public Profile getAuthor() { return author; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public String getContent() { return content; }

    public void setContent(String content) {
        validateContent(content);
        this.content = content.trim();
    }

    public void setLikes(int likes) {
        if (likes < 0) {
            throw new IllegalArgumentException("Likes cannot be negative");
        }
        this.likes = likes;
    }

    private static void validateContent(String content) {
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Post content cannot be empty");
        }
    }

    // ----- Comparable: natural order = oldest first -----
    @Override
    public int compareTo(Post other) {
        int byDate = createdAt.compareTo(other.createdAt);
        return byDate != 0 ? byDate : Integer.compare(id, other.id);
    }

    // ----- equals / hashCode / toString -----
    // Two posts are equal if they are the same type, have the same author and the same content
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Post post = (Post) o;
        return content.equals(post.content)
                && author.getUsername().equals(post.author.getUsername());
    }

    @Override
    public int hashCode() {
        return Objects.hash(content, author.getUsername());
    }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        return "[" + getPostType() + "] Post #" + id + " by @" + author.getUsername()
                + " [" + createdAt.format(f) + "]: \"" + content + "\" (likes: " + likes + ")";
    }
}
