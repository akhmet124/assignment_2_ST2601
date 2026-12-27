import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Portal {
    private String portalName;
    private List<JobListing> jobs;
    private List<Freelancer> freelancers;

    public Portal(String portalName) {
        this.portalName = portalName;
        this.jobs = new ArrayList<>();
        this.freelancers = new ArrayList<>();
    }

    public void addJob(JobListing job) {
        jobs.add(job);
    }

    public void addFreelancer(Freelancer freelancer) {
        freelancers.add(freelancer);
    }

    public List<JobListing> getJobs() {
        return jobs;
    }

    public List<Freelancer> getFreelancers() {
        return freelancers;
    }

    public JobListing findJobByTitle(String title) {
        for (JobListing job : jobs) {
            if (job.getTitle().equalsIgnoreCase(title)) {
                return job;
            }
        }
        return null;
    }

    public List<JobListing> filterOpenJobs() {
        List<JobListing> result = new ArrayList<>();
        for (JobListing job : jobs) {
            if (job.isOpen()) {
                result.add(job);
            }
        }
        return result;
    }

    public List<JobListing> filterJobsByMaxBudget(double maxBudget) {
        List<JobListing> result = new ArrayList<>();
        for (JobListing job : jobs) {
            if (job.getBudget() <= maxBudget) {
                result.add(job);
            }
        }
        return result;
    }

    public void sortJobsByBudgetAsc() {
        jobs.sort(Comparator.comparingDouble(JobListing::getBudget));
    }

    public void assignJob(JobListing job, Freelancer freelancer) {
        if (job.isOpen()) {
            job.setOpen(false);
            System.out.println("Заказ \"" + job.getTitle() + "\" назначен исполнителю " + freelancer.getName());
        } else {
            System.out.println("Заказ \"" + job.getTitle() + "\" уже закрыт.");
        }
    }

    public void printAllJobs() {
        System.out.println("=== Заказы на бирже " + portalName + " ===");
        for (JobListing job : jobs) {
            System.out.println(job);
        }
    }
}
