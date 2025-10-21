package dev.yeunikey.strategies.interfaces;

/**
 * The Strategy Interface
 * The Context will use this interface to call a specific strategy.
 */
public interface NavigationStrategy {
    String buildRoute(String origin, String destination);
}

