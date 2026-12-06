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

            // Draw even on the title screen and when the vanilla HUD is hidden,
            // so the user can confirm that the mod is loaded.
            context.drawText(client.textRenderer, Text.literal("MaxClient | 1.21.11"), 12, 12, 0xFFFFFF, true);
            context.drawText(client.textRenderer, Text.literal("HUD active"), 12, 26, 0x55FF55, true);
        });
    }
}
