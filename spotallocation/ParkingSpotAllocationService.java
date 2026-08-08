package src2025.src_2026_parkingalot.spotallocation;

import src2025.src_2026_parkingalot.dto.Ticket;
import src2025.src_2026_parkingalot.dto.Vehicle;
import src2025.src_2026_parkingalot.spottype.ParkingType;

public interface ParkingSpotAllocationService {

    ParkingType resolveParkingType(Vehicle vehicle);

    Ticket parkVehicle(String buildingName, Vehicle vehicle, String floor, String entryGateId);

    Ticket exitVehicle(String buildingName, String vehicleNumber, String exitGateId);
}
