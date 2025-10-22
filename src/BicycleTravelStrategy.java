// Concrete Strategy Implementation
public class BicycleTravelStrategy implements TravelStrategy {
    // Bicycle attribute
    private double effortFactor = 1.2;

    // Override methods for making travel
    @Override
    public void planRoute(String start, String destination) {
        System.out.println("Planning a bike route");
    }

    @Override
    public double estimateTime(double distance) {
        return distance / 15 * effortFactor;
    }

    @Override
    public double estimateCost(double distance) {
        return 0; // free
    }
}
