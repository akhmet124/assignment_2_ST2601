import java.util.Objects;

public abstract class JobListing {
    // Инкапсуляция: закрытые поля
    private String title;
    private double budget;
    private boolean isOpen;

    public JobListing(String title, double budget) {
        this.title = title;
        this.budget = budget;
        this.isOpen = true;
    }

    // Абстрактный метод (без тела — его обязаны реализовать классы-наследники)
    public abstract String getJobType();

    // Геттеры и сеттеры
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    // Переопределение toString()
    @Override
    public String toString() {
        return "[" + getJobType() + "] " + title + " | Бюджет: $" + budget + " | Открыт: " + isOpen;
    }

    // Переопределение equals() и hashCode()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        JobListing that = (JobListing) o;
        return Double.compare(budget, that.budget) == 0 &&
                Objects.equals(title, that.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, budget);
    }
}