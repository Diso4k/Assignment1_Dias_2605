import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class SocialNetwork {
    private String name;
    private String website;
    private List<Profile> profiles;

    public SocialNetwork(String name, String website) {
        this.name = name;
        this.website = website;
        this.profiles = new ArrayList<>();
    }

    // ----- Methods -----
    public boolean registerProfile(Profile profile) {
        if (profiles.contains(profile)) {
            return false; // username already taken
        }
        profiles.add(profile);
        return true;
    }

    public Profile findProfile(String username) {
        for (Profile p : profiles) {
            if (p.getUsername().equalsIgnoreCase(username)) {
                return p;
            }
        }
        return null;
    }

    public Post getMostLikedPost() {
        Post best = null;
        for (Profile profile : profiles) {
            for (Post post : profile.getPosts()) {
                if (best == null || post.isMorePopularThan(best)) {
                    best = post;
                }
            }
        }
        return best;
    }

    public Profile getMostFollowedProfile() {
        Profile best = null;
        for (Profile p : profiles) {
            if (best == null || p.getFollowers().size() > best.getFollowers().size()) {
                best = p;
            }
        }
        return best;
    }

    public int getTotalPosts() {
        int total = 0;
        for (Profile p : profiles) {
            total += p.getPosts().size();
        }
        return total;
    }

    // ----- Getters and setters -----
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }

    public List<Profile> getProfiles() { return profiles; }

    @Override
    public String toString() {
        return name + " (" + website + ") - profiles: " + profiles.size()
                + ", posts: " + getTotalPosts();
    }
}
or;