package dev.banana.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BananaClient implements ClientModInitializer {
    public static final String MOD_ID = "banana_client";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static boolean wasShiftDown;

    @Override
    public void onInitializeClient() {
        BananaFeatures.registerHud();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            BananaFeatures.tick(client);
            boolean shiftDown = client.options.keyShift.isDown();
            if (shiftDown && !wasShiftDown && client.gui.screen() == null) {
                client.gui.setScreen(new BananaMenuScreen());
            }
            wasShiftDown = shiftDown;
        });
        LOGGER.info("Banana Client loaded. Press Left Shift to open the menu.");
    }
}