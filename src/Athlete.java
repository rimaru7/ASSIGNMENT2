import java.util.Objects;

public class Athlete extends Person {
    private double rating;

    public Athlete() {
        super();
        this.rating = 0.0;
    }

    public Athlete(String fullName, int age, Sport primarySport, double rating) {
        super(fullName, age, primarySport);
        setRating(rating);
    }

    public double getRating() { return rating; }
    public void setRating(double rating) {
        if (rating >= 0) this.rating = rating;
    }

    public void train(double ratingGain) {
        if (ratingGain > 0) this.rating += ratingGain;
    }

    @Override
    public String getRole() {
        return "Athlete";
    }

    @Override
    public String getSummary() {
        return super.getSummary() + ", rating=" + rating;
    }

    @Override
    public String toString() {
        return "Athlete{" + getSummary() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Athlete athlete)) return false;
        return super.equals(o) && Double.compare(athlete.rating, rating) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), rating);
    }
}