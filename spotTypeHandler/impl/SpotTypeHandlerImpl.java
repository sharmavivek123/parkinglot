package src2025.src_2026_parkingalot.spotTypeHandler.impl;

import src2025.src_2026_parkingalot.dto.BuildingFloors;
import src2025.src_2026_parkingalot.dto.BuildingInfo;
import src2025.src_2026_parkingalot.dto.Vehicle;
import src2025.src_2026_parkingalot.spotTypeHandler.SpotTypeHandler;
import src2025.src_2026_parkingalot.spottype.ParkingType;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

// cntrl + alt + back

public class SpotTypeHandlerImpl implements SpotTypeHandler {


    BuildingInfo buildingInfo = new BuildingInfo();

    public static Map<ParkingType, Integer> totalAvailability;
    public static Map<String, Map<ParkingType, Integer>> totalAvailabilityAsPerFloor;

    public static   Map<String, Vehicle> vehicleMap;
    public static   Map<String, Vehicle> vehicleMapAudit;




    public BuildingInfo getBuildingInfo() {
        return buildingInfo;
    }

    public void setBuildingInfo(BuildingInfo buildingInfo) {
        this.buildingInfo = buildingInfo;
    }

    public Map<ParkingType, Integer> getTotalAvailability() {
        return totalAvailability;
    }

    public void setTotalAvailability(Map<ParkingType, Integer> totalAvailability) {
        this.totalAvailability = totalAvailability;
    }

    public Map<String, Map<ParkingType, Integer>> getTotalAvailabilityAsPerFloor() {
        return totalAvailabilityAsPerFloor;
    }

    public void setTotalAvailabilityAsPerFloor(Map<String, Map<ParkingType, Integer>> totalAvailabilityAsPerFloor) {
        this.totalAvailabilityAsPerFloor = totalAvailabilityAsPerFloor;
    }

    public Map<String, Vehicle> getVehicleMap() {
        return vehicleMap;
    }

    public void setVehicleMap(Map<String, Vehicle> vehicleMap) {
        this.vehicleMap = vehicleMap;
    }

    public Map<String, Vehicle> getVehicleMapAudit() {
        return vehicleMapAudit;
    }

    public void setVehicleMapAudit(Map<String, Vehicle> vehicleMapAudit) {
        this.vehicleMapAudit = vehicleMapAudit;
    }

    @Override
    public void setBuildingName(String name,List<String> floors) {
        totalAvailability = new ConcurrentHashMap<>();
        totalAvailabilityAsPerFloor = new HashMap<>();


        for (String f1: floors){

            Map<ParkingType, Integer> map1=new HashMap<>();

            map1.put(ParkingType.SMALL, 0);
            map1.put(ParkingType.MEDIUM, 0);
            map1.put(ParkingType.LARGE, 0);
            totalAvailabilityAsPerFloor.put(f1,map1);
        }



        vehicleMap = new HashMap<>();
        vehicleMapAudit = new HashMap<>();


        totalAvailability.put(ParkingType.SMALL, 0);
        totalAvailability.put(ParkingType.MEDIUM, 0);
        totalAvailability.put(ParkingType.LARGE, 0);

        buildingInfo.setName(name);
        List<BuildingFloors> buildingFloorsList = new ArrayList<>();
        buildingInfo.setBuildingFloorsList(buildingFloorsList);
    }

    @Override
    public void initialiseFloorInventoryDetails(String floorNumber, int totalSmallSpotInventory,
                                                int totalMediumSpotInventory, int totalLargeSpotInventory) {

        totalAvailability.put(ParkingType.SMALL, totalAvailability.get(ParkingType.SMALL) + totalSmallSpotInventory);
        totalAvailability.put(ParkingType.MEDIUM, totalAvailability.get(ParkingType.MEDIUM) + totalMediumSpotInventory);
        totalAvailability.put(ParkingType.LARGE, totalAvailability.get(ParkingType.LARGE) + totalLargeSpotInventory);

        Map<ParkingType, Integer> parkingTypeIntegerMap = totalAvailabilityAsPerFloor.get(floorNumber);


        parkingTypeIntegerMap.put(ParkingType.SMALL,parkingTypeIntegerMap.getOrDefault(ParkingType.SMALL,0)+totalSmallSpotInventory);
        parkingTypeIntegerMap.put(ParkingType.MEDIUM,parkingTypeIntegerMap.getOrDefault(ParkingType.MEDIUM,0)+totalMediumSpotInventory);
        parkingTypeIntegerMap.put(ParkingType.LARGE,parkingTypeIntegerMap.getOrDefault(ParkingType.LARGE,0)+totalLargeSpotInventory);


        totalAvailabilityAsPerFloor.put(floorNumber, parkingTypeIntegerMap);

    }

    public static void updateSpot(String buildingName, String floor, ParkingType parkingType, String type,
                                  Vehicle vehicle) {
        Integer currentTotal = totalAvailability.get(parkingType);

        Integer currentAsPerFloor = totalAvailabilityAsPerFloor.get(floor).get(parkingType);


        synchronized (SpotTypeHandlerImpl.class){

            if (type.equalsIgnoreCase("entry")) {

                Integer totalAsPerSpot = totalAvailability.get(parkingType);
                Integer totalAsPerSpotAndFloor = totalAvailabilityAsPerFloor.get(floor).get(parkingType);

                if(totalAsPerSpot>0 && totalAsPerSpotAndFloor>0){

                    totalAvailability.put(parkingType, currentTotal - 1);
                    totalAvailabilityAsPerFloor.get(floor).put(parkingType, currentAsPerFloor - 1);

                    vehicle.setStartTime(Date.from(Instant.now()));
                    vehicle.setFloor(floor);

                    vehicleMap.put(vehicle.getVehicleNumber(),vehicle);

                }


            } else {
                totalAvailability.put(parkingType, currentTotal + 1);
                totalAvailabilityAsPerFloor.get(floor).put(parkingType, currentAsPerFloor + 1);

                if(vehicleMap.containsKey(vehicle.getVehicleNumber())){

                    vehicle.setEndDate(Date.from(Instant.now()));

                }

            }

        }



    }

    @Override
    public Map<ParkingType, Integer> getDetailsAsPerBuilding(String buildingName) {
        return totalAvailability;
    }

    @Override
    public Map<ParkingType, Integer> getDetailsAsPerBuildingAndFloor(String floor) {

        return totalAvailabilityAsPerFloor.get(floor);

    }
}
