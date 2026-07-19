package src2025.src_2026_parkingalot.spotFactory;

public class SmallSpotMapping {

    int defaultPrice=20;


    public SmallSpotMapping() {
    }

    public double computeFare(int hours , int minutes){

        if(minutes>=10){
            hours+=1;
        }

        return hours*defaultPrice;

    }


}
