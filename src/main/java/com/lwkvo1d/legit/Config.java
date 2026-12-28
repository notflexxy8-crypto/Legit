package com.lwkvo1d.legit;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.loader.api.FabricLoader;

public final class Config {
    public static class Entry {
        boolean enabled = true;
        int x, y;
    }

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("legitclient.json");
    private static Map<String, Entry> entries = new HashMap<>();

    public static Entry get(Module module) {
        return entries.computeIfAbsent(module.name(), key -> {
            Entry e = new Entry();
            e.x = module.defaultX;
            e.y = module.defaultY;
            return e;
        });
    }

    public static void load() {
        if (!Files.exists(FILE)) return;
        try {
            Map<String, Entry> read = GSON.fromJson(Files.readString(FILE),
                    new TypeToken<HashMap<String, Entry>>() {}.getType());
            if (read != null) entries = read;
        } catch (IOException | RuntimeException ex) {
            System.err.println("[Legit Client] Could not read settings: " + ex);
        }
    }

    public static void save() {
        try {
            Files.writeString(FILE, GSON.toJson(entries));
        } catch (IOException ex) {
            System.err.println("[Legit Client] Could not save settings: " + ex);
        }
    }
}
