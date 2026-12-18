package com.example.healthindicator;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class HealthIndicator implements ModInitializer {
    public static final String MOD_ID = "healthindicator";

    /** Entity interaction (attack) range in blocks. Vanilla is 3.0. */
    public static final double ENTITY_RANGE = 4.0;

    @Override
    public void onInitialize() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> applyRange(handler.player));
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> applyRange(newPlayer));
    }

    private static void applyRange(ServerPlayer player) {
        AttributeInstance range = player.getAttribute(Attributes.ENTITY_INTERACTION_RANGE);
        if (range != null) range.setBaseValue(ENTITY_RANGE);
    }
}
