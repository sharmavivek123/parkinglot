package src2025.src_2026_parkingalot.spotallocation.impl;

import src2025.src_2026_parkingalot.dto.Ticket;
import src2025.src_2026_parkingalot.dto.Vehicle;
import src2025.src_2026_parkingalot.exception.NoSpotAvailableException;
import src2025.src_2026_parkingalot.exception.VehicleNotParkedException;
import src2025.src_2026_parkingalot.pricing.PricingStrategyFactory;
import src2025.src_2026_parkingalot.spot.ParkingSpot;
import src2025.src_2026_parkingalot.spotTypeHandler.SpotTypeHandler;
import src2025.src_2026_parkingalot.spotallocation.ParkingSpotAllocationService;
import src2025.src_2026_parkingalot.spottype.ParkingType;
import src2025.src_2026_parkingalot.vehicleType.VehicleType;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingSpotAllocationServiceImpl implements ParkingSpotAllocationService {

    private final SpotTypeHandler spotTypeHandler;
    private final Map<String, Ticket> activeTickets = new ConcurrentHashMap<>();
    private final Map<String, Ticket> ticketHistory = new ConcurrentHashMap<>();

    public ParkingSpotAllocationServiceImpl(SpotTypeHandler spotTypeHandler) {
        this.spotTypeHandler = spotTypeHandler;
    }

    @Override
    public ParkingType resolveParkingType(Vehicle vehicle) {
        VehicleType vehicleType = vehicle.getVehicleType();

        return switch (vehicleType) {
            case BUS, TRUCK -> ParkingType.LARGE;
            case BIKE, AUTO, TOTO -> ParkingType.SMALL;
            case MINI_CAR, COMPACT_CAR, SUV_CAR -> ParkingType.MEDIUM;
        };
    }

    @Override
    public Ticket parkVehicle(String buildingName, Vehicle vehicle, String floor, String entryGateId) {
        ParkingType parkingType = resolveParkingType(vehicle);

        ParkingSpot spot = spotTypeHandler.allocateSpot(buildingName, floor, parkingType, vehicle.getVehicleNumber());

        if (spot == null) {
            throw new NoSpotAvailableException("No " + parkingType + " spot available on floor " + floor
                    + " in " + buildingName);
        }

        Ticket ticket = new Ticket(vehicle.getVehicleNumber(), buildingName, floor, spot.getSpotId(),
                parkingType, Date.from(Instant.now()), entryGateId);
        activeTickets.put(vehicle.getVehicleNumber(), ticket);

        System.out.println("Parked vehicle " + vehicle.getVehicleNumber() + " at spot " + spot.getSpotId()
                + " (floor " + floor + ", type " + parkingType + ") via entry gate " + entryGateId);

        return ticket;
    }

    @Override
    public Ticket exitVehicle(String buildingName, String vehicleNumber, String exitGateId) {
        Ticket ticket = activeTickets.remove(vehicleNumber);

        if (ticket == null) {
            throw new VehicleNotParkedException("No active parking session for vehicle " + vehicleNumber
                    + " in " + buildingName);
        }

        spotTypeHandler.releaseSpot(buildingName, ticket.getSpotId());

        Date endTime = Date.from(Instant.now());
        ticket.setEndTime(endTime);
        ticket.setExitGateId(exitGateId);

        long totalMinutes = Duration.between(ticket.getStartTime().toInstant(), endTime.toInstant()).toMinutes();
        double fare = PricingStrategyFactory.getStrategy(ticket.getParkingType()).computeFare(totalMinutes);
        ticket.setFare(fare);

        ticketHistory.put(vehicleNumber, ticket);

        System.out.println("Vehicle " + vehicleNumber + " exited spot " + ticket.getSpotId()
                + " via exit gate " + exitGateId + " after " + totalMinutes + " minute(s) with fare " + fare);

        return ticket;
    }
}
