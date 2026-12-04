package com.dragn0007.dragnlivestock.client.event;

//TODO: Remove on full release
//@EventBusSubscriber(modid = LivestockOverhaul.MODID, value = Dist.CLIENT)
//public class PlayerCheckEvent {
//    public static final List<Component> playtesterUUIDs = List.of(
//            Component.literal("380df991-f603-344c-a090-369bad2a924a"),
//            Component.literal("d8c745cd-5fb1-4eef-8e8d-e2704fc09df6"),
//            Component.literal("a0939cd1-21bb-40f2-a6f2-ed873f991da7")
//    );
//
//    @SubscribeEvent
//    public static void onServerEntry(PlayerEvent.PlayerLoggedInEvent event) {
//        ServerData server = Minecraft.getInstance().getCurrentServer();
//        Player player = event.getEntity();
//        String uuid = player.getUUID().toString();
//        boolean isPlaytester = playtesterUUIDs.stream().map(Component::getString).anyMatch(text -> text.equalsIgnoreCase(uuid));
//
//        if (server != null && isPlaytester) {
//            System.out.println("Player UUID " + uuid + " is recognized in the playtest group! Connecting to world.");
//        } else {
//            if (event.getEntity() instanceof ServerPlayer serverPlayer) {
//                net.minecraft.network.chat.Component kickError = net.minecraft.network.chat.Component.literal
//                        ("Player not recognized as part of testing group. If you are part of the testing group, contact in Discord #playtesters for help. \n" +
//                                "Player UUID: " + uuid);
//                serverPlayer.connection.disconnect(kickError);
//                throw new RuntimeException("Player not recognized as part of testing group. If you are part of the testing group, contact in Discord #playtesters for help.");
//            }
//        }
//    }
//}