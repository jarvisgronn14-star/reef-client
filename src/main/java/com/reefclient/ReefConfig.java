package com.reefclient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.reefclient.module.HudModule;
import com.reefclient.module.Module;
import com.reefclient.module.ModuleManager;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/** Saves module on/off state and HUD positions to config/reefclient.json */
public final class ReefConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("reefclient.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static class Entry { public boolean enabled; public int x, y; }

    private ReefConfig() {}

    public static void load() {
        try {
            if (!Files.exists(FILE)) return;
            Map<String, Entry> map = GSON.fromJson(Files.readString(FILE),
                    new TypeToken<Map<String, Entry>>() {}.getType());
            if (map == null) return;
            for (Module m : ModuleManager.all()) {
                Entry e = map.get(m.id);
                if (e == null) continue;
                m.enabled = e.enabled;
                if (m instanceof HudModule h) { h.x = e.x; h.y = e.y; }
            }
        } catch (Exception ex) {
            System.err.println("[ReefClient] Could not load config: " + ex);
        }
    }

    public static void save() {
        try {
            Map<String, Entry> map = new LinkedHashMap<>();
            for (Module m : ModuleManager.all()) {
                Entry e = new Entry();
                e.enabled = m.enabled;
                if (m instanceof HudModule h) { e.x = h.x; e.y = h.y; }
                map.put(m.id, e);
            }
            Files.writeString(FILE, GSON.toJson(map));
        } catch (Exception ex) {
            System.err.println("[ReefClient] Could not save config: " + ex);
        }
    }
}
