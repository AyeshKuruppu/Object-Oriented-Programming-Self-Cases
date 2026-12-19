
public class Main {
    public static void main(String[] args) {

        FitnessTracker tracker1 = new FitnessTracker("FT101","Fitbit",2000);
        tracker1.showStatistics();

        FitnessTracker tracker2 = new HeratRateTracker("HT202","Garmin",3000,75);
        tracker2.showStatistics();

        tracker1.recordActivity();
        tracker1.recordActivity(800);

        tracker2.recordActivity();
        tracker2.recordActivity(1800);
    }
}