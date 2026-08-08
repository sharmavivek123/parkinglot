package src2025.src_2026_parkingalot.spotTypeHandler.impl;

import src2025.src_2026_parkingalot.spot.ParkingSpot;
import src2025.src_2026_parkingalot.spotTypeHandler.SpotTypeHandler;
import src2025.src_2026_parkingalot.spottype.ParkingType;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SpotTypeHandlerImpl implements SpotTypeHandler {

    private static final SpotTypeHandlerImpl INSTANCE = new SpotTypeHandlerImpl();

    private final Map<String, BuildingParkingState> buildings = new ConcurrentHashMap<>();

    private SpotTypeHandlerImpl() {
    }

    public static SpotTypeHandlerImpl getInstance() {
        return INSTANCE;
    }

    @Override
    public void registerBuilding(String buildingName, List<String> floors) {
        buildings.put(buildingName, new BuildingParkingState(floors));
    }

    @Override
    public void initialiseFloorInventoryDetails(String buildingName, String floor, int totalSmallSpotInventory,
                                                 int totalMediumSpotInventory, int totalLargeSpotInventory) {
        BuildingParkingState state = getState(buildingName);
        state.addSpots(floor, ParkingType.SMALL, totalSmallSpotInventory);
        state.addSpots(floor, ParkingType.MEDIUM, totalMediumSpotInventory);
        state.addSpots(floor, ParkingType.LARGE, totalLargeSpotInventory);
    }

    @Override
    public ParkingSpot allocateSpot(String buildingName, String floor, ParkingType parkingType,
                                     String vehicleNumber) {
        return getState(buildingName).claimSpot(floor, parkingType, vehicleNumber);
    }

    @Override
    public void releaseSpot(String buildingName, String spotId) {
        getState(buildingName).releaseSpot(spotId);
    }

    @Override
    public Map<ParkingType, Integer> getAvailabilityForBuilding(String buildingName) {
        return getState(buildingName).totalAvailability();
    }

    @Override
    public Map<ParkingType, Integer> getAvailabilityForFloor(String buildingName, String floor) {
        return getState(buildingName).floorAvailability(floor);
    }

    private BuildingParkingState getState(String buildingName) {
        BuildingParkingState state = buildings.get(buildingName);

        if (state == null) {
            throw new IllegalArgumentException("Unknown building: " + buildingName);
        }

        return state;
    }
}
