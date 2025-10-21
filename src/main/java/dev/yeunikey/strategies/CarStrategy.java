package dev.yeunikey.strategies;

import dev.yeunikey.strategies.interfaces.NavigationStrategy;

/**
 * Concrete Strategy
 * Implements the navigation algorithm using Car.
 */
public class CarStrategy implements NavigationStrategy {

    /**
     * Concrete strategy for building a car route.
     */
    @Override
    public String buildRoute(String origin, String destination) {
        // Simulate complex logic for building a car route
        int distance = 15; // km
        int time = 25; // minutes
        return String.format("Car route from '%s' to '%s':\n" +
                        "  - Distance: %d km.\n" +
                        "  - Estimated time: %d min.\n" +
                        "  - Recommendation: Be aware of potential traffic jams.",
                origin, destination, distance, time);
    }

}