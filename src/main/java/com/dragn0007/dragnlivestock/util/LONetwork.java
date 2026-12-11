package com.dragn0007.dragnlivestock.util;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import com.dragn0007.dragnlivestock.entities.horse.OHorse;
import com.dragn0007.dragnlivestock.entities.util.AbstractOMount;
import com.dragn0007.dragnlivestock.entities.wagon.Mower;
import com.dragn0007.dragnlivestock.entities.wagon.Plow;
import com.dragn0007.dragnlivestock.entities.wagon.base.AbstractGeckolibVehicle;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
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

    public record ApplyTexture(int id, ResourceLocation coat, boolean base_coat) implements CustomPacketPayload {
        public static final CustomPacketPayload.Type<ApplyTexture> TYPE = new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "apply_texture"));
        public static final StreamCodec<FriendlyByteBuf, ApplyTexture> STREAM_CODEC = new StreamCodec<>() {
            @Override
            public void encode(FriendlyByteBuf buffer, ApplyTexture value) {
                buffer.writeInt(value.id);
                buffer.writeResourceLocation(value.coat);
                buffer.writeBoolean(value.base_coat);
            }

            @Override
            public ApplyTexture decode(FriendlyByteBuf buffer) {
                int id = buffer.readInt();
                ResourceLocation coat = buffer.readResourceLocation();
                boolean base_coat = buffer.readBoolean();
                return new ApplyTexture(id, coat, base_coat);
            }
        };

        @Override
        public Type<? extends CustomPacketPayload> type() {return TYPE;}

        public static void handle(ApplyTexture msg, IPayloadContext ctx) {
            ctx.enqueueWork(() -> {
                Player player = ctx.player();
                if(player instanceof ServerPlayer) {
                    Entity entity = player.level().getEntity(msg.id);
                    if(entity instanceof OHorse abstractSteed) {
                        if (msg.base_coat) abstractSteed.setVariantTexture(String.valueOf(msg.coat));
                        else abstractSteed.setOverlayVariantTexture(String.valueOf(msg.coat));
                    }
                }
            });
        }
    }

    public record TextureRequest(int id, String folderName, boolean useServerCoats) implements CustomPacketPayload {
        public static final CustomPacketPayload.Type<TextureRequest> TYPE = new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "texture_request"));
        public static final StreamCodec<FriendlyByteBuf, TextureRequest> STREAM_CODEC = new StreamCodec<>() {
            @Override
            public TextureRequest decode(FriendlyByteBuf buffer) {
                int id = buffer.readInt();
                String folderName = buffer.readUtf();
                boolean useServerCoats = buffer.readBoolean();
                return new TextureRequest(id, folderName, useServerCoats);
            }

            @Override
            public void encode(FriendlyByteBuf buffer, TextureRequest value) {
                buffer.writeInt(value.id);
                buffer.writeUtf(value.folderName);
                buffer.writeBoolean(value.useServerCoats);
            }
        };

        @Override
        public Type<? extends CustomPacketPayload> type() {return TYPE;}

        public static void handle(TextureRequest msg, IPayloadContext ctx) {
            ctx.enqueueWork(() -> {
                LocalPlayer player = Minecraft.getInstance().player;
                if(player != null) {
                    ResourceLocation coat = msg.useServerCoats ? LOUtils.getRandomServerCoat(msg.folderName) : LOUtils.getRandomClientCoat(msg.folderName);
                    PacketDistributor.sendToServer(new ApplyTexture(msg.id, coat, msg.folderName.contains("base_colors")));
                }
            });
        }
    }


    @SubscribeEvent
    public static void registerPayloads(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(HandleHorseSpeedRequest.TYPE, HandleHorseSpeedRequest.STREAM_CODEC, HandleHorseSpeedRequest::handle);
        registrar.playToServer(PlayEmoteRequest.TYPE, PlayEmoteRequest.STREAM_CODEC, PlayEmoteRequest::handle);
        registrar.playToServer(PlayEmoteResponse.TYPE, PlayEmoteResponse.STREAM_CODEC, PlayEmoteResponse::handle);
        registrar.playToServer(ToggleTillerPowerRequest.TYPE, ToggleTillerPowerRequest.STREAM_CODEC, ToggleTillerPowerRequest::handle);
        registrar.playToServer(ApplyTexture.TYPE, ApplyTexture.STREAM_CODEC, ApplyTexture::handle);
        registrar.playToServer(TextureRequest.TYPE, TextureRequest.STREAM_CODEC, TextureRequest::handle);
        registrar.playToServer(VehicleControlPacket.TYPE, VehicleControlPacket.STREAM_CODEC, VehicleControlPacket::handle);
    }
}
