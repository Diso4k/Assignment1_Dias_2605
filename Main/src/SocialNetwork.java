import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SocialNetwork {
    private String name;
    private String website;
    private final List<Profile> profiles;

    public SocialNetwork(String name, String website) {
        this.name = name;
        this.website = website;
        this.profiles = new ArrayList<>();
    }

    // ----- Methods -----
    /** Registers a profile. Usernames are unique, whatever the profile type is. */
    public boolean registerProfile(Profile profile) {
        if (profile == null || findProfile(profile.getUsername()) != null) {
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

    /** The data pool of posts: every post of every profile in the network. */
    public List<Post> getAllPosts() {
        List<Post> all = new ArrayList<>();
        for (Profile p : profiles) {
            all.addAll(p.getPosts());
        }
        return all;
    }

    public Post getMostLikedPost() {
        Post best = null;
        for (Post post : getAllPosts()) {
            if (best == null || post.isMorePopularThan(best)) {
                best = post;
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
        return getAllPosts().size();
    }

    // ----- Filtering -----
    public List<Post> filterPostsByMinLikes(int minLikes) {
        List<Post> result = new ArrayList<>();
        for (Post post : getAllPosts()) {
            if (post.getLikes() >= minLikes) {
                result.add(post);
            }
        }
        return result;
    }

    public List<Post> filterPostsByType(String type) {
        List<Post> result = new ArrayList<>();
        for (Post post : getAllPosts()) {
            if (post.getPostType().equalsIgnoreCase(type)) {
                result.add(post);
            }
        }
        return result;
    }

    public List<Post> filterPostsByAuthor(String username) {
        List<Post> result = new ArrayList<>();
        for (Post post : getAllPosts()) {
            if (post.getAuthor().getUsername().equalsIgnoreCase(username)) {
                result.add(post);
            }
        }
        return result;
    }

    public List<Profile> filterProfilesByAge(int minAge, int maxAge) {
        List<Profile> result = new ArrayList<>();
        for (Profile p : profiles) {
            if (p.getAge() >= minAge && p.getAge() <= maxAge) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Profile> filterProfilesByType(String type) {
        List<Profile> result = new ArrayList<>();
        for (Profile p : profiles) {
            if (p.getProfileType().equalsIgnoreCase(type)) {
                result.add(p);
            }
        }
        return result;
    }

    // ----- Searching -----
    /** Finds posts whose text contains the keyword (ignoring upper/lower case). */
    public List<Post> searchPostsByKeyword(String keyword) {
        List<Post> result = new ArrayList<>();
        if (keyword == null || keyword.trim().isEmpty()) {
            return result;
        }
        String key = keyword.trim().toLowerCase();
        for (Post post : getAllPosts()) {
            if (post.getContent().toLowerCase().contains(key)) {
                result.add(post);
            }
        }
        return result;
    }

    /** Finds profiles whose username or display name contains the text. */
    public List<Profile> searchProfilesByName(String text) {
        List<Profile> result = new ArrayList<>();
        if (text == null || text.trim().isEmpty()) {
            return result;
        }
        String key = text.trim().toLowerCase();
        for (Profile p : profiles) {
            if (p.getUsername().toLowerCase().contains(key)
                    || p.getDisplayName().toLowerCase().contains(key)) {
                result.add(p);
            }
        }
        return result;
    }

    // ----- Sorting -----
    // Every method returns a NEW sorted list, the network's own data stays untouched.
    public List<Post> sortPostsByLikes() {
        List<Post> sorted = getAllPosts();
        sorted.sort(Comparator.comparingInt(Post::getLikes).reversed());
        return sorted;
    }

    public List<Post> sortPostsByEngagement() {
        List<Post> sorted = getAllPosts();
        sorted.sort(Comparator.comparingDouble(Post::calculateEngagementScore).reversed());
        return sorted;
    }

    public List<Post> sortPostsByDate(boolean newestFirst) {
        List<Post> sorted = getAllPosts();
        Collections.sort(sorted); // natural order of Post (Comparable): oldest first
        if (newestFirst) {
            Collections.reverse(sorted);
        }
        return sorted;
    }

    public List<Profile> sortProfilesByFollowers() {
        List<Profile> sorted = new ArrayList<>(profiles);
        sorted.sort((a, b) -> Integer.compare(b.getFollowers().size(), a.getFollowers().size()));
        return sorted;
    }

    public List<Profile> sortProfilesByInfluence() {
        List<Profile> sorted = new ArrayList<>(profiles);
        sorted.sort((a, b) -> Double.compare(b.getInfluenceScore(), a.getInfluenceScore()));
        return sorted;
    }

    public List<Profile> sortProfilesByUsername() {
        List<Profile> sorted = new ArrayList<>(profiles);
        sorted.sort((a, b) -> a.getUsername().compareToIgnoreCase(b.getUsername()));
        return sorted;
    }

    // ----- Getters and setters -----
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }

    // Encapsulation: read-only view, profiles can only be added through registerProfile()
    public List<Profile> getProfiles() { return Collections.unmodifiableList(profiles); }

    @Override
    public String toString() {
        return name + " (" + website + ") - profiles: " + profiles.size()
                + ", posts: " + getTotalPosts();
    }
}
