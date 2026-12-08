package com.dragn0007.dragnlivestock.util;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.UnaryOperator;

public class LODataComponents {
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENT_TYPES = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, LivestockOverhaul.MODID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<CompoundTag>> ANIMAL =
            register("animal", builder -> builder.persistent(CompoundTag.CODEC));
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<ResourceLocation>> ENTITY_TYPE =
            register("entity_type", builder -> builder.persistent(ResourceLocation.CODEC));
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> WOOD_TYPE =
            register("wood_type", builder -> builder.persistent(ExtraCodecs.NON_NEGATIVE_INT));
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<String>> MOUNT_NAME =
            register("mount_name", builder -> builder.persistent(ExtraCodecs.NON_EMPTY_STRING));
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<String>> MOUNT_UUID =
            register("mount_uuid", builder -> builder.persistent(ExtraCodecs.NON_EMPTY_STRING));
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<String>> OWNER_NAME =
            register("owner_name", builder -> builder.persistent(ExtraCodecs.NON_EMPTY_STRING));
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<String>> OWNER_UUID =
            register("owner_uuid", builder -> builder.persistent(ExtraCodecs.NON_EMPTY_STRING));

    private static <T> DeferredHolder<DataComponentType<?>, DataComponentType<T>> register(String name, UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        return DATA_COMPONENT_TYPES.register(name, () -> builderOperator.apply(DataComponentType.builder()).build());
    }

    public static void register(IEventBus eventBus) {DATA_COMPONENT_TYPES.register(eventBus);}
}