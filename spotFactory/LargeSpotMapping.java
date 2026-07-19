package src2025.src_2026_parkingalot.spotFactory;

public class LargeSpotMapping {


    int defaultPrice=50;



    public LargeSpotMapping() {
    }

    public double computeFare(int hours , int minutes){

        if(minutes>=10){
            hours+=1;
        }

        return hours*defaultPrice;

    }

}
