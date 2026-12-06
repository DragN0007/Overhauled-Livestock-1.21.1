package com.dragn0007.dragnlivestock;

import com.dragn0007.dragnlivestock.blocks.LOBlockEntities;
import com.dragn0007.dragnlivestock.blocks.LOBlocks;
import com.dragn0007.dragnlivestock.common.event.NeoForgeEvent;
import com.dragn0007.dragnlivestock.common.gui.LOMenuTypes;
import com.dragn0007.dragnlivestock.datagen.conditions.BlanketConfigCondition;
import com.dragn0007.dragnlivestock.datagen.conditions.HolidayConfigCondition;
import com.dragn0007.dragnlivestock.datagen.conditions.LOMAConfigCondition;
import com.dragn0007.dragnlivestock.datagen.conditions.TFCCondition;
import com.dragn0007.dragnlivestock.entities.EntityTypes;
import com.dragn0007.dragnlivestock.items.LOItemGroup;
import com.dragn0007.dragnlivestock.items.LOItems;
import com.dragn0007.dragnlivestock.util.LODataComponents;
import com.dragn0007.dragnlivestock.util.LivestockOverhaulClientConfig;
import com.dragn0007.dragnlivestock.util.LivestockOverhaulCommonConfig;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.slf4j.Logger;

import java.time.LocalDate;
import java.time.Month;
import java.util.function.Supplier;

@Mod(LivestockOverhaul.MODID)
public class LivestockOverhaul {
    public static final String MODID = "dragnlivestock";
    public static final Logger LOGGER = LogUtils.getLogger();

    public LivestockOverhaul(IEventBus eventBus, ModContainer modContainer) {
        LOItems.register(eventBus);
        LOItemGroup.register(eventBus);
        LOBlocks.register(eventBus);
        LOBlockEntities.register(eventBus);
        EntityTypes.ENTITY_TYPES.register(eventBus);
        LOMenuTypes.register(eventBus);
        LOSoundEvents.register(eventBus);
        LODataComponents.register(eventBus);
        NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerLoggedInEvent warn) -> warn(warn.getEntity()));
        NeoForge.EVENT_BUS.addListener(NeoForgeEvent::onUseMountRegistry);
        NeoForge.EVENT_BUS.addListener(NeoForgeEvent::onUseMagnifyingGlass);
        CONDITION_CODECS.register(eventBus);

        modContainer.registerConfig(ModConfig.Type.CLIENT, LivestockOverhaulClientConfig.SPEC, "livestock-overhaul-client.toml");
        modContainer.registerConfig(ModConfig.Type.COMMON, LivestockOverhaulCommonConfig.SPEC, "livestock-overhaul-common.toml");
//        NeoForge.EVENT_BUS.register(this); //register this if adding a @SubscribeEvent

        LOGGER.info("Registered Livestock Overhaul.");
        LOGGER.info("Do not remove this mod without running the Failsafe Config!");
    }

    public static final DeferredRegister<MapCodec<? extends ICondition>> CONDITION_CODECS = DeferredRegister.create(NeoForgeRegistries.Keys.CONDITION_CODECS, MODID);
    public static final Supplier<MapCodec<BlanketConfigCondition>> BLANKETS_ENABLED = CONDITION_CODECS.register("blankets_enabled", () -> BlanketConfigCondition.CODEC);
    public static final Supplier<MapCodec<HolidayConfigCondition>> HOLIDAY_ENABLED = CONDITION_CODECS.register("holiday_enabled", () -> HolidayConfigCondition.CODEC);
    public static final Supplier<MapCodec<LOMAConfigCondition>> LOMA_ENABLED = CONDITION_CODECS.register("loma_enabled", () -> LOMAConfigCondition.CODEC);
    public static final Supplier<MapCodec<TFCCondition>> TFC_ENABLED = CONDITION_CODECS.register("tfc_enabled", () -> TFCCondition.CODEC);

    public static void warn(Player entity){
        LocalDate date = LocalDate.now();
        Month month = date.getMonth();
        int day = date.getDayOfMonth();

        if ((month == Month.OCTOBER && (day == 31)) || (month == Month.NOVEMBER && (day == 1 || day == 2))) {
            entity.displayClientMessage(Component.empty().append
                    (Component.literal("[DragN's Livestock Overhaul!] Spooky souls fill the air, defeat the Headless Horseman to make your horse his steed's heir...")
                            .withStyle(ChatFormatting.DARK_RED)), false);
        }

        if (LivestockOverhaulCommonConfig.DEBUG_LOGS.get()) {
            entity.displayClientMessage(Component.empty().append
                    (Component.literal(
                                    "[DragN's Livestock Overhaul!] Debug Logs are turned on! You can disable this message by switching Debug Logs to False in the livestock-overhaul-common.toml." +
                                            "\nChecking for compatible mods...")
                            .withStyle(ChatFormatting.GOLD)), false);

            if (ModList.get().isLoaded("deadlydinos") || ModList.get().isLoaded("medievalembroidery") ||
                    ModList.get().isLoaded("tfc") || ModList.get().isLoaded("jade")) {
                if (ModList.get().isLoaded("deadlydinos")) {
                    entity.displayClientMessage(Component.empty().append
                            (Component.literal(
                                            "[DragN's Livestock Overhaul!] Found DragN's Deadly Dinos!")
                                    .withStyle(ChatFormatting.AQUA)), false);
                }

                if (ModList.get().isLoaded("medievalembroidery")) {
                    entity.displayClientMessage(Component.empty().append
                            (Component.literal(
                                            "[DragN's Livestock Overhaul!] Found Medieval Embroidery!")
                                    .withStyle(ChatFormatting.AQUA)), false);
                }

                if (ModList.get().isLoaded("tfc")) {
                    entity.displayClientMessage(Component.empty().append
                            (Component.literal(
                                            "[DragN's Livestock Overhaul!] Found TerraFirmaCraft!")
                                    .withStyle(ChatFormatting.AQUA)), false);
                }

                if (ModList.get().isLoaded("jade")) {
                    entity.displayClientMessage(Component.empty().append
                            (Component.literal(
                                            "[DragN's Livestock Overhaul!] Found Jade!")
                                    .withStyle(ChatFormatting.AQUA)), false);
                }

                entity.displayClientMessage(Component.empty().append
                        (Component.literal(
                                        "Found directly-compatible mods!")
                                .withStyle(ChatFormatting.GOLD)), false);
            } else {
                entity.displayClientMessage(Component.empty().append
                        (Component.literal(
                                        "Found no directly-compatible mods.")
                                .withStyle(ChatFormatting.GOLD)), false);
            }
        }
    }

    public static ResourceLocation id(String path) {return ResourceLocation.fromNamespaceAndPath(MODID, path);}
}