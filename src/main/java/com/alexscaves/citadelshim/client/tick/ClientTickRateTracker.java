package com.alexscaves.citadelshim.client.tick;

/**
 * Simple shim providing a constant client tick length.
 */
public class ClientTickRateTracker {
    public static int getClientTickLengthMs() {
        return 50;
    }
}
