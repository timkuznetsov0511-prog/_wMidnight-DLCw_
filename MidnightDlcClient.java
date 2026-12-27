package com.hexobro.midnight;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class MidnightDlcClient implements ClientModInitializer {
    private static KeyBinding openGui;

    @Override
    public void onInitializeClient() {
        openGui = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.midnight_dlc.open_gui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.midnight_dlc"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.wasPressed()) client.setScreen(new MidnightScreen());
        });

        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.options.hudHidden) return;
            context.fill(7, 7, 238, 29, 0xA9100B20);
            context.fill(7, 7, 9, 29, 0xFFB34CFF);
            context.drawText(client.textRenderer, "Midnight DLC  |  FPS: " + client.getCurrentFps(), 15, 11, 0xFFE0B5FF, true);
            context.fill(7, 33, 190, 53, 0xA9100B20);
            context.drawText(client.textRenderer, "XYZ: " + (int)client.player.getX() + " " + (int)client.player.getY() + " " + (int)client.player.getZ(), 13, 39, 0xFFD8C7FF, true);
        });
    }
}
