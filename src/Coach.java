import java.util.Objects;

public class Coach extends Person {
    private int experienceYears;

    public Coach() {
        super();
        this.experienceYears = 0;
    }

    public Coach(String fullName, int age, Sport primarySport, int experienceYears) {
        super(fullName, age, primarySport);
        setExperienceYears(experienceYears);
    }

    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) {
        if (experienceYears >= 0) this.experienceYears = experienceYears;
    }

    @Override
    public String getRole() {
        return "Coach";
    }

    @Override
    public String getSummary() {
        return super.getSummary() + ", exp=" + experienceYears + "y";
    }

    @Override
    public String toString() {
        return "Coach{" + getSummary() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Coach coach)) return false;
        return super.equals(o) && experienceYears == coach.experienceYears;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), experienceYears);
    }
}
