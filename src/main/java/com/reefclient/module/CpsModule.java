package com.reefclient.module;

import net.minecraft.client.MinecraftClient;

import java.util.ArrayDeque;
import java.util.Deque;

public class CpsModule extends TextHud {
    private final Deque<Long> left = new ArrayDeque<>(), right = new ArrayDeque<>();
    private boolean lastL, lastR;

    public CpsModule() { super("cps", "CPS", "Clicks per second (left | right).", 4, 84, true); }

    @Override
    public void onTick(MinecraftClient mc) {
        long now = System.currentTimeMillis();
        boolean nl = false, nr = false;
        if (mc.currentScreen == null) {
            nl = mc.options.attackKey.isPressed();
            nr = mc.options.useKey.isPressed();
        }
        if (nl && !lastL) left.add(now);
        if (nr && !lastR) right.add(now);
        lastL = nl; lastR = nr;
        while (!left.isEmpty() && now - left.peekFirst() > 1000) left.pollFirst();
        while (!right.isEmpty() && now - right.peekFirst() > 1000) right.pollFirst();
    }

    @Override protected String text(MinecraftClient mc) { return "CPS: " + left.size() + " | " + right.size(); }
}
