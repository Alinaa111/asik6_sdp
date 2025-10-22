// Client class
public class Client {
    public static void main(String[] args) {
        TravelPlanner planner = new TravelPlanner();
        double distance = 20.0;
        String start = "Airport N. Nazarbayev";
        String destination = "Railway Station Astana-1";

        System.out.println("Here different strategies to make route from " + start + " to " + destination);
        System.out.println();

        // Car Strategy Usage
        planner.setTravelStrategy(new CarTravelStrategy());
        System.out.println("Traveling by CAR");
        planner.planTravel(start, destination, distance);
        System.out.println();

        // Bus Strategy Usage
        planner.setTravelStrategy(new BusTravelStrategy());
        System.out.println("Traveling by BUS");
        planner.planTravel(start, destination, distance);
        System.out.println();

        // Bicycle Strategy Usage
        planner.setTravelStrategy(new BicycleTravelStrategy());
        System.out.println("Traveling by BICYCLE");
        planner.planTravel(start, destination, distance);
        System.out.println();

        // Walking Strategy Usage
        planner.setTravelStrategy(new WalkingTravelStrategy());
        System.out.println("Travelling by WALKING");
        planner.planTravel(start, destination, distance);
    }
}