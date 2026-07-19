package src2025.src_2026_parkingalot.pricespothandler;

import src2025.src_2026_parkingalot.dto.Vehicle;
import src2025.src_2026_parkingalot.spottype.ParkingType;

public interface SpotMapping {

    ParkingType getParkingTypeAsPerVehicle(Vehicle vehicle);


    String blockUnblockSpotAsPerVehicle(String buildingName, Vehicle vehicle, String action, String floor);



    double computeFareAndVehicleDetails(Vehicle vehicle);
}
