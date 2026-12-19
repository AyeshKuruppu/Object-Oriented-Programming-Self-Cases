public class FitnessTracker {

    final String deviceID;
    final String brandName;
    int stepCount;

    FitnessTracker(String deviceID,String brandName,int stepCount){
        this.deviceID = deviceID;
        this.brandName = brandName;
        this.stepCount = stepCount;
    }

    void recordActivity(){
        stepCount = stepCount + 500;
        System.out.println(deviceID + " recorded default activity. Steps : " + stepCount);
    }

    void recordActivity(int steps){
        stepCount = stepCount + steps;
        System.out.println(deviceID + " recorded " + steps + " steps. Total Steps : " + stepCount);
    }

    void showStatistics(){
        System.out.println("FitnessTracker : " + deviceID + "| " + brandName + "| " + stepCount);
    }
}
