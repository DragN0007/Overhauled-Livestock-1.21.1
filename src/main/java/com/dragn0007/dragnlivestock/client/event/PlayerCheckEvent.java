package com.dragn0007.dragnlivestock.client.event;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.List;

//TODO: Remove on full release
@EventBusSubscriber(modid = LivestockOverhaul.MODID, value = Dist.CLIENT)
public class PlayerCheckEvent {
    public static final List<Component> playtesterUUIDs = List.of(
            Component.literal("380df991-f603-344c-a090-369bad2a924a"),
            Component.literal("d8c745cd-5fb1-4eef-8e8d-e2704fc09df6"),
            Component.literal("a0939cd1-21bb-40f2-a6f2-ed873f991da7"),
            Component.literal("9e917517-7adc-42cd-b0bd-afacfb43b743"),
            Component.literal("fa17f5f5-fd40-4873-80ea-4b18a2f8598f"),
            Component.literal("73c10696-87e2-4215-87b0-5c6c6b664579"),
            Component.literal("0a0b5360-cd88-4322-8f98-5f4cfcdde50c"),
            Component.literal("e7ce2e8a-03dc-4df9-915a-aca465214d2c"),
            Component.literal("3ee74d71-3f0f-4268-aa1f-6d5d5679004f")
    );

    @SubscribeEvent
    public static void onServerEntry(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        String uuid = player.getUUID().toString();
        boolean isPlaytester = playtesterUUIDs.stream().map(Component::getString).anyMatch(text -> text.equalsIgnoreCase(uuid));

        if (isPlaytester) {
            System.out.println("Player UUID " + uuid + " is recognized in the playtest group! Connecting to world.");
        } else {
            if (event.getEntity() instanceof ServerPlayer serverPlayer) {
                net.minecraft.network.chat.Component kickError = net.minecraft.network.chat.Component.literal
                        ("Player not recognized as part of testing group. If you are part of the testing group, contact in Discord #playtesters for help. \n" +
                                "Player UUID: " + uuid);
                serverPlayer.connection.disconnect(kickError);
                throw new RuntimeException("Player not recognized as part of testing group. If you are part of the testing group, contact in Discord #playtesters for help. Player UUID: " + uuid);
            }
        }
    }
}