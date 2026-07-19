package src2025.src_2026_parkingalot.dto;

import src2025.src_2026_parkingalot.vehicleType.VehicleType;

import java.util.Date;

public class Vehicle {
    private String vehicleNumber;
    private VehicleType vehicleType;
    private String color;
    private User user;
    private Date startTime;
    private Date endDate;

    private int price;

    private String floor;


    public Vehicle(String vehicleNumber, VehicleType vehicleType, String color, User user, Date startTime, Date endDate, int price) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.color = color;
        this.user = user;
        this.startTime = startTime;
        this.endDate = endDate;
        this.price = price;
    }

    public String getFloor() {
        return floor;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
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
                ", startTime=" + startTime +
                ", endDate=" + endDate +
                ", price=" + price +
                ", floor='" + floor + '\'' +
                '}';
    }
}
