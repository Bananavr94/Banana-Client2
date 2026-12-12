package dev.banana.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BananaClient implements ClientModInitializer {
    public static final String MOD_ID = "banana_client";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static boolean wasSneakDown;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            boolean sneakDown = client.options.sneakKey.isPressed();
            if (sneakDown && !wasSneakDown && client.currentScreen == null) {
                client.setScreen(new BananaMenuScreen());
            }
            wasSneakDown = sneakDown;
        });
        LOGGER.info("Banana Client loaded. Press Left Shift to open the menu.");
    }
}
