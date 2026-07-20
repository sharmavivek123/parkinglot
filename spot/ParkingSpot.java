package src2025.src_2026_parkingalot.spot;

import src2025.src_2026_parkingalot.spottype.ParkingType;

public class ParkingSpot {

    private final String spotId;
    private final String floor;
    private final ParkingType parkingType;
    private boolean occupied;
    private String vehicleNumber;

    public ParkingSpot(String spotId, String floor, ParkingType parkingType) {
        this.spotId = spotId;
        this.floor = floor;
        this.parkingType = parkingType;
        this.occupied = false;
    }

    public void occupy(String vehicleNumber) {
        this.occupied = true;
        this.vehicleNumber = vehicleNumber;
    }

    public void vacate() {
        this.occupied = false;
        this.vehicleNumber = null;
    }

    public String getSpotId() {
        return spotId;
    }

    public String getFloor() {
        return floor;
    }

    public ParkingType getParkingType() {
        return parkingType;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    @Override
    public String toString() {
        return "ParkingSpot{" +
                "spotId='" + spotId + '\'' +
                ", floor='" + floor + '\'' +
                ", parkingType=" + parkingType +
                ", occupied=" + occupied +
                ", vehicleNumber='" + vehicleNumber + '\'' +
                '}';
    }
}
