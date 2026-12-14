import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Profile {
    private static final int MIN_AGE = 13;

    private final String username;
    private String displayName;
    private String bio;
    private int age;
    private final List<Post> posts;
    private final List<Profile> following;
    private final List<Profile> followers;

    // Constructor with all attributes
    public Profile(String username, String displayName, String bio, int age) {
        requireText(username, "Username");
        requireText(displayName, "Display name");
        validateAge(age);
        this.username = username.trim();
        this.displayName = displayName.trim();
        this.bio = bio == null ? "" : bio;
        this.age = age;
        this.posts = new ArrayList<>();
        this.following = new ArrayList<>();
        this.followers = new ArrayList<>();
    }

    // Constructor with minimal info
    public Profile(String username, String displayName) {
        this(username, displayName, "", 18);
    }

    // ----- Methods -----
    public TextPost createPost(String content) {
        TextPost post = new TextPost(this, content);
        publish(post);
        return post;
    }

    public PhotoPost createPhotoPost(String content, String imageUrl, String filter) {
        PhotoPost post = new PhotoPost(this, content, imageUrl, filter);
        publish(post);
        return post;
    }

    public VideoPost createVideoPost(String content, String videoUrl, int durationSeconds) {
        VideoPost post = new VideoPost(this, content, videoUrl, durationSeconds);
        publish(post);
        return post;
    }

    /** Adds an already created post to this profile (only the author can publish it). */
    public void publish(Post post) {
        if (post.getAuthor() != this) {
            throw new IllegalArgumentException("A profile can only publish its own posts");
        }
        for (Post p : posts) {
            if (p == post) {
                return; // already published
            }
        }
        posts.add(post);
    }

    public void follow(Profile other) {
        if (other == this || following.contains(other)) {
            return;
        }
        following.add(other);
        other.followers.add(this);
    }

    public void unfollow(Profile other) {
        if (following.remove(other)) {
            other.followers.remove(this);
        }
    }

    public int getTotalLikes() {
        int total = 0;
        for (Post p : posts) {
            total += p.getLikes();
        }
        return total;
    }

    // ----- Polymorphic methods: child profiles override them -----
    public String getProfileType() {
        return "PERSONAL";
    }

    public double getInfluenceScore() {
        return followers.size() + getTotalLikes() * 0.5;
    }

    // ----- Getters and setters -----
    public String getUsername() { return username; }

    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) {
        requireText(displayName, "Display name");
        this.displayName = displayName.trim();
    }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio == null ? "" : bio; }

    public int getAge() { return age; }
    public void setAge(int age) {
        validateAge(age);
        this.age = age;
    }

    // Encapsulation: outside code gets read-only views and cannot break our lists
    public List<Post> getPosts() { return Collections.unmodifiableList(posts); }
    public List<Profile> getFollowing() { return Collections.unmodifiableList(following); }
    public List<Profile> getFollowers() { return Collections.unmodifiableList(followers); }

    // ----- Validation helpers -----
    private static void requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
    }

    private static void validateAge(int age) {
        if (age < MIN_AGE) {
            throw new IllegalArgumentException("Minimum age is " + MIN_AGE);
        }
    }

    // ----- equals / hashCode / toString -----
    // Profiles are equal if they are the same type and have the same username
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Profile profile = (Profile) o;
        return Objects.equals(username, profile.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username);
    }

    @Override
    public String toString() {
        return "[" + getProfileType() + "] @" + username + " (" + displayName + "), age " + age
                + ", bio: \"" + bio + "\", posts: " + posts.size()
                + ", followers: " + followers.size()
                + ", following: " + following.size();
    }
}
