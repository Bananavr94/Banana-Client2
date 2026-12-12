package dev.banana.client;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public final class BananaFeatures {
    public static boolean xrayEnabled;
    public static boolean flyEnabled;
    public static boolean blockFinderEnabled;
    public static boolean instantMineEnabled;
    public static boolean playerRadarEnabled;

    private static final List<String> ORES = new ArrayList<>();
    private static int scanTicks;

    public static void setPlayerRadarEnabled(boolean enabled) {
        playerRadarEnabled = enabled;
        Minecraft client = Minecraft.getInstance();
        if (client.level != null) {
            for (Player other : client.level.players()) {
                if (other != client.player) other.setGlowingTag(enabled);
            }
        }
    }

    public static void setFlyEnabled(boolean enabled) {
        flyEnabled = enabled;
        Minecraft client = Minecraft.getInstance();
        if (client.player != null && client.player.getAbilities().mayfly) {
            client.player.getAbilities().flying = enabled;
        }
    }

    private BananaFeatures() {}

    public static void registerHud() {
        HudElementRegistry.addLast(
            Identifier.fromNamespaceAndPath(BananaClient.MOD_ID, "overlay"),
            (graphics, deltaTracker) -> {
                Minecraft client = Minecraft.getInstance();
                if (client.player == null || client.level == null) return;

                int y = 8;
                if (playerRadarEnabled) {
                    graphics.text(client.font, Component.literal("Banana Radar"), 8, y, 0xFFFF55);
                    y += 12;
                    int shown = 0;
                    for (Player other : client.level.players()) {
                        if (other == client.player || shown >= 8) continue;
                        int distance = (int) client.player.distanceTo(other);
                        String line = other.getName().getString() + "  " + distance + "m  "
                            + other.blockPosition().getX() + ", "
                            + other.blockPosition().getY() + ", "
                            + other.blockPosition().getZ();
                        graphics.text(client.font, Component.literal(line), 8, y, 0xFFFFFF);
                        y += 11;
                        shown++;
                    }
                    if (shown == 0) {
                        graphics.text(client.font, Component.literal("No other players in view"), 8, y, 0xAAAAAA);
                        y += 11;
                    }
                }

                if (xrayEnabled || blockFinderEnabled) {
                    graphics.text(client.font, Component.literal(xrayEnabled ? "Ore Finder" : "Block Finder"), 8, y, 0x55FF55);
                    y += 12;
                    for (String ore : ORES) {
                        graphics.text(client.font, Component.literal(ore), 8, y, 0xFFFFFF);
                        y += 11;
                    }
                    if (ORES.isEmpty()) {
                        graphics.text(client.font, Component.literal("No target blocks nearby"), 8, y, 0xAAAAAA);
                    }
                }
            }
        );
    }

    public static void tick(Minecraft client) {
        if (client.player == null || client.level == null) {
            ORES.clear();
            return;
        }

        for (Player other : client.level.players()) {
            if (other != client.player) other.setGlowingTag(playerRadarEnabled);
        }
        if (++scanTicks < 10) return;
        scanTicks = 0;
        ORES.clear();
        if (!xrayEnabled && !blockFinderEnabled) return;

        BlockPos origin = client.player.blockPosition();
        int radius = 12;
        for (int x = -radius; x <= radius && ORES.size() < 6; x++) {
            for (int y = -radius; y <= radius && ORES.size() < 6; y++) {
                for (int z = -radius; z <= radius && ORES.size() < 6; z++) {
                    BlockPos pos = origin.offset(x, y, z);
                    if (!client.level.hasChunkAt(pos)) continue;
                    BlockState state = client.level.getBlockState(pos);
                    if (isOre(state)) {
                        String name = BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath()
                            .replace('_', ' ');
                        ORES.add(name + " @ " + pos.getX() + ", " + pos.getY() + ", " + pos.getZ());
                    }
                }
            }
        }
    }

    private static boolean isOre(BlockState state) {
        return state.is(Blocks.COAL_ORE) || state.is(Blocks.DEEPSLATE_COAL_ORE)
            || state.is(Blocks.IRON_ORE) || state.is(Blocks.DEEPSLATE_IRON_ORE)
            || state.is(Blocks.COPPER_ORE) || state.is(Blocks.DEEPSLATE_COPPER_ORE)
            || state.is(Blocks.GOLD_ORE) || state.is(Blocks.DEEPSLATE_GOLD_ORE)
            || state.is(Blocks.REDSTONE_ORE) || state.is(Blocks.DEEPSLATE_REDSTONE_ORE)
            || state.is(Blocks.LAPIS_ORE) || state.is(Blocks.DEEPSLATE_LAPIS_ORE)
            || state.is(Blocks.DIAMOND_ORE) || state.is(Blocks.DEEPSLATE_DIAMOND_ORE)
            || state.is(Blocks.EMERALD_ORE) || state.is(Blocks.DEEPSLATE_EMERALD_ORE)
            || state.is(Blocks.ANCIENT_DEBRIS);
    }
}