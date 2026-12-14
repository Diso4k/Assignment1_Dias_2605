import java.time.LocalDateTime;

/**
 * The data pool: builds a ready-to-use social network with
 * profiles of different types and posts of different types.
 */
public class DataPool {

    private DataPool() {
        // utility class, no objects needed
    }

    public static SocialNetwork createSampleNetwork() {
        SocialNetwork network = new SocialNetwork("Connectly", "www.connectly.com");

        // ----- Profiles (3 different classes) -----
        Profile alice = new Profile("alice_k", "Alice Karim", "Photographer and traveler", 22);
        Profile bob = new Profile("bob99", "Bob Smith", "Gamer. Coffee lover.", 25);
        Profile carol = new Profile("carol_dev", "Carol Nur", "Java developer", 21);
        Profile erlan = new Profile("erlan_t", "Erlan Tokaev", "Football and music", 19);
        Profile dana = new Profile("dana_m", "Dana Mir", "Student and book lover", 20);
        BusinessProfile cafe = new BusinessProfile("bean_there", "Bean There Cafe",
                "Best coffee in town", 30, "Bean There LLC", "Food & Drink");
        BusinessProfile shop = new BusinessProfile("techshop_kz", "TechShop KZ",
                "Gadgets for everyone", 28, "TechShop Ltd", "Electronics");
        VerifiedProfile star = new VerifiedProfile("star_singer", "Aigerim Star",
                "Singer. Tour 2027!", 27, 2023);
        VerifiedProfile news = new VerifiedProfile("daily_news", "Daily News",
                "Breaking news 24/7", 35, 2021);

        Profile[] all = {alice, bob, carol, erlan, dana, cafe, shop, star, news};
        for (Profile p : all) {
            network.registerProfile(p);
        }

        // ----- Posts (3 different classes) -----
        add(alice, new PhotoPost(alice, "Sunset in Astana today!", "sunset.jpg", "Warm", time(20, 10)), 45);
        add(alice, new TextPost(alice, "Looking for tips on travel photography", time(22, 9)), 12);
        add(alice, new PhotoPost(alice, "Morning at the city center", "morning.jpg", "Clarendon", time(24, 8)), 30);

        add(bob, new TextPost(bob, "New game just dropped, who's playing?", time(21, 18)), 18);
        add(bob, new VideoPost(bob, "Speedrun of my favourite game", "speedrun.mp4", 600, time(25, 20)), 25);

        add(carol, new TextPost(carol, "Finished my first Java project!", time(19, 14)), 52);
        add(carol, new TextPost(carol, "OOP is fun: classes, objects, inheritance and polymorphism", time(23, 16)), 33);
        add(carol, new VideoPost(carol, "Java inheritance explained in 5 minutes", "inheritance.mp4", 300, time(26, 12)), 41);

        add(erlan, new TextPost(erlan, "Great football match tonight!", time(21, 22)), 9);
        add(erlan, new PhotoPost(erlan, "View from the stadium", "stadium.jpg", "None", time(21, 21)), 15);

        add(dana, new TextPost(dana, "Anyone up for a Java study group?", time(22, 11)), 14);
        add(dana, new VideoPost(dana, "Campus tour", "campus.mp4", 180, time(24, 15)), 22);

        add(cafe, new PhotoPost(cafe, "New latte art special", "latte.jpg", "Vintage", time(23, 7)), 60);
        add(cafe, new TextPost(cafe, "Free coffee for the first 50 visitors today!", time(26, 7)), 80);

        add(shop, new PhotoPost(shop, "New smartphones just arrived", "phones.jpg", "Cool", time(24, 10)), 35);
        add(shop, new TextPost(shop, "Weekend sale: 20% off all headphones", time(25, 9)), 48);

        add(star, new VideoPost(star, "Behind the scenes of my new music video", "bts.mp4", 420, time(25, 19)), 210);
        add(star, new TextPost(star, "Thank you for one million views!", time(26, 21)), 340);

        add(news, new TextPost(news, "Breaking: city marathon starts this Sunday", time(27, 6)), 120);
        add(news, new VideoPost(news, "Weekly news summary", "weekly.mp4", 900, time(27, 18)), 95);

        // ----- Follows -----
        for (Profile p : new Profile[]{alice, bob, carol, erlan, dana}) {
            p.follow(star);
        }
        for (Profile p : new Profile[]{alice, bob, carol, cafe}) {
            p.follow(news);
        }
        for (Profile p : new Profile[]{alice, bob, dana, erlan, carol}) {
            p.follow(cafe);
        }
        bob.follow(alice);
        carol.follow(alice);
        erlan.follow(alice);
        dana.follow(alice);
        alice.follow(carol);
        dana.follow(carol);
        bob.follow(shop);
        carol.follow(shop);

        return network;
    }

    private static LocalDateTime time(int day, int hour) {
        return LocalDateTime.of(2026, 12, day, hour, 0);
    }

    private static void add(Profile author, Post post, int likes) {
        author.publish(post);
        post.setLikes(likes);
    }
}
