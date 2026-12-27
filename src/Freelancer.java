import java.util.Objects;

public class Freelancer {
    private String name;
    private String skill;
    private double hourlyRate;

    public Freelancer(String name, String skill, double hourlyRate) {
        this.name = name;
        this.skill = skill;
        this.hourlyRate = hourlyRate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    @Override
    public String toString() {
        return "Фрилансер: " + name + " | Навык: " + skill + " | Ставка: $" + hourlyRate + "/час";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Freelancer that = (Freelancer) o;
        return Double.compare(hourlyRate, that.hourlyRate) == 0 &&
                Objects.equals(name, that.name) &&
                Objects.equals(skill, that.skill);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, skill, hourlyRate);
    }
}