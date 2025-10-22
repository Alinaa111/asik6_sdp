// Concrete Strategy Implementation
public class WalkingTravelStrategy implements TravelStrategy {
    // Override methods for making travel
    @Override
    public void planRoute(String start, String destination) {
        System.out.println("Planning walk route");
    }

    @Override
    public double estimateTime(double distance) {
        return distance / 5;
    }

    @Override
    public double estimateCost(double distance) {
        return 0; // free
    }
}
