package src2025.src_2026_parkingalot.spotTypeHandler;

import src2025.src_2026_parkingalot.spot.ParkingSpot;
import src2025.src_2026_parkingalot.spottype.ParkingType;

import java.util.List;
import java.util.Map;

public interface SpotTypeHandler {

    void registerBuilding(String buildingName, List<String> floors);

    void initialiseFloorInventoryDetails(String buildingName, String floor, int totalSmallSpotInventory,
                                          int totalMediumSpotInventory, int totalLargeSpotInventory);

    Map<ParkingType, Integer> getAvailabilityForBuilding(String buildingName);

    Map<ParkingType, Integer> getAvailabilityForFloor(String buildingName, String floor);

    ParkingSpot allocateSpot(String buildingName, String floor, ParkingType parkingType, String vehicleNumber);

    void releaseSpot(String buildingName, String spotId);
}
