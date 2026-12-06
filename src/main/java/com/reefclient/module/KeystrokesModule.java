package com.reefclient.module;

import com.reefclient.Theme;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;

public class KeystrokesModule extends HudModule {
    public KeystrokesModule() {
        super("keystrokes", "Keystrokes", "Shows WASD, mouse buttons and jump.", 4, 120, true);
        w = 60; h = 74;
    }

    private void key(DrawContext ctx, MinecraftClient mc, int kx, int ky, int kw, int kh, String label, KeyBinding kb) {
        boolean down = kb.isPressed();
        ctx.fill(kx, ky, kx + kw, ky + kh, down ? Theme.PRESSED : Theme.DEEP);
        ctx.fill(kx, ky, kx + kw, ky + 1, Theme.ACCENT);
        int tw = mc.textRenderer.getWidth(label);
        ctx.drawText(mc.textRenderer, label, kx + (kw - tw) / 2, ky + (kh - 8) / 2 + 1,
                down ? 0xFF03212E : Theme.TEXT, false);
    }

    @Override
    public void render(DrawContext ctx, MinecraftClient mc) {
        var o = mc.options;
        key(ctx, mc, x + 20, y,      18, 18, "W", o.forwardKey);
        key(ctx, mc, x,      y + 20, 18, 18, "A", o.leftKey);
        key(ctx, mc, x + 20, y + 20, 18, 18, "S", o.backKey);
        key(ctx, mc, x + 40, y + 20, 18, 18, "D", o.rightKey);
        key(ctx, mc, x,      y + 40, 29, 18, "LMB", o.attackKey);
        key(ctx, mc, x + 31, y + 40, 29, 18, "RMB", o.useKey);
        key(ctx, mc, x,      y + 60, 60, 14, "SPACE", o.jumpKey);
    }
}
