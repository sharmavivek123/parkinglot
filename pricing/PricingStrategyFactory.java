package src2025.src_2026_parkingalot.pricing;

import src2025.src_2026_parkingalot.spottype.ParkingType;

import java.util.EnumMap;
import java.util.Map;

public class PricingStrategyFactory {

    private static final Map<ParkingType, PricingStrategy> STRATEGIES = new EnumMap<>(ParkingType.class);

    static {
        STRATEGIES.put(ParkingType.SMALL, new SmallSpotPricingStrategy());
        STRATEGIES.put(ParkingType.MEDIUM, new MediumSpotPricingStrategy());
        STRATEGIES.put(ParkingType.LARGE, new LargeSpotPricingStrategy());
    }

    private PricingStrategyFactory() {
    }

    public static PricingStrategy getStrategy(ParkingType parkingType) {
        PricingStrategy strategy = STRATEGIES.get(parkingType);

        if (strategy == null) {
            throw new IllegalArgumentException("No pricing strategy configured for " + parkingType);
        }

        return strategy;
    }
}
