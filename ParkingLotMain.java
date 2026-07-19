package src2025.src_2026_parkingalot;

import src2025.src_2026_parkingalot.dto.User;
import src2025.src_2026_parkingalot.dto.Vehicle;
import src2025.src_2026_parkingalot.pricespothandler.SpotMapping;
import src2025.src_2026_parkingalot.pricespothandler.impl.SpotMappingFactory;
import src2025.src_2026_parkingalot.spotTypeHandler.SpotTypeHandler;
import src2025.src_2026_parkingalot.spotTypeHandler.impl.SpotTypeHandlerImpl;
import src2025.src_2026_parkingalot.vehicleType.VehicleType;

import java.time.Instant;
import java.util.*;

import static src2025.src_2026_parkingalot.vehicleType.VehicleType.*;

public class ParkingLotMain {
    public static void main(String[] args) {

        SpotTypeHandler spotTypeHandler=new SpotTypeHandlerImpl();
        List<String> floors=new ArrayList<>(Arrays.asList("1A","2A","3A"));
        spotTypeHandler.setBuildingName("ManiSqaure",floors);

        spotTypeHandler.initialiseFloorInventoryDetails("1A",10,25,54);
        spotTypeHandler.initialiseFloorInventoryDetails("2A",30,45,15);
        spotTypeHandler.initialiseFloorInventoryDetails("3A",50,25,5);


        System.out.println("ALL " + spotTypeHandler.getDetailsAsPerBuilding("ManiSqaure"));
        System.out.println( " 1A " + spotTypeHandler.getDetailsAsPerBuildingAndFloor("1A"));
        System.out.println(" 2A "+ spotTypeHandler.getDetailsAsPerBuildingAndFloor("2A"));
        System.out.println("3A " +spotTypeHandler.getDetailsAsPerBuildingAndFloor("3A"));
        System.out.println();

        User user=new User("9051");

        Vehicle vehicle=new Vehicle("WB080009", COMPACT_CAR,
                "RED",user, Date.from(Instant.now()),null,0);

        SpotMapping spotMapping=new SpotMappingFactory();

        spotMapping.blockUnblockSpotAsPerVehicle("ManiSqaure",vehicle,"entry","1A");


        System.out.println("ALL " + spotTypeHandler.getDetailsAsPerBuilding("ManiSqaure"));
        System.out.println( " 1A " + spotTypeHandler.getDetailsAsPerBuildingAndFloor("1A"));
        System.out.println(" 2A "+ spotTypeHandler.getDetailsAsPerBuildingAndFloor("2A"));
        System.out.println("3A " +spotTypeHandler.getDetailsAsPerBuildingAndFloor("3A"));
        System.out.println();


        Vehicle vehicle1=new Vehicle("WB080019", SUV_CAR,
                "RED",user, Date.from(Instant.now()),null,0);
        spotMapping.blockUnblockSpotAsPerVehicle("ManiSqaure",vehicle1,"entry","2A");


        Vehicle vehicle2=new Vehicle("WB080029", BUS,
                "BLUE",user, Date.from(Instant.now()),null,0);
        spotMapping.blockUnblockSpotAsPerVehicle("ManiSqaure",vehicle2,"entry","2A");


        System.out.println("ALL " + spotTypeHandler.getDetailsAsPerBuilding("ManiSqaure"));
        System.out.println( " 1A " + spotTypeHandler.getDetailsAsPerBuildingAndFloor("1A"));
        System.out.println(" 2A "+ spotTypeHandler.getDetailsAsPerBuildingAndFloor("2A"));
        System.out.println("3A " +spotTypeHandler.getDetailsAsPerBuildingAndFloor("3A"));
        System.out.println();

        Vehicle vehicle3=new Vehicle("WB080039", BUS,
                "BLUE",user, Date.from(Instant.now()),null,0);
        spotMapping.blockUnblockSpotAsPerVehicle("ManiSqaure",vehicle3,"entry","3A");

        Vehicle vehicle4=new Vehicle("WB080049", BIKE,
                "YELLOW",user, Date.from(Instant.now()),null,0);
        spotMapping.blockUnblockSpotAsPerVehicle("ManiSqaure",vehicle4,"entry","3A");



        System.out.println("ALL " + spotTypeHandler.getDetailsAsPerBuilding("ManiSqaure"));
        System.out.println( " 1A " + spotTypeHandler.getDetailsAsPerBuildingAndFloor("1A"));
        System.out.println(" 2A "+ spotTypeHandler.getDetailsAsPerBuildingAndFloor("2A"));
        System.out.println("3A " +spotTypeHandler.getDetailsAsPerBuildingAndFloor("3A"));
        System.out.println();


        System.out.println("Vehicle Map" + SpotTypeHandlerImpl.vehicleMap);
        System.out.println("Audit Vehicle Map" + SpotTypeHandlerImpl.vehicleMapAudit);

        Map<String, Vehicle> vehicleMap = SpotTypeHandlerImpl.vehicleMap;
        Vehicle vehicle5 = vehicleMap.get("WB080049");


        spotMapping.blockUnblockSpotAsPerVehicle("ManiSqaure",vehicle5,"exit",vehicle5.getFloor());
        double price = spotMapping.computeFareAndVehicleDetails(vehicle);

        System.out.println("Total Price is " + price);
        System.out.println("ALL " + spotTypeHandler.getDetailsAsPerBuilding("ManiSqaure"));
        System.out.println( " 1A " + spotTypeHandler.getDetailsAsPerBuildingAndFloor("1A"));
        System.out.println(" 2A "+ spotTypeHandler.getDetailsAsPerBuildingAndFloor("2A"));
        System.out.println("3A " +spotTypeHandler.getDetailsAsPerBuildingAndFloor("3A"));
        System.out.println();


        System.out.println("Vehicle Map" + SpotTypeHandlerImpl.vehicleMap);
        System.out.println("Audit Vehicle Map" + SpotTypeHandlerImpl.vehicleMapAudit);


    }
}
