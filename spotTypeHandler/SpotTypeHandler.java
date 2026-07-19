package src2025.src_2026_parkingalot.spotTypeHandler;

import src2025.src_2026_parkingalot.spottype.ParkingType;

import java.util.*;

public interface SpotTypeHandler {

    void setBuildingName(String name,List<String> floors);

    void initialiseFloorInventoryDetails(String floorNumber, int totalSmallSpotInventory,
                                         int totalMediumSpotInventory, int totalLargeSpotInventory);


   // void updateSpot(String buildingName, String floor, ParkingType parkingType, String type);


    Map<ParkingType, Integer> getDetailsAsPerBuilding(String buildingName);

    Map<ParkingType, Integer> getDetailsAsPerBuildingAndFloor(String floor);

}
