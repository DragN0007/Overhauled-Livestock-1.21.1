package com.dragn0007.dragnlivestock.util;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import com.dragn0007.dragnlivestock.entities.util.AbstractOMount;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = LivestockOverhaul.MODID)
public class LONetwork {

    public record HandleHorseSpeedRequest(int speedMod) implements CustomPacketPayload {
        public static final Type<HandleHorseSpeedRequest> TYPE =
                new Type<>(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "horse_speed_request"));

        public static final StreamCodec<ByteBuf, HandleHorseSpeedRequest> STREAM_CODEC =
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

//    public static class PlayEmoteRequest {
//        public final String emoteName;
//        public final String loopType;
//
//        public PlayEmoteRequest(String emoteName, String loopType) {
//            this.emoteName = emoteName;
//            this.loopType = loopType;
//        }
//
//        public static void encode(PlayEmoteRequest msg, FriendlyByteBuf buffer) {
//            buffer.writeUtf(msg.emoteName);
//            buffer.writeUtf(msg.loopType);
//        }
//
//        public static PlayEmoteRequest decode(FriendlyByteBuf buffer) {
//            String emoteName = buffer.readUtf();
//            String loopType = buffer.readUtf();
//            return new PlayEmoteRequest(emoteName, loopType);
//        }
//
//        public static void handle(PlayEmoteRequest msg, Supplier<NetworkEvent.Context> context) {
//            NetworkEvent.Context ctx = context.get();
//            ctx.enqueueWork(() -> {
//                ServerPlayer player = ctx.getSender();
//                if(player != null) {
//                    if(player.getVehicle() instanceof AbstractOMount oHorse) {
//                        int id = oHorse.getId();
//                        INSTANCE.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> oHorse), new PlayEmoteResponse(id, msg.emoteName, msg.loopType));
//                    }
//                }
//            });
//            ctx.setPacketHandled(true);
//        }
//    }
//
//    public static class PlayEmoteResponse {
//        public final int id;
//        public final String emoteName;
//        public final String loopType;
//
//        public PlayEmoteResponse(int id, String emoteName, String loopType) {
//            this.id = id;
//            this.emoteName = emoteName;
//            this.loopType = loopType;
//        }
//
//        public static void encode(PlayEmoteResponse msg, FriendlyByteBuf buffer) {
//            buffer.writeInt(msg.id);
//            buffer.writeUtf(msg.emoteName);
//            buffer.writeUtf(msg.loopType);
//        }
//
//        public static PlayEmoteResponse decode(FriendlyByteBuf buffer) {
//            int id = buffer.readInt();
//            String emoteName = buffer.readUtf();
//            String loopType = buffer.readUtf();
//            return new PlayEmoteResponse(id, emoteName, loopType);
//        }
//
//        public static void handle(PlayEmoteResponse msg, Supplier<NetworkEvent.Context> context) {
//            NetworkEvent.Context ctx = context.get();
//            ctx.enqueueWork(() -> {
//                ClientLevel level = Minecraft.getInstance().level;
//                if(level != null) {
//                    Entity entity = level.getEntity(msg.id);
//                    if(entity instanceof AbstractOMount oHorse) {
//                        oHorse.playEmote(msg.emoteName, msg.loopType);
//                    }
//                }
//            });
//            ctx.setPacketHandled(true);
//        }
//    }
//
//    public static class ToggleTillerPowerRequest {
//        private final int id;
//        public ToggleTillerPowerRequest(int id) {this.id = id;}
//        public static void encode(ToggleTillerPowerRequest msg, FriendlyByteBuf buffer) {buffer.writeInt(msg.id);}
//        public static ToggleTillerPowerRequest decode(FriendlyByteBuf buffer) {return new ToggleTillerPowerRequest(buffer.readInt());}
//        public static void handle(ToggleTillerPowerRequest msg, Supplier<NetworkEvent.Context> context) {
//            ServerPlayer player = context.get().getSender();
//            if(player != null) {
//                if(player.level().getEntity(msg.id) instanceof Plow plow) {plow.cycleMode();}
//                if(player.level().getEntity(msg.id) instanceof Mower mower) {mower.cycleMode();}
//            }
//        }
//    }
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
    }
}
