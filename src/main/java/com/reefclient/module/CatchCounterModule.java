package com.reefclient.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

/**
 * Counts fish that land in your inventory while you're holding a fishing rod.
 * (Cod, salmon, tropical fish, pufferfish.) Reset it from the Reef menu.
 */
public class CatchCounterModule extends TextHud {
    public int caught = 0;
    private int last = -1;

    public CatchCounterModule() { super("catches", "Catch Counter", "Counts fish reeled in while holding a rod.", 4, 100, true); }

    public void reset() { caught = 0; }

    private static boolean isFish(ItemStack s) {
        return s.isOf(Items.COD) || s.isOf(Items.SALMON) || s.isOf(Items.TROPICAL_FISH) || s.isOf(Items.PUFFERFISH);
    }

    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) { last = -1; return; }
        int total = 0;
        var inv = mc.player.getInventory();
        for (int i = 0; i < inv.size(); i++) {
            ItemStack s = inv.getStack(i);
            if (isFish(s)) total += s.getCount();
        }
        boolean fishing = mc.player.getMainHandStack().isOf(Items.FISHING_ROD) || mc.player.getOffHandStack().isOf(Items.FISHING_ROD);
        if (last >= 0 && total > last && fishing) caught += total - last;
        last = total;
    }

    @Override protected String text(MinecraftClient mc) { return "Fish caught: " + caught; }
}
