package src2025.src_2026_parkingalot.spotTypeHandler.impl;

import src2025.src_2026_parkingalot.spot.ParkingSpot;
import src2025.src_2026_parkingalot.spottype.ParkingType;

import java.util.EnumMap;
import java.util.Map;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

class BuildingParkingState {

    // Only FREE spots live in these queues. poll()/offer() are the atomic claim/release -
    // no external lock needed, and different (floor, type) buckets never contend with each other.
    private final Map<String, Map<ParkingType, Queue<ParkingSpot>>> freeSpotsByFloorAndType = new ConcurrentHashMap<>();
    private final Map<String, ParkingSpot> spotsById = new ConcurrentHashMap<>();
    private final AtomicInteger spotSequence = new AtomicInteger();

    BuildingParkingState(List<String> floors) {
        for (String floor : floors) {
            Map<ParkingType, Queue<ParkingSpot>> byType = new EnumMap<>(ParkingType.class);
            for (ParkingType type : ParkingType.values()) {
                byType.put(type, new LinkedBlockingQueue<>());
            }
            freeSpotsByFloorAndType.put(floor, byType);
        }
    }

    void addSpots(String floor, ParkingType type, int count) {
        Queue<ParkingSpot> freeSpots = freeQueueFor(floor, type);

        for (int i = 0; i < count; i++) {
            String spotId = floor + "-" + type.name().charAt(0) + "-" + spotSequence.incrementAndGet();
            ParkingSpot spot = new ParkingSpot(spotId, floor, type);
            spotsById.put(spotId, spot);
            freeSpots.offer(spot);
        }
    }

    /**
     * The only step that needs atomicity: poll() hands a given spot to exactly one caller,
     * so no separate "check free, then occupy" locking is required.
     */
    ParkingSpot claimSpot(String floor, ParkingType type, String vehicleNumber) {
        ParkingSpot spot = freeQueueFor(floor, type).poll();

        if (spot != null) {
            spot.occupy(vehicleNumber);
        }

        return spot;
    }

    void releaseSpot(String spotId) {
        ParkingSpot spot = spotsById.get(spotId);

        if (spot == null) {
            return;
        }

        spot.vacate();
        freeQueueFor(spot.getFloor(), spot.getParkingType()).offer(spot);
    }

    Map<ParkingType, Integer> totalAvailability() {
        Map<ParkingType, Integer> result = new EnumMap<>(ParkingType.class);
        for (ParkingType type : ParkingType.values()) {
            result.put(type, 0);
        }

        for (Map<ParkingType, Queue<ParkingSpot>> byType : freeSpotsByFloorAndType.values()) {
            for (ParkingType type : ParkingType.values()) {
                result.merge(type, byType.get(type).size(), Integer::sum);
            }
        }

        return result;
    }

    Map<ParkingType, Integer> floorAvailability(String floor) {
        Map<ParkingType, Queue<ParkingSpot>> byType = freeSpotsByFloorAndType.get(floor);

        if (byType == null) {
            throw new IllegalArgumentException("Unknown floor: " + floor);
        }

        Map<ParkingType, Integer> result = new EnumMap<>(ParkingType.class);
        for (ParkingType type : ParkingType.values()) {
            result.put(type, byType.get(type).size());
        }

        return result;
    }

    private Queue<ParkingSpot> freeQueueFor(String floor, ParkingType type) {
        Map<ParkingType, Queue<ParkingSpot>> byType = freeSpotsByFloorAndType.get(floor);

        if (byType == null) {
            throw new IllegalArgumentException("Unknown floor: " + floor);
        }

        return byType.get(type);
    }
}
