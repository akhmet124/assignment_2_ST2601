public class HourlyJob extends JobListing {
    private int estimatedHours;

    public HourlyJob(String title, double hourlyRate, int estimatedHours) {
        super(title, hourlyRate * estimatedHours);
        this.estimatedHours = estimatedHours;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public void setEstimatedHours(int estimatedHours) {
        this.estimatedHours = estimatedHours;
    }

    @Override
    public String getJobType() {
        return "Почасовая оплата (" + estimatedHours + " ч.)";
    }
}