// Concrete Strategy Implementation
public class BusTravelStrategy implements TravelStrategy {
    // Bus attribute
    private double ticketPricePerKm = 15;

    // Override methods for making travel
    @Override
    public void planRoute(String start, String destination) {
        System.out.println("Planning route based on available bus lines");
    }

    @Override
    public double estimateTime(double distance) {
        return distance / 30; // slower speed 30 km/h
    }

    @Override
    public double estimateCost(double distance) {
        return distance * ticketPricePerKm;
    }
}
