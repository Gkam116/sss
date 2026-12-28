package com.rd5.visuals.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class VisualsConfig {
    // HUD
    public boolean fpsCounter = true;
    public boolean dayCounter = true;
    public boolean coords = true;
    public boolean armorDisplay = true;
    public boolean potionTimer = true;
    public boolean minimap = false;
    public boolean chatAvatars = true;

    // Оптимизация (через options.txt / Mixin)
    public boolean noClouds = false;
    public boolean noShadows = false;
    public boolean fastGraphics = false;
    public boolean lowRenderDistance = false;

    // Ресурспак для Action & Stuff
    public String resourcePackName = "FreshAnimations";
    public boolean autoEnableResourcePack = true;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static VisualsConfig load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve("rd5visuals.json");
        if (Files.exists(path)) {
            try {
                return GSON.fromJson(Files.readString(path), VisualsConfig.class);
            } catch (IOException ignored) {}
        }
        return new VisualsConfig();
    }

    public void save() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve("rd5visuals.json");
        try {
            Files.writeString(path, GSON.toJson(this));
        } catch (IOException ignored) {}
    }
}