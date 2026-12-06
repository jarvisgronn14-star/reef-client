package com.reefclient.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;

public class ArmorModule extends HudModule {
    private static final EquipmentSlot[] SLOTS = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET };

    public ArmorModule() {
        super("armor", "Armor Status", "Shows your armor with durability bars.", 4, 200, true);
        w = 18; h = 72;
    }

    @Override
    public void render(DrawContext ctx, MinecraftClient mc) {
        for (int i = 0; i < SLOTS.length; i++) {
            ItemStack s = mc.player.getEquippedStack(SLOTS[i]);
            if (s.isEmpty()) continue;
            ctx.drawItem(s, x, y + i * 18);
            ctx.drawStackOverlay(mc.textRenderer, s, x, y + i * 18);
        }
    }
}
