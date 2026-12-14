public class Main {
    public static void main(String[] args) {
        // 1. Create the social network
        SocialNetwork network = new SocialNetwork("Connectly", "www.connectly.com");

        // 2. Create profiles (instances of Profile)
        Profile alice = new Profile("alice_k", "Alice Karim", "Photographer and traveler", 22);
        Profile bob = new Profile("bob99", "Bob Smith", "Gamer. Coffee lover.", 25);
        Profile carol = new Profile("carol_dev", "Carol Nur", "Java developer", 21);
        Profile duplicate = new Profile("alice_k", "Alice Clone"); // same username as alice

        // 3. Register profiles in the network
        network.registerProfile(alice);
        network.registerProfile(bob);
        network.registerProfile(carol);
        System.out.println("Registering duplicate username 'alice_k': "
                + network.registerProfile(duplicate));

        // 4. Create posts
        Post p1 = alice.createPost("Sunset in Astana today!");
        Post p2 = bob.createPost("New game just dropped, who's playing?");
        Post p3 = carol.createPost("Finished my first Java project!");
        Post p4 = carol.createPost("OOP is fun: classes, objects, inheritance.");

        // 5. Likes and follows
        for (int i = 0; i < 5; i++) p1.like();
        for (int i = 0; i < 2; i++) p2.like();
        for (int i = 0; i < 9; i++) p3.like();
        p4.like();
        p4.unlike();

        bob.follow(alice);
        carol.follow(alice);
        alice.follow(carol);
        alice.follow(alice); // ignored: can't follow yourself

        // 6. Output objects to console
        System.out.println("\n=== Network ===");
        System.out.println(network);

        System.out.println("\n=== Profiles ===");
        for (Profile p : network.getProfiles()) {
            System.out.println(p);
        }

        System.out.println("\n=== Posts ===");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);

        // 7. Compare objects
        System.out.println("\n=== Comparisons ===");
        System.out.println("p3 more popular than p1? " + p3.isMorePopularThan(p1));
        System.out.println("p2 more popular than p1? " + p2.isMorePopularThan(p1));
        System.out.println("alice equals duplicate (same username)? " + alice.equals(duplicate));
        System.out.println("alice equals bob? " + alice.equals(bob));
        System.out.println("Total likes: alice=" + alice.getTotalLikes()
                + ", bob=" + bob.getTotalLikes()
                + ", carol=" + carol.getTotalLikes());

        Profile moreLiked = carol.getTotalLikes() > alice.getTotalLikes() ? carol : alice;
        System.out.println("Profile with more total likes: @" + moreLiked.getUsername());

        System.out.println("Most liked post in network: " + network.getMostLikedPost());
        System.out.println("Most followed profile: @" + network.getMostFollowedProfile().getUsername());

        // 8. Setters in action
        System.out.println("\n=== Using setters ===");
        bob.setBio("Gamer. Streamer. Coffee lover.");
        bob.setAge(26);
        p2.setContent("New game just dropped, who's playing tonight?");
        network.setName("Connectly 2.0");
        System.out.println(bob);
        System.out.println(p2);
        System.out.println(network);

        // 9. Search
        System.out.println("\n=== Search ===");
        Profile found = network.findProfile("CAROL_DEV");
        System.out.println("Found: " + (found != null ? found.getDisplayName() : "nobody"));
    }
}