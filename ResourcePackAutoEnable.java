package com.rd5.visuals.resourcepack;

import com.rd5.visuals.RD5Visuals;
import net.minecraft.client.MinecraftClient;

public class ResourcePackAutoEnabler {
    private static boolean tried = false;

    public static void tryEnable(MinecraftClient client) {
        if (tried || !RD5Visuals.CONFIG.autoEnableResourcePack) return;
        tried = true;

        String name = RD5Visuals.CONFIG.resourcePackName;
        // Проверяем, есть ли ресурспак в списке доступных
        client.getResourcePackManager().getProfile(name).ifPresent(profile -> {
            if (!client.options.resourcePacks.contains(name)) {
                client.options.resourcePacks.add(name);
                client.options.write();
                // Перезагрузка ресурсов
                client.reloadResources();
            }
        });
    }
}