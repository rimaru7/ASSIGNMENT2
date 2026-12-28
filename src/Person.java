import java.util.Objects;

public abstract class Person {
    private String fullName;
    private int age;
    private Sport primarySport;

    protected Person() {
        this("Unnamed", 18, new Sport());
    }

    protected Person(String fullName, int age, Sport primarySport) {
        setFullName(fullName);
        setAge(age);
        setPrimarySport(primarySport);
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) {
        if (fullName != null && !fullName.isBlank()) this.fullName = fullName;
        else if (this.fullName == null) this.fullName = "Unnamed";
    }

    public int getAge() { return age; }
    public void setAge(int age) {
        if (age > 0) this.age = age;
        else if (this.age == 0) this.age = 18;
    }

    public Sport getPrimarySport() { return primarySport; }
    public void setPrimarySport(Sport primarySport) {
        this.primarySport = (primarySport != null) ? primarySport : new Sport();
    }

    public boolean isAdult() {
        return age >= 18;
    }

    // Абстрактный метод: каждый наследник обязан описать свою роль
    public abstract String getRole();

    // Полиморфный метод с реализацией по умолчанию
    public String getSummary() {
        return "[" + getRole() + "] " + fullName + ", age=" + age + ", sport=" + primarySport.getName();
    }

    @Override
    public String toString() {
        return getSummary();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person person)) return false;
        return age == person.age &&
                Objects.equals(getRole(), person.getRole()) &&
                Objects.equals(fullName, person.fullName) &&
                Objects.equals(primarySport, person.primarySport);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getRole(), fullName, age, primarySport);
    }
}
