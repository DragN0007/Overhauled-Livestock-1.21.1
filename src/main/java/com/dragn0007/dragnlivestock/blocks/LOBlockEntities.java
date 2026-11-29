package com.dragn0007.dragnlivestock.blocks;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import com.dragn0007.dragnlivestock.blocks.custom.AnimalCrateBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class LOBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, LivestockOverhaul.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AnimalCrateBlockEntity>> ANIMAL_CRATE =
            BLOCK_ENTITIES.register("animal_crate_entity", () ->
                    BlockEntityType.Builder.of(AnimalCrateBlockEntity::new, LOBlocks.ANIMAL_CRATE.get()).build(null));

    public static void register(IEventBus eventBus) {BLOCK_ENTITIES.register(eventBus);}
}