package com.reefclient.module;

import net.minecraft.client.MinecraftClient;

public abstract class Module {
    public final String id, name, description;
    public boolean enabled;

    protected Module(String id, String name, String description, boolean enabledByDefault) {
        this.id = id; this.name = name; this.description = description; this.enabled = enabledByDefault;
    }

    /** Called every client tick, even when disabled (so modules can clean up). */
    public void onTick(MinecraftClient mc) {}
}
