import java.time.LocalDateTime;
import java.util.Objects;

public class PhotoPost extends Post {
    private final String imageUrl;
    private String filter;

    public PhotoPost(Profile author, String content, String imageUrl, String filter) {
        this(author, content, imageUrl, filter, LocalDateTime.now());
    }

    public PhotoPost(Profile author, String content, String imageUrl, String filter,
                     LocalDateTime createdAt) {
        super(author, content, createdAt);
        if (imageUrl == null || imageUrl.trim().isEmpty()) {
            throw new IllegalArgumentException("Image URL cannot be empty");
        }
        this.imageUrl = imageUrl.trim();
        this.filter = filter == null ? "None" : filter;
    }

    public String getImageUrl() { return imageUrl; }

    public String getFilter() { return filter; }
    public void setFilter(String filter) { this.filter = filter == null ? "None" : filter; }

    @Override
    public String getPostType() {
        return "PHOTO";
    }

    // Photos get more attention than text: likes are worth double
    @Override
    public double calculateEngagementScore() {
        return getLikes() * 2.0;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        PhotoPost other = (PhotoPost) o; // safe: super.equals checks the exact class
        return imageUrl.equals(other.imageUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), imageUrl);
    }

    @Override
    public String toString() {
        return super.toString() + " | image: " + imageUrl + ", filter: " + filter;
    }
}
