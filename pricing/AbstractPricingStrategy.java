package src2025.src_2026_parkingalot.pricing;

public abstract class AbstractPricingStrategy implements PricingStrategy {

    private final double ratePerHour;

    protected AbstractPricingStrategy(double ratePerHour) {
        this.ratePerHour = ratePerHour;
    }

    @Override
    public double computeFare(long totalMinutes) {
        long hours = totalMinutes / 60;
        long minutes = totalMinutes % 60;

        if (minutes >= 10) {
            hours += 1;
        }

        return hours * ratePerHour;
    }
}
