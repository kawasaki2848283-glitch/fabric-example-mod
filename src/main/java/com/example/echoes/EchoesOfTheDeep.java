package com.example.echoes;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;

public class EchoesOfTheDeep implements ModInitializer {
    @Override
    public void onInitialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTicks() % 200 != 0) return;

            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                BlockPos pos = player.getBlockPos();
                int lightLevel = player.getWorld().getLightLevel(pos);

                if (lightLevel <= 4 && pos.getY() < 32 && player.getRandom().nextFloat() < 0.25f) {
                    player.playSoundToPlayer(
                        SoundEvents.ENTITY_WARDEN_HEARTBEAT,
                        SoundCategory.AMBIENT,
                        0.45f,
                        0.8f
                    );
                }
            }
        });
    }
}
