package com.reefclient.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/** The small single-line modules, grouped in one file. */
public final class SimpleModules {
    private SimpleModules() {}

    public static class Fps extends TextHud {
        public Fps() { super("fps", "FPS", "Frames per second - your swim speed.", 4, 4, true); }
        @Override protected String text(MinecraftClient mc) { return "FPS: " + mc.getCurrentFps(); }
    }

    public static class Depth extends TextHud {
        public Depth() { super("depth", "Depth / Coordinates", "XYZ position. Y is your depth.", 4, 20, true); }
        @Override protected String text(MinecraftClient mc) {
            return String.format("Depth(Y): %d   X: %d  Z: %d",
                    (int) Math.floor(mc.player.getY()), (int) Math.floor(mc.player.getX()), (int) Math.floor(mc.player.getZ()));
        }
    }

    public static class Biome extends TextHud {
        public Biome() { super("biome", "Biome", "Which part of the ocean you're in.", 4, 36, true); }
        @Override protected String text(MinecraftClient mc) {
            String id = mc.world.getBiome(mc.player.getBlockPos()).getKey()
                    .map(k -> k.getValue().getPath()).orElse("unknown");
            return "Biome: " + id.replace('_', ' ');
        }
    }

    public static class Clock extends TextHud {
        private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("HH:mm");
        public Clock() { super("clock", "Tide Clock", "Real-world time.", 4, 52, false); }
        @Override protected String text(MinecraftClient mc) { return "Time: " + LocalTime.now().format(F); }
    }

    public static class Ping extends TextHud {
        public Ping() { super("ping", "Ping", "Latency to the server.", 4, 68, true); }
        @Override protected String text(MinecraftClient mc) {
            if (mc.getNetworkHandler() == null) return "Ping: --";
            PlayerListEntry e = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            return e == null ? "Ping: --" : "Ping: " + e.getLatency() + " ms";
        }
    }
}
