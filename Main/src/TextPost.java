import java.time.LocalDateTime;

public class TextPost extends Post {

    public TextPost(Profile author, String content) {
        super(author, content);
    }

    public TextPost(Profile author, String content, LocalDateTime createdAt) {
        super(author, content, createdAt);
    }

    public int getWordCount() {
        return getContent().split("\\s+").length;
    }

    @Override
    public String getPostType() {
        return "TEXT";
    }

    // A text post is worth exactly its likes
    @Override
    public double calculateEngagementScore() {
        return getLikes();
    }

    @Override
    public String toString() {
        return super.toString() + " | words: " + getWordCount();
    }
}
