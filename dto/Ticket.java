package src2025.src_2026_parkingalot.dto;

import src2025.src_2026_parkingalot.spottype.ParkingType;

import java.util.Date;

public class Ticket {

    private final String vehicleNumber;
    private final String buildingName;
    private final String floor;
    private final String spotId;
    private final ParkingType parkingType;
    private final Date startTime;
    private final String entryGateId;
    private Date endTime;
    private double fare;
    private String exitGateId;

    public Ticket(String vehicleNumber, String buildingName, String floor, String spotId,
                   ParkingType parkingType, Date startTime, String entryGateId) {
        this.vehicleNumber = vehicleNumber;
        this.buildingName = buildingName;
        this.floor = floor;
        this.spotId = spotId;
        this.parkingType = parkingType;
        this.startTime = startTime;
        this.entryGateId = entryGateId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public String getFloor() {
        return floor;
    }

    public String getSpotId() {
        return spotId;
    }

    public ParkingType getParkingType() {
        return parkingType;
    }

    public Date getStartTime() {
        return startTime;
    }

    public String getEntryGateId() {
        return entryGateId;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    public String getExitGateId() {
        return exitGateId;
    }

    public void setExitGateId(String exitGateId) {
        this.exitGateId = exitGateId;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "vehicleNumber='" + vehicleNumber + '\'' +
                ", buildingName='" + buildingName + '\'' +
                ", floor='" + floor + '\'' +
                ", spotId='" + spotId + '\'' +
                ", parkingType=" + parkingType +
                ", startTime=" + startTime +
                ", entryGateId='" + entryGateId + '\'' +
                ", endTime=" + endTime +
                ", fare=" + fare +
                ", exitGateId='" + exitGateId + '\'' +
                '}';
    }
}
