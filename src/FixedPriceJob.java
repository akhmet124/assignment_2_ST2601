public class FixedPriceJob extends JobListing {
    public FixedPriceJob(String title, double budget) {
        super(title, budget);
    }

    @Override
    public String getJobType() {
        return "Фиксированная оплата";
    }
}