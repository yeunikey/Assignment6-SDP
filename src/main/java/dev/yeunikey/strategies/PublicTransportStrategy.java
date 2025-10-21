package dev.yeunikey.strategies;

import dev.yeunikey.strategies.interfaces.NavigationStrategy;

/**
 * Concrete Strategy
 * Implements the navigation algorithm using Public transport.
 */
public class PublicTransportStrategy implements NavigationStrategy {

    /**
     * Concrete strategy for building a public transport route.
     */
    @Override
    public String buildRoute(String origin, String destination) {
        // Simulate logic for public transport
        int time = 45; // minutes
        int changes = 1;
        return String.format("Public Transport route from '%s' to '%s':\n" +
                        "  - Estimated time: %d min.\n" +
                        "  - Number of transfers: %d.\n" +
                        "  - Recommendation: Check the schedule for bus #5.",
                origin, destination, time, changes);
    }

}

