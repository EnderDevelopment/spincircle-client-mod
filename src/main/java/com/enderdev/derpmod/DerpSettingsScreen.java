package com.enderdev.derpmod;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Settings menu for the derp spin effect. The only input is the speed cycle button.
 * Opened via the mod key binding (default B).
 */
public class DerpSettingsScreen extends Screen {

    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 20;

    private final Screen parent;

    public DerpSettingsScreen(Screen parent) {
        super(Component.translatable("derpmod.settings.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        CycleButton<DerpState.Speed> speedButton = CycleButton.<DerpState.Speed>builder(
                        (java.util.function.Function<DerpState.Speed, Component>) (DerpState.Speed speed) -> Component.literal("Speed: " + speed.label()),
                        () -> DerpState.speed())
                .withValues(DerpState.Speed.values())
                .displayOnlyValue()
                .create(
                        this.width / 2 - BUTTON_WIDTH / 2,
                        this.height / 2 - BUTTON_HEIGHT / 2,
                        BUTTON_WIDTH,
                        BUTTON_HEIGHT,
                        Component.translatable("derpmod.settings.speed"),
                        (button, newValue) -> DerpState.setSpeed(newValue)
                );
        this.addRenderableWidget(speedButton);
    }

    @Override
    public void onClose() {
        if (this.minecraft != null) {
            this.minecraft.setScreen(this.parent);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
