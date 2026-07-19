package src2025.src_2026_parkingalot.pricespothandler.impl;

import src2025.src_2026_parkingalot.dto.Vehicle;
import src2025.src_2026_parkingalot.pricespothandler.SpotMapping;
import src2025.src_2026_parkingalot.spotFactory.LargeSpotMapping;
import src2025.src_2026_parkingalot.spotFactory.MediumSpotMapping;
import src2025.src_2026_parkingalot.spotFactory.SmallSpotMapping;
import src2025.src_2026_parkingalot.spotTypeHandler.SpotTypeHandler;
import src2025.src_2026_parkingalot.spotTypeHandler.impl.SpotTypeHandlerImpl;
import src2025.src_2026_parkingalot.spottype.ParkingType;
import src2025.src_2026_parkingalot.vehicleType.VehicleType;

import java.sql.SQLOutput;
import java.time.Instant;
import java.util.Date;
import java.util.Map;

public class SpotMappingFactory implements SpotMapping {


    public ParkingType getParkingTypeAsPerVehicle(Vehicle vehicle) {

        VehicleType vehicleType = vehicle.getVehicleType();

        switch (vehicleType) {

            case BUS, TRUCK -> {
                return ParkingType.LARGE;
            }

            case BIKE, AUTO -> {
                return ParkingType.SMALL;
            }

            case MINI_CAR, COMPACT_CAR, SUV_CAR -> {
                return ParkingType.MEDIUM;

            }

        }

        return null;

    }

    @Override
    public String blockUnblockSpotAsPerVehicle(String buildingName, Vehicle vehicle, String action, String floor) {

        SpotTypeHandler spotTypeHandler = new SpotTypeHandlerImpl();
        ParkingType parkingTypeAsPerVehicle = getParkingTypeAsPerVehicle(vehicle);


        if (action.equalsIgnoreCase("entry")) {

            Map<ParkingType, Integer> detailsAsPerBuilding = spotTypeHandler.getDetailsAsPerBuilding(buildingName);
            Map<ParkingType, Integer> detailsAsPerBuildingAndFloor = spotTypeHandler.getDetailsAsPerBuildingAndFloor(floor);

            if (detailsAsPerBuilding.get(parkingTypeAsPerVehicle) > 0 &&
                    detailsAsPerBuildingAndFloor.get(parkingTypeAsPerVehicle) > 0) {

                SpotTypeHandlerImpl.updateSpot(buildingName, floor, parkingTypeAsPerVehicle, action, vehicle);

                System.out.println("Block a spot with floor " + floor +
                        " ParkingType " +parkingTypeAsPerVehicle +
                        " vehicle number "+ vehicle.getVehicleNumber());

                return "Success";


            } else {

                return "Not Spot Available";
            }

        } else {

            SpotTypeHandlerImpl.updateSpot(buildingName, floor, parkingTypeAsPerVehicle, action, vehicle);

            System.out.println("Un-Block a spot with floor " + floor +
                    " ParkingType " +parkingTypeAsPerVehicle +
                    " vehicle number "+ vehicle.getVehicleNumber());

            return "Success";


        }

    }


    public double computeFareAndVehicleDetails(Vehicle vehicle) {

        Vehicle removeVehicle = SpotTypeHandlerImpl.vehicleMap.remove(vehicle.getVehicleNumber());

        double computeFare = computeFareHelper(removeVehicle);

        removeVehicle.setPrice((int) computeFare);

        SpotTypeHandlerImpl.vehicleMapAudit.put(removeVehicle.getVehicleNumber(), removeVehicle);

        System.out.println(" Vehicle " +  vehicle.getVehicleNumber() +
                " exit with fare " + computeFare);

        return (int) computeFare;


    }

    private double computeFareHelper(Vehicle vehicle) {


        ParkingType parkingTypeAsPerVehicle = getParkingTypeAsPerVehicle(vehicle);


        Date startTime = vehicle.getStartTime();
        Date endTime = Date.from(Instant.now());

        System.out.println("startTime "+ startTime + " end time " + endTime );


        int totalMinutes = startTime.getMinutes() - endTime.getMinutes();

        totalMinutes=80;

        System.out.println("totalMinutes "+ totalMinutes);

        int hours = totalMinutes / 60;
        int minutes = totalMinutes % 60;


        switch (parkingTypeAsPerVehicle) {

            case LARGE -> {
                return new LargeSpotMapping().computeFare(hours, minutes);
            }

            case SMALL -> {
                return new SmallSpotMapping().computeFare(hours, minutes);
            }

            case MEDIUM -> {
                return new MediumSpotMapping().computeFare(hours, minutes);
            }

        }

        return 0;
    }
}
