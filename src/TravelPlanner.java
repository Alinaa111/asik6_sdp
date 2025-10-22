// Context Class
public class TravelPlanner {
    private TravelStrategy travelStrategy;

    // Setting travel strategy
    public void setTravelStrategy(TravelStrategy travelStrategy) {
        this.travelStrategy = travelStrategy;
    }

    public void planTravel(String start, String destination, double distance) {
        travelStrategy.planRoute(start, destination);
        System.out.println("Estimated time (in hours): " + travelStrategy.estimateTime(distance));
        System.out.println("Estimated cost (tenge): " + travelStrategy.estimateCost(distance));
    }
}
