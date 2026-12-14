import java.util.Objects;

public class VerifiedProfile extends Profile {
    private final int verifiedSince;

    public VerifiedProfile(String username, String displayName, String bio, int age,
                           int verifiedSince) {
        super(username, displayName, bio, age);
        if (verifiedSince < 2000) {
            throw new IllegalArgumentException("Verification year is not valid");
        }
        this.verifiedSince = verifiedSince;
    }

    public int getVerifiedSince() { return verifiedSince; }

    @Override
    public String getProfileType() {
        return "VERIFIED";
    }

    // Verified accounts have double influence
    @Override
    public double getInfluenceScore() {
        return super.getInfluenceScore() * 2.0;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        VerifiedProfile other = (VerifiedProfile) o;
        return verifiedSince == other.verifiedSince;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), verifiedSince);
    }

    @Override
    public String toString() {
        return super.toString() + ", verified since " + verifiedSince;
    }
}
