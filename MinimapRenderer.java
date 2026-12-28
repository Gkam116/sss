package com.rd5.visuals.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class MinimapRenderer {
    public static void render(DrawContext context, MinecraftClient client) {
        int size = 80;
        int x = client.getWindow().getScaledWidth() - size - 10;
        int y = 10;

        // фон
        context.fill(x - 2, y - 2, x + size + 2, y + size + 2, 0x80000000);
        context.fill(x, y, x + size, y + size, 0x40000000);

        // Упрощённая миникарта: просто точка игрока в центре
        // (полноценная миникарта требует рендера чанков — сложно для одного файла)
        int centerX = x + size / 2;
        int centerY = y + size / 2;
        context.fill(centerX - 2, centerY - 2, centerX + 2, centerY + 2, 0xFFFF0000);

        // Подпись
        context.drawText(client.textRenderer, "N", centerX - 3, y + 2, 0xFFFFFF, false);
    }
}