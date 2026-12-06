package com.reefclient.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public abstract class HudModule extends Module {
    public int x, y;
    public int w = 60, h = 14;   // updated each render; used for drag hit-testing

    protected HudModule(String id, String name, String description, int x, int y, boolean on) {
        super(id, name, description, on);
        this.x = x; this.y = y;
    }

    public abstract void render(DrawContext ctx, MinecraftClient mc);

    public boolean contains(double mx, double my) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }
}
