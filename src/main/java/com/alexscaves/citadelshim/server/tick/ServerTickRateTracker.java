package com.alexscaves.citadelshim.server.tick;

import net.minecraft.server.MinecraftServer;

public class ServerTickRateTracker {
    private final MinecraftServer server;

    public ServerTickRateTracker(MinecraftServer server) {
        this.server = server;
    }

    public static ServerTickRateTracker getForServer(MinecraftServer server) {
        return new ServerTickRateTracker(server);
    }

    public int getServerTickLengthMs() {
        return 50;
    }
}
