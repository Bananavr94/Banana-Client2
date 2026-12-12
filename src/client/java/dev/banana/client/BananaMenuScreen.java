package dev.banana.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class BananaMenuScreen extends Screen {
    private static boolean xrayEnabled;
    private static boolean flyEnabled;
    private static boolean blockFinderEnabled;
    private static boolean instantMineEnabled;

    public BananaMenuScreen() {
        super(Component.literal("Banana Client"));
    }

    @Override
    protected void init() {
        int left = this.width / 2 - 100;
        int top = this.height / 2 - 65;

        addRenderableWidget(Button.builder(toggleText("X-Ray", xrayEnabled), button -> {
            xrayEnabled = !xrayEnabled;
            button.setMessage(toggleText("X-Ray", xrayEnabled));
        }).bounds(left, top, 200, 20).build());

        addRenderableWidget(Button.builder(toggleText("Fly", flyEnabled), button -> {
            flyEnabled = !flyEnabled;
            button.setMessage(toggleText("Fly", flyEnabled));
        }).bounds(left, top + 25, 200, 20).build());

        addRenderableWidget(Button.builder(toggleText("Block Finder", blockFinderEnabled), button -> {
            blockFinderEnabled = !blockFinderEnabled;
            button.setMessage(toggleText("Block Finder", blockFinderEnabled));
        }).bounds(left, top + 50, 200, 20).build());

        addRenderableWidget(Button.builder(toggleText("Instant Mine", instantMineEnabled), button -> {
            instantMineEnabled = !instantMineEnabled;
            button.setMessage(toggleText("Instant Mine", instantMineEnabled));
        }).bounds(left, top + 75, 200, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
                .bounds(left, top + 105, 200, 20).build());
    }

    private static Component toggleText(String name, boolean enabled) {
        return Component.literal(name + ": " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, width / 2, height / 2 - 91, 0xFFFFD21C);
        graphics.drawCenteredString(font,
                Component.literal("Menu only: feature effects are not implemented yet."),
                width / 2, height / 2 + 65, 0xFFFFFFFF);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
