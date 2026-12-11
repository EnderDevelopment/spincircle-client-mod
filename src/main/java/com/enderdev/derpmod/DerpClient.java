package com.enderdev.derpmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class DerpClient implements ModInitializer {

    private static KeyMapping openSettingsKey;

    @Override
    public void onInitialize() {
        // Registers key binding used to open the settings menu; default is unassigned behavior via B.
        openSettingsKey = new KeyMapping(
                "key.derpmod.openSettings",
                GLFW.GLFW_KEY_B,
                KeyMapping.Category.MISC
        );
        KeyBindingHelper.registerKeyBinding(openSettingsKey);

        // Advance the spin once per client tick.
        ClientTickEvents.END_CLIENT_TICK.register(client -> DerpState.tick());

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openSettingsKey.consumeClick()) {
                Minecraft mc = Minecraft.getInstance();
                if (mc.player != null && mc.screen == null) {
                    mc.setScreen(new DerpSettingsScreen(null));
                }
            }
        });
    }
}
