import java.time.LocalDateTime;
import java.util.Objects;

public class VideoPost extends Post {
    private final String videoUrl;
    private final int durationSeconds;

    public VideoPost(Profile author, String content, String videoUrl, int durationSeconds) {
        this(author, content, videoUrl, durationSeconds, LocalDateTime.now());
    }

    public VideoPost(Profile author, String content, String videoUrl, int durationSeconds,
                     LocalDateTime createdAt) {
        super(author, content, createdAt);
        if (videoUrl == null || videoUrl.trim().isEmpty()) {
            throw new IllegalArgumentException("Video URL cannot be empty");
        }
        if (durationSeconds <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        this.videoUrl = videoUrl.trim();
        this.durationSeconds = durationSeconds;
    }

    public String getVideoUrl() { return videoUrl; }

    public int getDurationSeconds() { return durationSeconds; }

    @Override
    public String getPostType() {
        return "VIDEO";
    }

    // Videos are the most engaging: likes are worth triple, plus a bonus for watch time
    @Override
    public double calculateEngagementScore() {
        return getLikes() * 3.0 + durationSeconds / 60.0;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        VideoPost other = (VideoPost) o;
        return durationSeconds == other.durationSeconds && videoUrl.equals(other.videoUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), videoUrl, durationSeconds);
    }

    @Override
    public String toString() {
        return super.toString() + " | video: " + videoUrl + ", " + durationSeconds + " s";
    }
}
