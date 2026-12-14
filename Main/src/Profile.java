import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Profile {
    private String username;
    private String displayName;
    private String bio;
    private int age;
    private List<Post> posts;
    private List<Profile> following;
    private List<Profile> followers;

    //attributes
    public Profile(String username, String displayName, String bio, int age) {
        this.username = username;
        this.displayName = displayName;
        this.bio = bio;
        this.age = age;
        this.posts = new ArrayList<>();
        this.following = new ArrayList<>();
        this.followers = new ArrayList<>();
    }

    public Profile(String username, String displayName) {
        this(username, displayName, "", 18);
    }

//methods
    public Post createPost(String content) {
        Post post = new Post(this, content);
        posts.add(post);
        return post;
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
    //getter and setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public List<Post> getPosts() { return posts; }
    public List<Profile> getFollowing() { return following; }
    public List<Profile> getFollowers() { return followers; }

    // ----- equals / hashCode / toString -----
    // Profiles are equal if they have the same username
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
        return "@" + username + " (" + displayName + "), age " + age
                + ", bio: \"" + bio + "\", posts: " + posts.size()
                + ", followers: " + followers.size()
                + ", following: " + following.size();
    }
}
}