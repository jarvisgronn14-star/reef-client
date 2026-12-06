package com.reefclient.module;

import com.reefclient.ReefClient;
import net.minecraft.client.MinecraftClient;

/** Hold the zoom key (default C) to narrow your FOV; releases back to your old FOV. */
public class ZoomModule extends Module {
    private Integer saved = null;

    public ZoomModule() { super("zoom", "Zoom", "Hold C to zoom in like a spyglass.", true); }

    @Override
    public void onTick(MinecraftClient mc) {
        var fov = mc.options.getFov();
        boolean want = enabled && mc.player != null && mc.currentScreen == null
                && ReefClient.zoomKey != null && ReefClient.zoomKey.isPressed();
        if (want) {
            if (saved == null) saved = fov.getValue();
            fov.setValue(30);
        } else if (saved != null) {
            fov.setValue(saved);
            saved = null;
        }
    }
}
