package com.reefclient.module;

import net.minecraft.client.MinecraftClient;

/** Holds sprint for you while you walk forward (a vanilla-legal quality-of-life feature). */
public class AutoSprintModule extends Module {
    private boolean forced;

    public AutoSprintModule() { super("sprint", "Auto Sprint", "Sprints automatically while moving forward.", false); }

    @Override
    public void onTick(MinecraftClient mc) {
        boolean want = enabled && mc.player != null && mc.currentScreen == null
                && mc.options.forwardKey.isPressed() && !mc.player.isSneaking()
                && mc.player.getHungerManager().getFoodLevel() > 6;
        if (want) { mc.options.sprintKey.setPressed(true); forced = true; }
        else if (forced) { mc.options.sprintKey.setPressed(false); forced = false; }
    }
}
