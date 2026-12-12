package dev.banana.client;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class BananaMenuScreen extends Screen {
    public BananaMenuScreen() {
        super(Component.literal("Banana Client"));
    }

    @Override
    protected void init() {
        int left = this.width / 2 - 105;
        int top = this.height / 2 - 85;

        addRenderableWidget(toggle("X-Ray / Ore Finder", BananaFeatures.xrayEnabled,
            value -> BananaFeatures.xrayEnabled = value, left, top));
        addRenderableWidget(toggle("Fly (server permission)", BananaFeatures.flyEnabled,
            value -> BananaFeatures.flyEnabled = value, left, top + 24));
        addRenderableWidget(toggle("Block Finder", BananaFeatures.blockFinderEnabled,
            value -> BananaFeatures.blockFinderEnabled = value, left, top + 48));
        addRenderableWidget(toggle("Instant Mine (permission)", BananaFeatures.instantMineEnabled,
            value -> BananaFeatures.instantMineEnabled = value, left, top + 72));
        addRenderableWidget(toggle("Player Radar", BananaFeatures.playerRadarEnabled,
            value -> BananaFeatures.playerRadarEnabled = value, left, top + 96));
        addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
            .bounds(left, top + 126, 210, 20).build());
    }

    private Button toggle(String name, boolean enabled, java.util.function.Consumer<Boolean> setter,
                          int x, int y) {
        return Button.builder(toggleText(name, enabled), button -> {
            boolean next = !enabled;
            setter.accept(next);
            button.setMessage(toggleText(name, next));
        }).bounds(x, y, 210, 20).build();
    }

    private static Component toggleText(String name, boolean enabled) {
        return Component.literal(name + ": " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}