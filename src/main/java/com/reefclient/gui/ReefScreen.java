package com.reefclient.gui;

import com.reefclient.ReefConfig;
import com.reefclient.module.HudModule;
import com.reefclient.module.Module;
import com.reefclient.module.ModuleManager;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

/** The Reef menu: toggle modules, drag HUD panels around, reset the catch counter. */
public class ReefScreen extends Screen {
    private HudModule dragging;
    private int dragDX, dragDY;

    public ReefScreen() { super(Text.literal("Reef Client")); }

    private static Text label(Module m) {
        return Text.literal(m.enabled ? "\u25CF " : "\u25CB ")
                .formatted(m.enabled ? Formatting.AQUA : Formatting.DARK_GRAY)
                .append(Text.literal(m.name).formatted(Formatting.WHITE));
    }

    @Override
    protected void init() {
        int colW = 150, gap = 10;
        int startX = (width - (colW * 2 + gap)) / 2;
        int y0 = 56, step = 24;
        int i = 0;
        for (Module m : ModuleManager.all()) {
            int cx = startX + (i % 2) * (colW + gap);
            int cy = y0 + (i / 2) * step;
            ButtonWidget b = ButtonWidget.builder(label(m), btn -> {
                m.enabled = !m.enabled;
                btn.setMessage(label(m));
                ReefConfig.save();
            }).dimensions(cx, cy, colW, 20).build();
            b.setTooltip(Tooltip.of(Text.literal(m.description)));
            addDrawableChild(b);
            i++;
        }
        int by = y0 + ((i + 1) / 2) * step + 8;
        addDrawableChild(ButtonWidget.builder(Text.literal("Reset catch counter"),
                b -> ModuleManager.catches.reset()).dimensions(startX, by, colW, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"),
                b -> close()).dimensions(startX + colW + gap, by, colW, 20).build());
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
        // Custom ocean gradient (also avoids vanilla's once-per-frame blur limit)
        ctx.fillGradient(0, 0, width, height, 0xDD02131F, 0xDD0A5A78);
        float t = (System.currentTimeMillis() % 100000L) / 1000f;
        String[] fish = { "><(('>", "<'))><", "><(((('>" };
        int[] ys = { height - 40, height - 70, height - 25 };
        float[] speed = { 18f, -26f, 34f };
        for (int f = 0; f < fish.length; f++) {
            float travel = (t * speed[f]) % (width + 120);
            if (travel < 0) travel += width + 120;
            int fx = (int) travel - 60;
            int fy = ys[f] + (int) (Math.sin(t * 1.5 + f) * 4);
            ctx.drawText(textRenderer, fish[f], fx, fy, 0x8840E0D0, false);
        }
        for (int b = 0; b < 14; b++) {   // rising bubbles
            int bx = (b * 97 + 31) % Math.max(width, 1);
            float rise = (t * (10 + b % 5 * 4) + b * 53) % height;
            ctx.drawText(textRenderer, "o", bx, (int) (height - rise), 0x4480F0FF, false);
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(textRenderer,
                Text.literal("REEF CLIENT").formatted(Formatting.AQUA, Formatting.BOLD), width / 2, 20, 0xFFFFFFFF);
        ctx.drawCenteredTextWithShadow(textRenderer,
                Text.literal("Click to toggle modules  -  drag the HUD panels to move them"),
                width / 2, 34, 0xFF9BE7E0);

        // Outline draggable HUD panels
        for (HudModule h : ModuleManager.hudModules()) {
            if (!h.enabled) continue;
            int c = (h == dragging) ? 0xFFFFFFFF : 0xAA2EC4B6;
            ctx.fill(h.x - 1, h.y - 1, h.x + h.w + 1, h.y, c);
            ctx.fill(h.x - 1, h.y + h.h, h.x + h.w + 1, h.y + h.h + 1, c);
            ctx.fill(h.x - 1, h.y, h.x, h.y + h.h, c);
            ctx.fill(h.x + h.w, h.y, h.x + h.w + 1, h.y + h.h, c);
        }
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (super.mouseClicked(click, doubled)) return true;   // buttons win
        double mx = click.x(), my = click.y();
        if (click.button() == 0) {
            for (int i = ModuleManager.hudModules().size() - 1; i >= 0; i--) {
                HudModule h = ModuleManager.hudModules().get(i);
                if (h.enabled && h.contains(mx, my)) {
                    dragging = h; dragDX = (int) mx - h.x; dragDY = (int) my - h.y;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        if (dragging != null) {
            dragging.x = Math.max(0, Math.min(width - dragging.w, (int) click.x() - dragDX));
            dragging.y = Math.max(0, Math.min(height - dragging.h, (int) click.y() - dragDY));
            return true;
        }
        return super.mouseDragged(click, offsetX, offsetY);
    }

    @Override
    public boolean mouseReleased(Click click) {
        if (dragging != null) { dragging = null; ReefConfig.save(); return true; }
        return super.mouseReleased(click);
    }

    @Override public void close() { ReefConfig.save(); super.close(); }
    @Override public boolean shouldPause() { return false; }
}
