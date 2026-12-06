package ru.maxclient.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class MaxClient implements ClientModInitializer {
    private static final Identifier HUD_ID = Identifier.of("maxclient", "main_hud");
    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.maxclient.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new MaxClientScreen());
                } else if (client.currentScreen instanceof MaxClientScreen) {
                    client.setScreen(null);
                }
            }
        });

        HudElementRegistry.addLast(HUD_ID, (context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            context.drawText(client.textRenderer, Text.literal("MaxClient | 1.21.11"), 12, 12, 0xFFFFFF, true);
            context.drawText(client.textRenderer, Text.literal("Right Shift: menu"), 12, 26, 0x55FF55, true);
        });
    }

    private static final class MaxClientScreen extends Screen {
        private MaxClientScreen() {
            super(Text.literal("MaxClient"));
        }

        @Override
        public void render(DrawContext context, int mouseX, int mouseY, float delta) {
            renderBackground(context, mouseX, mouseY, delta);

            int panelWidth = 240;
            int panelHeight = 142;
            int left = (width - panelWidth) / 2;
            int top = (height - panelHeight) / 2;

            context.fill(left, top, left + panelWidth, top + panelHeight, 0xE8101724);
            context.fill(left, top, left + panelWidth, top + 2, 0xFF55D6BE);
            context.drawCenteredTextWithShadow(textRenderer, Text.literal("MAXCLIENT"), width / 2, top + 14, 0xFF55D6BE);
            context.drawTextWithShadow(textRenderer, Text.literal("Minecraft 1.21.11  |  Fabric"), left + 16, top + 42, 0xFFFFFFFF);
            context.drawTextWithShadow(textRenderer, Text.literal("HUD: enabled"), left + 16, top + 62, 0xFF55FF88);
            context.drawTextWithShadow(textRenderer, Text.literal("Client status: loaded"), left + 16, top + 80, 0xFFFFFFFF);
            context.drawTextWithShadow(textRenderer, Text.literal("Press ESC to close"), left + 16, top + 112, 0xFFB8C2D1);

            super.render(context, mouseX, mouseY, delta);
        }
    }
}
