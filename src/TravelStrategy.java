// Strategy Interface
public interface TravelStrategy {
    // General methods for next concrete classes
    void planRoute(String start, String destination);
    double estimateTime(double distance);
    double estimateCost(double distance);
}

