package com.rd5.visuals.hud;

import com.rd5.visuals.RD5Visuals;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;

public class HudRenderer implements HudRenderCallback {
    @Override
    public void onHudRender(DrawContext drawContext, float tickDelta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;

        TextRenderer tr = client.textRenderer;
        int x = 10;
        int y = 10;
        int lineHeight = tr.fontHeight + 2;

        if (RD5Visuals.CONFIG.fpsCounter) {
            int fps = client.getCurrentFps();
            drawContext.drawTextWithShadow(tr, "FPS: " + fps, x, y, 0xFFFFFF);
            y += lineHeight;
        }

        if (RD5Visuals.CONFIG.dayCounter) {
            long day = client.world.getTimeOfDay() / 24000L;
            drawContext.drawTextWithShadow(tr, "День: " + day, x, y, 0xFFFFFF);
            y += lineHeight;
        }

        if (RD5Visuals.CONFIG.coords) {
            ClientPlayerEntity p = client.player;
            String coords = String.format("XYZ: %.0f / %.0f / %.0f", p.getX(), p.getY(), p.getZ());
            drawContext.drawTextWithShadow(tr, coords, x, y, 0xFFFFFF);
            y += lineHeight;
        }

        if (RD5Visuals.CONFIG.armorDisplay) {
            int armor = client.player.getArmor();
            drawContext.drawTextWithShadow(tr, "Броня: " + armor, x, y, 0xFFFFFF);
            y += lineHeight;
        }

        if (RD5Visuals.CONFIG.potionTimer) {
            // упрощённо: показываем количество активных эффектов
            int effects = client.player.getStatusEffects().size();
            drawContext.drawTextWithShadow(tr, "Эффекты: " + effects, x, y, 0xFFFFFF);
            y += lineHeight;
        }

        if (RD5Visuals.CONFIG.minimap) {
            MinimapRenderer.render(drawContext, client);
        }
    }
}