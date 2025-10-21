package dev.yeunikey.strategies;

import dev.yeunikey.strategies.interfaces.NavigationStrategy;

/**
 * Concrete Strategy
 * Implements the navigation algorithm using Walk.
 */
public class WalkingStrategy implements NavigationStrategy {

    /**
     * Concrete strategy for building a walking route.
     */
    @Override
    public String buildRoute(String origin, String destination) {
        // Simulate logic for a walking route
        double distance = 2.5; // km
        int time = 35; // minutes
        int calories = 120; // kcal
        return String.format("Walking route from '%s' to '%s':\n" +
                        "  - Distance: %.1f km.\n" +
                        "  - Estimated time: %d min.\n" +
                        "  - Calories burned: ~%d kcal.",
                origin, destination, distance, time, calories);
    }

}

