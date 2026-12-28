package com.rd5.visuals.hud;

import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHudLine;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatHud.class)
public class ChatAvatarMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void rd5$renderAvatars(DrawContext context, int currentTick, int mouseX, int mouseY, CallbackInfo ci) {
        // Здесь можно добавить рендер аватарок рядом с сообщениями.
        // Полноценная реализация требует доступа к списку сообщений и рендера скинов.
        // Упрощённо: ничего не делаем, чтобы не ломать чат.
    }
}