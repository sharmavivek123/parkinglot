package src2025.src_2026_parkingalot.dto;

import src2025.src_2026_parkingalot.vehicleType.VehicleType;

public class Vehicle {

    private String vehicleNumber;
    private VehicleType vehicleType;
    private String color;
    private User user;

    public Vehicle(String vehicleNumber, VehicleType vehicleType, String color, User user) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.color = color;
        this.user = user;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "vehicleNumber='" + vehicleNumber + '\'' +
                ", vehicleType=" + vehicleType +
                ", color='" + color + '\'' +
                ", user=" + user +
                '}';
    }
}
