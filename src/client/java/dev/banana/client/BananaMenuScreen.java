package dev.banana.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class BananaMenuScreen extends Screen {
    private static boolean xrayEnabled;
    private static boolean flyEnabled;
    private static boolean blockFinderEnabled;
    private static boolean instantMineEnabled;

    public BananaMenuScreen() {
        super(Text.literal("Banana Client"));
    }

    @Override
    protected void init() {
        int left = this.width / 2 - 100;
        int top = this.height / 2 - 65;

        addDrawableChild(ButtonWidget.builder(toggleText("X-Ray", xrayEnabled), button -> {
            xrayEnabled = !xrayEnabled;
            button.setMessage(toggleText("X-Ray", xrayEnabled));
        }).dimensions(left, top, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(toggleText("Fly", flyEnabled), button -> {
            flyEnabled = !flyEnabled;
            button.setMessage(toggleText("Fly", flyEnabled));
        }).dimensions(left, top + 25, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(toggleText("Block Finder", blockFinderEnabled), button -> {
            blockFinderEnabled = !blockFinderEnabled;
            button.setMessage(toggleText("Block Finder", blockFinderEnabled));
        }).dimensions(left, top + 50, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(toggleText("Instant Mine", instantMineEnabled), button -> {
            instantMineEnabled = !instantMineEnabled;
            button.setMessage(toggleText("Instant Mine", instantMineEnabled));
        }).dimensions(left, top + 75, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), button -> close())
                .dimensions(left, top + 105, 200, 20).build());
    }

    private static Text toggleText(String name, boolean enabled) {
        return Text.literal(name + ": " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 91, 0xFFFFD21C);
        context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("Mode switches are UI placeholders; gameplay effects are not implemented yet."),
                width / 2, height / 2 + 65, 0xFFFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
