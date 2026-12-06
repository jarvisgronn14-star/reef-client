package com.reefclient;

import net.minecraft.client.gui.DrawContext;

/** Ocean colour palette + panel drawing shared by every HUD module. */
public final class Theme {
    public static final int TEXT   = 0xFFE0FBFC;
    public static final int ACCENT = 0xFF2EC4B6;   // seafoam
    public static final int DEEP   = 0x8C06283D;   // deep water panel
    public static final int PRESSED = 0xCC2EC4B6;

    private Theme() {}

    public static void panel(DrawContext ctx, int x, int y, int w, int h) {
        ctx.fill(x, y, x + w, y + h, DEEP);
        ctx.fill(x, y, x + w, y + 1, ACCENT);          // bright "waterline" on top
        ctx.fill(x, y + h - 1, x + w, y + h, 0x552EC4B6);
    }
}
