/**
 * Data abstraction: describes WHAT a likeable thing can do,
 * without saying HOW it is stored or calculated.
 */
public interface Likeable {
    void like();

    void unlike();

    int getLikes();
}
