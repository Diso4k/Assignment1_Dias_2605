import java.util.Objects;

public class BusinessProfile extends Profile {
    private String companyName;
    private String industry;

    public BusinessProfile(String username, String displayName, String bio, int age,
                           String companyName, String industry) {
        super(username, displayName, bio, age);
        if (companyName == null || companyName.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name cannot be empty");
        }
        this.companyName = companyName.trim();
        this.industry = industry == null ? "Other" : industry;
    }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) {
        if (companyName == null || companyName.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name cannot be empty");
        }
        this.companyName = companyName.trim();
    }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry == null ? "Other" : industry; }

    @Override
    public String getProfileType() {
        return "BUSINESS";
    }

    // Business accounts reach 50% more people
    @Override
    public double getInfluenceScore() {
        return super.getInfluenceScore() * 1.5;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        BusinessProfile other = (BusinessProfile) o;
        return companyName.equals(other.companyName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), companyName);
    }

    @Override
    public String toString() {
        return super.toString() + ", company: " + companyName + " (" + industry + ")";
    }
}
