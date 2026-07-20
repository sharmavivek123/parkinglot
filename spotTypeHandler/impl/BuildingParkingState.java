package src2025.src_2026_parkingalot.spotTypeHandler.impl;

import src2025.src_2026_parkingalot.spot.ParkingSpot;
import src2025.src_2026_parkingalot.spottype.ParkingType;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

class BuildingParkingState {

    private final Map<String, Map<ParkingType, List<ParkingSpot>>> spotsByFloorAndType = new HashMap<>();
    private final Map<String, ParkingSpot> spotsById = new HashMap<>();
    private final AtomicInteger spotSequence = new AtomicInteger();

    BuildingParkingState(List<String> floors) {
        for (String floor : floors) {
            Map<ParkingType, List<ParkingSpot>> byType = new EnumMap<>(ParkingType.class);
            for (ParkingType type : ParkingType.values()) {
                byType.put(type, new ArrayList<>());
            }
            spotsByFloorAndType.put(floor, byType);
        }
    }

    void addSpots(String floor, ParkingType type, int count) {
        List<ParkingSpot> spots = spotsFor(floor, type);

        for (int i = 0; i < count; i++) {
            String spotId = floor + "-" + type.name().charAt(0) + "-" + spotSequence.incrementAndGet();
            ParkingSpot spot = new ParkingSpot(spotId, floor, type);
            spots.add(spot);
            spotsById.put(spotId, spot);
        }
    }

    List<ParkingSpot> spotsFor(String floor, ParkingType type) {
        Map<ParkingType, List<ParkingSpot>> byType = spotsByFloorAndType.get(floor);

        if (byType == null) {
            throw new IllegalArgumentException("Unknown floor: " + floor);
        }

        return byType.get(type);
    }

    ParkingSpot spotById(String spotId) {
        return spotsById.get(spotId);
    }

    Map<ParkingType, Integer> totalAvailability() {
        Map<ParkingType, Integer> result = new EnumMap<>(ParkingType.class);
        for (ParkingType type : ParkingType.values()) {
            result.put(type, 0);
        }

        for (Map<ParkingType, List<ParkingSpot>> byType : spotsByFloorAndType.values()) {
            for (ParkingType type : ParkingType.values()) {
                result.merge(type, countFree(byType.get(type)), Integer::sum);
            }
        }

        return result;
    }

    Map<ParkingType, Integer> floorAvailability(String floor) {
        Map<ParkingType, List<ParkingSpot>> byType = spotsByFloorAndType.get(floor);

        if (byType == null) {
            throw new IllegalArgumentException("Unknown floor: " + floor);
        }

        Map<ParkingType, Integer> result = new EnumMap<>(ParkingType.class);
        for (ParkingType type : ParkingType.values()) {
            result.put(type, countFree(byType.get(type)));
        }

        return result;
    }

    private int countFree(List<ParkingSpot> spots) {
        int free = 0;
        for (ParkingSpot spot : spots) {
            if (!spot.isOccupied()) {
                free++;
            }
        }
        return free;
    }
}
