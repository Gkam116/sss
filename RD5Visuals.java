package com.rd5.visuals;

import com.rd5.visuals.config.VisualsConfig;
import com.rd5.visuals.hud.HudRenderer;
import com.rd5.visuals.resourcepack.ResourcePackAutoEnabler;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class RD5Visuals implements ClientModInitializer {
    public static final String MOD_ID = "rd5visuals";
    public static VisualsConfig CONFIG;

    @Override
    public void onInitializeClient() {
        CONFIG = VisualsConfig.load();

        // HUD-рендер (FPS, день, координаты, броня, зелья)
        HudRenderCallback.EVENT.register(new HudRenderer());

        // Мини-карта рендерится внутри HudRenderer

        // Авто-включение ресурспака Action & Stuff (Fresh Animations / Actions & Java)
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null && client.world != null && client.currentScreen == null) {
                ResourcePackAutoEnabler.tryEnable(client);
            }
        });
    }
}