package src2025.src_2026_parkingalot;

import src2025.src_2026_parkingalot.dto.Ticket;
import src2025.src_2026_parkingalot.dto.User;
import src2025.src_2026_parkingalot.dto.Vehicle;
import src2025.src_2026_parkingalot.exception.NoSpotAvailableException;
import src2025.src_2026_parkingalot.exception.VehicleNotParkedException;
import src2025.src_2026_parkingalot.pricing.PricingStrategyFactory;
import src2025.src_2026_parkingalot.spotTypeHandler.SpotTypeHandler;
import src2025.src_2026_parkingalot.spotTypeHandler.impl.SpotTypeHandlerImpl;
import src2025.src_2026_parkingalot.spotallocation.ParkingSpotAllocationService;
import src2025.src_2026_parkingalot.spotallocation.impl.ParkingSpotAllocationServiceImpl;
import src2025.src_2026_parkingalot.spottype.ParkingType;

import java.util.ArrayList;

import java.util.Arrays;
import java.util.List;

import static src2025.src_2026_parkingalot.vehicleType.VehicleType.*;

public class ParkingLotMain {

    private static final String BUILDING = "ManiSqaure";
    private static final List<String> FLOORS = List.of("1A", "2A", "3A");

    public static void main(String[] args) {

        SpotTypeHandler spotTypeHandler = SpotTypeHandlerImpl.getInstance();
        ParkingSpotAllocationService allocationService = new ParkingSpotAllocationServiceImpl(spotTypeHandler);

        spotTypeHandler.registerBuilding(BUILDING, new ArrayList<>(FLOORS));
        spotTypeHandler.initialiseFloorInventoryDetails(BUILDING, "1A", 10, 25, 54);
        spotTypeHandler.initialiseFloorInventoryDetails(BUILDING, "2A", 30, 45, 15);
        spotTypeHandler.initialiseFloorInventoryDetails(BUILDING, "3A", 50, 25, 5);

        printAvailability(spotTypeHandler);

        User user = new User("9051");

        // Two independent entry gates and one exit gate, all funneling into the same
        // allocation service - the gate ID is just carried along on the ticket for audit/display.
        Vehicle vehicle = new Vehicle("WB080009", COMPACT_CAR, "RED", user);
        allocationService.parkVehicle(BUILDING, vehicle, "1A", "ENTRY-GATE-1");
        printAvailability(spotTypeHandler);

        Vehicle vehicle1 = new Vehicle("WB080019", SUV_CAR, "RED", user);
        allocationService.parkVehicle(BUILDING, vehicle1, "2A", "ENTRY-GATE-2");

        Vehicle vehicle2 = new Vehicle("WB080029", BUS, "BLUE", user);
        allocationService.parkVehicle(BUILDING, vehicle2, "2A", "ENTRY-GATE-1");
        printAvailability(spotTypeHandler);

        Vehicle vehicle3 = new Vehicle("WB080039", BUS, "BLUE", user);
        allocationService.parkVehicle(BUILDING, vehicle3, "3A", "ENTRY-GATE-2");

        Vehicle vehicle4 = new Vehicle("WB080049", BIKE, "YELLOW", user);
        allocationService.parkVehicle(BUILDING, vehicle4, "3A", "ENTRY-GATE-1");
        printAvailability(spotTypeHandler);

        Ticket exitTicket = allocationService.exitVehicle(BUILDING, vehicle4.getVehicleNumber(), "EXIT-GATE-1");
        System.out.println("Exit ticket: " + exitTicket);
        printAvailability(spotTypeHandler);

        // Sample fares for representative durations, independent of real elapsed time.
        System.out.println("Sample fare, MEDIUM spot, 45 minutes: "
                + PricingStrategyFactory.getStrategy(ParkingType.MEDIUM).computeFare(45));
        System.out.println("Sample fare, LARGE spot, 130 minutes: "
                + PricingStrategyFactory.getStrategy(ParkingType.LARGE).computeFare(130));
        System.out.println();

        // Demonstrate validation: exiting a vehicle that was already checked out (or never parked) fails loudly.
        try {
            allocationService.exitVehicle(BUILDING, vehicle4.getVehicleNumber(), "EXIT-GATE-2");
        } catch (VehicleNotParkedException e) {
            System.out.println("Expected failure: " + e.getMessage());
        }

        // Demonstrate validation: parking into a fully occupied spot type fails loudly instead of silently no-op-ing.
        try {
            for (int i = 0; i < 10; i++) {
                allocationService.parkVehicle(BUILDING, new Vehicle("WB0800" + (60 + i), TRUCK, "WHITE", user),
                        "3A", "ENTRY-GATE-2");
            }
        } catch (NoSpotAvailableException e) {
            System.out.println("Expected failure: " + e.getMessage());
        }

        printAvailability(spotTypeHandler);
    }

    private static void printAvailability(SpotTypeHandler spotTypeHandler) {
        System.out.println("ALL " + spotTypeHandler.getAvailabilityForBuilding(BUILDING));
        for (String floor : FLOORS) {
            System.out.println(" " + floor + " " + spotTypeHandler.getAvailabilityForFloor(BUILDING, floor));
        }
        System.out.println();
    }
}
