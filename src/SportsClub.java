import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class SportsClub {
    private String clubName;
    private String city;
    private int maxCapacity;
    private final List<Person> membersPool; // пул данных участников клуба

    public SportsClub() {
        this("Default Club", "Astana", 50);
    }

    public SportsClub(String clubName, String city, int maxCapacity) {
        this.clubName = clubName;
        this.city = city;
        this.maxCapacity = Math.max(1, maxCapacity);
        this.membersPool = new ArrayList<>();
    }

    public String getClubName() { return clubName; }
    public void setClubName(String clubName) {
        if (clubName != null && !clubName.isBlank()) this.clubName = clubName;
    }

    public String getCity() { return city; }
    public void setCity(String city) {
        if (city != null && !city.isBlank()) this.city = city;
    }

    public int getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(int maxCapacity) {
        if (maxCapacity >= membersPool.size()) this.maxCapacity = maxCapacity;
    }

    public List<Person> getMembersPool() {
        return new ArrayList<>(membersPool); // защитная копия (инкапсуляция)
    }

    public boolean addMember(Person person) {
        if (person == null || membersPool.size() >= maxCapacity) return false;
        return membersPool.add(person);
    }

    public int getMemberCount() {
        return membersPool.size();
    }

    // Фильтрация по роли ("Athlete" / "Coach")
    public List<Person> filterByRole(String role) {
        List<Person> result = new ArrayList<>();
        if (role == null) return result;
        for (Person p : membersPool) {
            if (p.getRole().equalsIgnoreCase(role)) {
                result.add(p);
            }
        }
        return result;
    }

    // Поиск по имени (частичное совпадение, без учёта регистра)
    public List<Person> searchByName(String query) {
        List<Person> result = new ArrayList<>();
        if (query == null || query.isBlank()) return result;
        String q = query.toLowerCase();
        for (Person p : membersPool) {
            if (p.getFullName().toLowerCase().contains(q)) {
                result.add(p);
            }
        }
        return result;
    }

    // Сортировка по возрасту (возрастание)
    public List<Person> sortByAge() {
        List<Person> sorted = new ArrayList<>(membersPool);
        sorted.sort(Comparator.comparingInt(Person::getAge));
        return sorted;
    }

    // Сортировка спортсменов по рейтингу (убывание)
    public List<Athlete> sortAthletesByRatingDesc() {
        List<Athlete> athletes = new ArrayList<>();
        for (Person p : membersPool) {
            if (p instanceof Athlete athlete) {
                athletes.add(athlete);
            }
        }
        athletes.sort(Comparator.comparingDouble(Athlete::getRating).reversed());
        return athletes;
    }

    @Override
    public String toString() {
        return "SportsClub{name='" + clubName + "', city='" + city + "', members=" + membersPool.size() + "/" + maxCapacity + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SportsClub that)) return false;
        return maxCapacity == that.maxCapacity &&
                Objects.equals(clubName, that.clubName) &&
                Objects.equals(city, that.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clubName, city, maxCapacity);
    }
}