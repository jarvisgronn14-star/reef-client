package com.reefclient.module;

import java.util.ArrayList;
import java.util.List;

public final class ModuleManager {
    private static final List<Module> ALL = new ArrayList<>();
    private static final List<HudModule> HUD = new ArrayList<>();
    public static CatchCounterModule catches;

    private ModuleManager() {}

    public static void init() {
        if (!ALL.isEmpty()) return;
        catches = new CatchCounterModule();
        add(new SimpleModules.Fps());
        add(new CpsModule());
        add(new SimpleModules.Depth());
        add(new SimpleModules.Biome());
        add(new SimpleModules.Ping());
        add(new SimpleModules.Clock());
        add(catches);
        add(new KeystrokesModule());
        add(new ArmorModule());
        add(new AutoSprintModule());
        add(new ZoomModule());
    }

    private static void add(Module m) {
        ALL.add(m);
        if (m instanceof HudModule h) HUD.add(h);
    }

    public static List<Module> all() { return ALL; }
    public static List<HudModule> hudModules() { return HUD; }
}
