package dev.yeunikey;

import dev.yeunikey.strategies.CarStrategy;
import dev.yeunikey.strategies.PublicTransportStrategy;
import dev.yeunikey.strategies.WalkingStrategy;

/**
 * The Client Code
 * Creates a specific strategy object and passes it to the context.
 */
public class Main {

    public static void main(String[] args) {
        // Define route points
        String startPoint = "Home";
        String endPoint = "Work";

        // 1. Create a navigator with an initial strategy (driving a car)
        Navigator navigator = new Navigator(new CarStrategy());
        navigator.planRoute(startPoint, endPoint);

        // 2. Later in the day, decide to take public transport
        // Change the strategy on the fly
        navigator.setStrategy(new PublicTransportStrategy());
        navigator.planRoute(startPoint, endPoint);

        // 3. In the evening, decide to walk
        // Change the strategy again
        navigator.setStrategy(new WalkingStrategy());
        navigator.planRoute(startPoint, endPoint);
    }

}