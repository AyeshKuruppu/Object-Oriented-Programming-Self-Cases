public class HeratRateTracker extends FitnessTracker{

    int bpm;

    HeratRateTracker(String deviceID,String brandName,int stepCount,int bpm){
       super(deviceID,brandName,stepCount);
       this.bpm = bpm;
    }

    void showStatistics(){
        System.out.println("HeartRateTracker : " + deviceID + "| " + brandName + "| " + stepCount + "| " + bpm);

    }
}
