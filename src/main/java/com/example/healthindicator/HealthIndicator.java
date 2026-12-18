package com.example.healthindicator;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.server.network.ServerPlayerEntity;

public class HealthIndicator implements ModInitializer {
    public static final String MOD_ID = "healthindicator";

    /** Entity interaction (attack) range in blocks. Vanilla is 3.0. */
    public static final double ENTITY_RANGE = 4.0;

    @Override
    public void onInitialize() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> applyRange(handler.player));
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> applyRange(newPlayer));
    }

    private static void applyRange(ServerPlayerEntity player) {
        EntityAttributeInstance entity = player.getAttributeInstance(EntityAttributes.ENTITY_INTERACTION_RANGE);
        if (entity != null) entity.setBaseValue(ENTITY_RANGE);
    }
}
