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