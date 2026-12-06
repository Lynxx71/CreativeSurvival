package ru.creative_survival;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class CreativeSurvivalClient implements ClientModInitializer {
    private static boolean enabled = false;

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (!(screen instanceof GameMenuScreen)) return;

            int width = 150;
            int x = scaledWidth - width - 8;
            int y = 8;

            ButtonWidget toggle = ButtonWidget.builder(toggleText(), button -> {
                enabled = !enabled;
                button.setMessage(toggleText());
                if (client.player != null) {
                    client.player.sendMessage(Text.literal(
                            enabled
                                    ? "Creative Survival: ВКЛ (пока только переключатель интерфейса)"
                                    : "Creative Survival: ВЫКЛ"
                    ), true);
                }
            }).dimensions(x, y, width, 20).build();

            Screens.getButtons(screen).add(toggle);
        });
    }

    private static Text toggleText() {
        return Text.literal("Creative Survival: " + (enabled ? "ВКЛ" : "ВЫКЛ"));
    }
}
