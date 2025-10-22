// Concrete Strategy Implementation
public class CarTravelStrategy implements TravelStrategy {
    // Car attribute
    private double fuelCostPerKm = 40;

    // Override methods for making travel
    @Override
    public void planRoute(String start, String destination) {
        System.out.println("Planning the fastest driving route via highways");
    }

    @Override
    public double estimateTime(double distance) {
        return distance / 60; // average speed 60 km/h
    }

    @Override
    public double estimateCost(double distance) {
        return distance * fuelCostPerKm;
    }
}
