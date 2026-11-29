package com.dragn0007.dragnlivestock.util;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import com.dragn0007.dragnlivestock.entities.util.AbstractOMount;
import com.dragn0007.dragnlivestock.entities.wagon.Mower;
import com.dragn0007.dragnlivestock.entities.wagon.Plow;
import com.dragn0007.dragnlivestock.entities.wagon.base.AbstractGeckolibVehicle;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = LivestockOverhaul.MODID)
public class LONetwork {

    public record HandleHorseSpeedRequest(int speedMod) implements CustomPacketPayload {
        public static final Type<HandleHorseSpeedRequest> TYPE =
                new Type<>(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "horse_speed_request"));

        public static final StreamCodec<RegistryFriendlyByteBuf, HandleHorseSpeedRequest> STREAM_CODEC =
                StreamCodec.composite(ByteBufCodecs.INT, HandleHorseSpeedRequest::speedMod, HandleHorseSpeedRequest::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {return TYPE;}

        public static void handle(final HandleHorseSpeedRequest payload, final IPayloadContext context) {
            if (context.player() instanceof ServerPlayer player) {
                if (player.getVehicle() instanceof AbstractOMount oHorse) {
                    oHorse.handleSpeedRequest(payload.speedMod());
                }
            }
        }
    }

    public record PlayEmoteRequest(String emoteName, String loopType) implements CustomPacketPayload {
        public static final Type<PlayEmoteRequest> TYPE =
                new Type<>(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "horse_emote_request"));

        public static final StreamCodec<RegistryFriendlyByteBuf, PlayEmoteRequest> STREAM_CODEC =
                StreamCodec.of((buf, msg) -> {
                    buf.writeUtf(msg.emoteName);
                    buf.writeUtf(msg.loopType);
                    }, buf -> new PlayEmoteRequest(buf.readUtf(), buf.readUtf()));

        @Override
        public Type<? extends CustomPacketPayload> type() {return TYPE;}

        public static void handle(final PlayEmoteRequest payload, final IPayloadContext context) {
            if (context.player() instanceof ServerPlayer player) {
                if (player.getVehicle() instanceof AbstractOMount oHorse) {
                    PacketDistributor.sendToServer(new LONetwork.PlayEmoteResponse(payload.emoteName, payload.loopType));
                }
            }
        }
    }

    public record PlayEmoteResponse(String emoteName, String loopType) implements CustomPacketPayload {
        public static final Type<PlayEmoteResponse> TYPE =
                new Type<>(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "horse_emote_response"));

        public static final StreamCodec<RegistryFriendlyByteBuf, PlayEmoteResponse> STREAM_CODEC =
                StreamCodec.of((buf, msg) -> {
                            buf.writeUtf(msg.emoteName);
                            buf.writeUtf(msg.loopType);
                        }, buf -> new PlayEmoteResponse(buf.readUtf(), buf.readUtf()));

        @Override
        public Type<? extends CustomPacketPayload> type() {return TYPE;}

        public static void handle(final PlayEmoteResponse payload, final IPayloadContext context) {
            if (context.player() instanceof ServerPlayer player) {
                if (player.getVehicle() instanceof AbstractOMount oHorse) {
                    oHorse.playEmote(payload.emoteName, payload.loopType);
                }
            }
        }
    }

    public record ToggleTillerPowerRequest(int id) implements CustomPacketPayload {
        public static final Type<ToggleTillerPowerRequest> TYPE =
                new Type<>(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "toggle_tiller_request"));

        public static final StreamCodec<RegistryFriendlyByteBuf, ToggleTillerPowerRequest> STREAM_CODEC =
                StreamCodec.composite(ByteBufCodecs.INT, ToggleTillerPowerRequest::id, ToggleTillerPowerRequest::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {return TYPE;}

        public static void handle(final ToggleTillerPowerRequest payload, final IPayloadContext context) {
            if (context.player() instanceof ServerPlayer player) {
                if(player != null) {
                    if(player.getVehicle() instanceof Plow plow) {plow.cycleMode();}
                    if(player.getVehicle() instanceof Mower mower) {mower.cycleMode();}
                }
            }
        }
    }

    public record VehicleControlPacket(int id, float forwardImpulse, float leftImpulse) implements CustomPacketPayload {
        public static final Type<VehicleControlPacket> TYPE =
                new Type<>(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "vehicle_control_request"));

        public static final StreamCodec<RegistryFriendlyByteBuf, VehicleControlPacket> STREAM_CODEC =
                StreamCodec.of((buf, msg) -> {
                    buf.writeInt(msg.id);
                    buf.writeFloat(msg.forwardImpulse);
                    buf.writeFloat(msg.leftImpulse);
                }, buf -> new VehicleControlPacket(buf.readInt(), buf.readFloat(), buf.readFloat()));

        @Override
        public Type<? extends CustomPacketPayload> type() {return TYPE;}

        public void handle(final IPayloadContext context) {
            if (context.player().getVehicle() instanceof AbstractGeckolibVehicle vehicle) {
                if (context.player() != vehicle.getControllingPassenger()) return;
                vehicle.setImpulses(Mth.clamp(forwardImpulse, -1, 1), Mth.clamp(leftImpulse, -1, 1));
            }
        }
    }

//
//    public static class ApplyTexture {
//        public final int id;
//        public final ResourceLocation coat;
//
//        public ApplyTexture(int id, ResourceLocation coat) {
//            this.id = id;
//            this.coat = coat;
//        }
//
//        public static void encode(ApplyTexture msg, FriendlyByteBuf buf) {
//            buf.writeInt(msg.id);
//            buf.writeResourceLocation(msg.coat);
//        }
//
//        public static ApplyTexture decode(FriendlyByteBuf buf) {
//            int id = buf.readInt();
//            ResourceLocation coat = buf.readResourceLocation();
//
//            return new ApplyTexture(id, coat);
//        }
//
//        public static void handle(ApplyTexture msg, Supplier<NetworkEvent.Context> contextSupplier) {
//            NetworkEvent.Context ctx = contextSupplier.get();
//            ctx.enqueueWork(() -> {
//                ServerPlayer serverPlayer = ctx.getSender();
//                if(serverPlayer != null) {
//                    Entity entity = serverPlayer.level().getEntity(msg.id);
//                    if(entity instanceof OHorse abstractSteed) {
//                        abstractSteed.setVariantTexture(String.valueOf(msg.coat));
//                    }
//                }
//            });
//            ctx.setPacketHandled(true);
//        }
//    }
//
//    public static class TextureRequest {
//        public final int id;
//        public final String folderName;
//        public final boolean useServerCoats;
//
//        public TextureRequest(int id, String folderName, boolean useServerCoats) {
//            this.id = id;
//            this.folderName = folderName;
//            this.useServerCoats = useServerCoats;
//        }
//
//        public static void encode(TextureRequest msg, FriendlyByteBuf buf) {
//            buf.writeInt(msg.id);
//            buf.writeUtf(msg.folderName);
//            buf.writeBoolean(msg.useServerCoats);
//        }
//
//        public static TextureRequest decode(FriendlyByteBuf buf) {
//            int id = buf.readInt();
//            String folderName = buf.readUtf();
//            boolean useServerCoats = buf.readBoolean();
//
//            return new TextureRequest(id, folderName, useServerCoats);
//        }
//
//        public static void handle(TextureRequest msg, Supplier<NetworkEvent.Context> contextSupplier) {
//            NetworkEvent.Context ctx = contextSupplier.get();
//            ctx.enqueueWork(() -> {
//                LocalPlayer player = Minecraft.getInstance().player;
//                if(player != null) {
//                    ResourceLocation coat = msg.useServerCoats ? LOUtils.getRandomServerCoat(msg.folderName) : LOUtils.getRandomClientCoat(msg.folderName);
//                    INSTANCE.sendToServer(new ApplyTexture(msg.id, coat));
//                }
//            });
//            ctx.setPacketHandled(true);
//        }
//    }

    @SubscribeEvent
    public static void registerPayloads(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(HandleHorseSpeedRequest.TYPE, HandleHorseSpeedRequest.STREAM_CODEC, HandleHorseSpeedRequest::handle);
        registrar.playToServer(PlayEmoteRequest.TYPE, PlayEmoteRequest.STREAM_CODEC, PlayEmoteRequest::handle);
        registrar.playToServer(PlayEmoteResponse.TYPE, PlayEmoteResponse.STREAM_CODEC, PlayEmoteResponse::handle);
        registrar.playToServer(ToggleTillerPowerRequest.TYPE, ToggleTillerPowerRequest.STREAM_CODEC, ToggleTillerPowerRequest::handle);
        registrar.playToServer(VehicleControlPacket.TYPE, VehicleControlPacket.STREAM_CODEC, VehicleControlPacket::handle);
    }
}
