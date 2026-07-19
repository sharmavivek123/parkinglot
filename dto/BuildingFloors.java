package src2025.src_2026_parkingalot.dto;

public class BuildingFloors {

    private String nameOfFloor;
    private int totalSmallInventory;
    private int totalMediumInventory;
    private int totalLargeInventory;


    public BuildingFloors(String nameOfFloor, int totalSmallInventory, int totalMediumInventory, int totalLargeInventory) {
        this.nameOfFloor = nameOfFloor;
        this.totalSmallInventory = totalSmallInventory;
        this.totalMediumInventory = totalMediumInventory;
        this.totalLargeInventory = totalLargeInventory;
    }

    public BuildingFloors() {
    }

    public String getNameOfFloor() {
        return nameOfFloor;
    }

    public void setNameOfFloor(String nameOfFloor) {
        this.nameOfFloor = nameOfFloor;
    }

    public int getTotalSmallInventory() {
        return totalSmallInventory;
    }

    public void setTotalSmallInventory(int totalSmallInventory) {
        this.totalSmallInventory = totalSmallInventory;
    }

    public int getTotalMediumInventory() {
        return totalMediumInventory;
    }

    public void setTotalMediumInventory(int totalMediumInventory) {
        this.totalMediumInventory = totalMediumInventory;
    }

    public int getTotalLargeInventory() {
        return totalLargeInventory;
    }

    public void setTotalLargeInventory(int totalLargeInventory) {
        this.totalLargeInventory = totalLargeInventory;
    }
}
