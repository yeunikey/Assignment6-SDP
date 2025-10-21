package dev.yeunikey;

import dev.yeunikey.strategies.interfaces.NavigationStrategy;

/**
 * The Context Class
 * Contains a reference to one of the strategy objects. The context does not
 * know the concrete type of a strategy. It should work with all strategies
 * via the common interface.
 */
public class Navigator {

    private NavigationStrategy strategy;

    public Navigator(NavigationStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Allows changing the strategy at runtime.
     */
    public void setStrategy(NavigationStrategy strategy) {
        System.out.println(String.format("\n--- Switching strategy to: %s ---\n", strategy.getClass().getSimpleName()));
        this.strategy = strategy;
    }

    /**
     * The context delegates the route building to the current strategy object.
     */
    public void planRoute(String origin, String destination) {
        System.out.println(String.format("Planning route from '%s' to '%s':", origin, destination));
        String routePlan = this.strategy.buildRoute(origin, destination);
        System.out.println(routePlan);
    }

}