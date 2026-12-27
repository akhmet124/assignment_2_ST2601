public class Main {
    public static void main(String[] args) {
        Portal portal = new Portal("KworkKZ");

        JobListing job1 = new FixedPriceJob("Сделать сайт-визитку", 150.0);
        JobListing job2 = new FixedPriceJob("Написать Telegram-бота", 300.0);
        JobListing job3 = new HourlyJob("Поддержка сервера", 20.0, 10);
        JobListing job4 = new FixedPriceJob("Сделать сайт-визитку", 150.0);

        Freelancer f1 = new Freelancer("Алихан", "Web-разработка", 15.0);
        Freelancer f2 = new Freelancer("Максим", "Python / Боты", 25.0);

        portal.addJob(job1);
        portal.addJob(job2);
        portal.addJob(job3);
        portal.addFreelancer(f1);
        portal.addFreelancer(f2);

        portal.printAllJobs();
        System.out.println("---");

        System.out.println(f1);
        System.out.println(f2);
        System.out.println("---");

        System.out.println("job1.equals(job4): " + job1.equals(job4));
        System.out.println("job1.equals(job2): " + job1.equals(job2));
        System.out.println("hashCode job1: " + job1.hashCode() + ", job4: " + job4.hashCode());
        System.out.println("---");

        portal.assignJob(job1, f1);
        portal.assignJob(job1, f2);
        System.out.println("---");

        System.out.println("Поиск заказа 'Написать Telegram-бота':");
        System.out.println(portal.findJobByTitle("Написать Telegram-бота"));
        System.out.println("---");

        System.out.println("Фильтр: только открытые заказы:");
        for (JobListing job : portal.filterOpenJobs()) {
            System.out.println(job);
        }
        System.out.println("---");

        System.out.println("Фильтр: бюджет до $200:");
        for (JobListing job : portal.filterJobsByMaxBudget(200.0)) {
            System.out.println(job);
        }
        System.out.println("---");

        portal.sortJobsByBudgetAsc();
        System.out.println("После сортировки по бюджету:");
        portal.printAllJobs();
    }
}