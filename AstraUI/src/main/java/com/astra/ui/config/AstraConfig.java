package com.astra.ui.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class AstraConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_DIR = FabricLoader.getInstance().getConfigDir().resolve("astraui");
    private static final Path CONFIG_FILE = CONFIG_DIR.resolve("config.json");

    public static Data data = new Data();

    private AstraConfig() {}

    public static void load() {
        try {
            Files.createDirectories(CONFIG_DIR);
            if (Files.exists(CONFIG_FILE)) {
                Data loaded = GSON.fromJson(Files.readString(CONFIG_FILE), Data.class);
                if (loaded != null) data = loaded;
            } else {
                save();
            }
        } catch (Exception exception) {
            System.err.println("[AstraUI] Could not load config: " + exception.getMessage());
            data = new Data();
        }
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG_DIR);
            Files.writeString(CONFIG_FILE, GSON.toJson(data));
        } catch (IOException exception) {
            System.err.println("[AstraUI] Could not save config: " + exception.getMessage());
        }
    }

    public static final class Data {
        public String activeProfile = "Default";
        public float uiScale = 1.0f;
        public float opacity = 1.0f;
        public boolean customHudEnabled = true;
        public boolean customCrosshairEnabled = false;
        public boolean customChatEnabled = false;
        public boolean customInventoryEnabled = false;
        public int accentColor = 0xFF9B72F2;
        public HudElementData health = new HudElementData(10, 10, 1.0f, true);
        public HudElementData armor = new HudElementData(10, 28, 1.0f, true);
        public HudElementData hunger = new HudElementData(10, 46, 1.0f, true);
        public HudElementData experience = new HudElementData(10, 64, 1.0f, true);
    }

    public static final class HudElementData {
        public int x;
        public int y;
        public float scale;
        public boolean visible;

        public HudElementData(int x, int y, float scale, boolean visible) {
            this.x = x;
            this.y = y;
            this.scale = scale;
            this.visible = visible;
        }
    }
}
