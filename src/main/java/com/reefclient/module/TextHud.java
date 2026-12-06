package com.reefclient.module;

import com.reefclient.Theme;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** A one-line ocean-styled panel. Subclasses only supply the text. */
public abstract class TextHud extends HudModule {
    protected TextHud(String id, String name, String desc, int x, int y, boolean on) {
        super(id, name, desc, x, y, on);
    }

    protected abstract String text(MinecraftClient mc);

    @Override
    public void render(DrawContext ctx, MinecraftClient mc) {
        String t = text(mc);
        if (t == null) return;
        w = mc.textRenderer.getWidth(t) + 10;
        h = 14;
        Theme.panel(ctx, x, y, w, h);
        ctx.drawTextWithShadow(mc.textRenderer, t, x + 5, y + 3, Theme.TEXT);
    }
}
