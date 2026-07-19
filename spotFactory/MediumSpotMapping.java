package src2025.src_2026_parkingalot.spotFactory;

public class MediumSpotMapping {


    int defaultPrice=30;



    public MediumSpotMapping() {
    }

    public double computeFare(int hours , int minutes){

        if(minutes>=10){
            hours+=1;
        }

        return hours*defaultPrice;

    }

}
