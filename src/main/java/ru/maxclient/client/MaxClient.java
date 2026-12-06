package ru.maxclient.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class MaxClient implements ClientModInitializer {
    private static final Identifier HUD_ID = Identifier.of("maxclient", "main_hud");

    @Override
    public void onInitializeClient() {
        HudElementRegistry.addLast(HUD_ID, (context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.options.hudHidden) {
                return;
            }

            context.drawText(client.textRenderer, Text.literal("MaxClient | 1.21.11"), 8, 8, 0xFFFFFF, true);
            context.drawText(client.textRenderer, Text.literal("HUD active"), 8, 20, 0x55FF55, true);
        });
    }
}
