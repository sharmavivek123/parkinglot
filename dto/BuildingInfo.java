package src2025.src_2026_parkingalot.dto;

import java.util.*;

public class BuildingInfo {
    private String name;
    List<BuildingFloors> buildingFloorsList;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<BuildingFloors> getBuildingFloorsList() {
        return buildingFloorsList;
    }

    public void setBuildingFloorsList(List<BuildingFloors> buildingFloorsList) {
        this.buildingFloorsList = buildingFloorsList;
    }
}
