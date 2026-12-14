import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        SocialNetwork network = DataPool.createSampleNetwork();

        // 1. Data pool
        printHeader("1. DATA POOL");
        System.out.println(network);
        printProfiles(network.getProfiles());
        printPosts(network.getAllPosts(), 100);

        // 2. Polymorphism: the same method call behaves differently for each class
        printHeader("2. POLYMORPHISM");
        for (Post post : network.getAllPosts()) {
            System.out.printf("%-6s | engagement = %7.2f | %s%n",
                    post.getPostType(), post.calculateEngagementScore(), post.getContent());
        }
        System.out.println();
        for (Profile p : network.getProfiles()) {
            System.out.printf("%-8s | influence = %7.2f | @%s%n",
                    p.getProfileType(), p.getInfluenceScore(), p.getUsername());
        }
        System.out.println();
        for (Post post : network.filterPostsByAuthor("alice_k")) {
            if (post instanceof PhotoPost) {
                System.out.println("Photo file of post #" + post.getId() + ": "
                        + ((PhotoPost) post).getImageUrl());
            }
        }

        // 3. Encapsulation: private data is protected by validation and read-only views
        printHeader("3. ENCAPSULATION");
        Profile alice = network.findProfile("alice_k");
        try {
            network.getProfiles().add(new Profile("hacker", "Hacker"));
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add to the profile list directly (read-only view)");
        }
        try {
            alice.getPosts().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot clear the posts list directly (read-only view)");
        }
        try {
            alice.setAge(5);
        } catch (IllegalArgumentException e) {
            System.out.println("setAge(5) rejected: " + e.getMessage());
        }
        try {
            alice.getPosts().get(0).setLikes(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("setLikes(-10) rejected: " + e.getMessage());
        }
        try {
            new TextPost(alice, "   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Empty post rejected: " + e.getMessage());
        }
        boolean added = network.registerProfile(new BusinessProfile("alice_k", "Alice Shop",
                "Fake", 30, "Fake LLC", "Other"));
        System.out.println("Registering a business profile with a taken username: " + added);

        // 4. equals() and hashCode()
        printHeader("4. EQUALS AND HASHCODE");
        TextPost t1 = new TextPost(alice, "Hello world");
        TextPost t2 = new TextPost(alice, "Hello world");
        PhotoPost ph = new PhotoPost(alice, "Hello world", "hello.jpg", "None");
        System.out.println("Two text posts with same author and content equal? " + t1.equals(t2));
        System.out.println("Same hashCode? " + (t1.hashCode() == t2.hashCode()));
        System.out.println("Text post equals photo post with same text? " + t1.equals(ph));

        Set<Post> uniquePosts = new HashSet<>();
        uniquePosts.add(t1);
        uniquePosts.add(t2);
        uniquePosts.add(ph);
        System.out.println("Posts added to a HashSet: 3, stored: " + uniquePosts.size());

        Profile plain = new Profile("star_singer", "Fake Singer");
        Profile verified = network.findProfile("star_singer");
        System.out.println("Plain profile equals verified profile (same username)? "
                + plain.equals(verified));

        // 5. Filtering
        printHeader("5. FILTERING");
        System.out.println("Posts with at least 50 likes:");
        printPosts(network.filterPostsByMinLikes(50), 100);
        System.out.println("\nVideo posts:");
        printPosts(network.filterPostsByType("video"), 100);
        System.out.println("\nPosts of carol_dev:");
        printPosts(network.filterPostsByAuthor("carol_dev"), 100);
        System.out.println("\nProfiles aged 19-22:");
        printProfiles(network.filterProfilesByAge(19, 22));
        System.out.println("\nBusiness profiles:");
        printProfiles(network.filterProfilesByType("business"));

        // 6. Searching
        printHeader("6. SEARCHING");
        System.out.println("Posts containing 'java':");
        printPosts(network.searchPostsByKeyword("java"), 100);
        System.out.println("\nProfiles matching 'news':");
        printProfiles(network.searchProfilesByName("news"));
        System.out.println("\nProfiles matching 'DEV':");
        printProfiles(network.searchProfilesByName("DEV"));
        System.out.println("\nProfiles matching 'zzz': " + network.searchProfilesByName("zzz").size()
                + " found");

        // 7. Sorting
        printHeader("7. SORTING");
        System.out.println("Top 5 posts by likes:");
        printPosts(network.sortPostsByLikes(), 5);
        System.out.println("\nTop 5 posts by engagement score:");
        printPosts(network.sortPostsByEngagement(), 5);
        System.out.println("\n5 newest posts:");
        printPosts(network.sortPostsByDate(true), 5);
        System.out.println("\nProfiles by followers:");
        printProfiles(network.sortProfilesByFollowers());
        System.out.println("\nProfiles by influence:");
        printProfiles(network.sortProfilesByInfluence());
        System.out.println("\nProfiles by username (A-Z):");
        printProfiles(network.sortProfilesByUsername());
    }

    private static void printHeader(String title) {
        System.out.println("\n==================== " + title + " ====================");
    }

    private static void printPosts(List<Post> posts, int max) {
        int count = 0;
        for (Post post : posts) {
            if (count == max) {
                break;
            }
            System.out.println(post);
            count++;
        }
        if (posts.isEmpty()) {
            System.out.println("(nothing found)");
        }
    }

    private static void printProfiles(List<Profile> profiles) {
        for (Profile p : profiles) {
            System.out.println(p);
        }
        if (profiles.isEmpty()) {
            System.out.println("(nothing found)");
        }
    }
}
