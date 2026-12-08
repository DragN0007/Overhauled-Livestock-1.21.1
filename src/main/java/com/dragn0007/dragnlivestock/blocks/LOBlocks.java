package com.dragn0007.dragnlivestock.blocks;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import com.dragn0007.dragnlivestock.blocks.custom.*;
import com.dragn0007.dragnlivestock.items.LOItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class LOBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(LivestockOverhaul.MODID);

    public static final DeferredBlock<Block> ANIMAL_CRATE = registerBlockWithoutItem("animal_crate", AnimalCrate::new);

    public static final DeferredBlock<Block> RAW_CHEESE = registerBlockWithoutItem("raw_cheese",
            () -> new RawCheese(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).strength(0.2F).pushReaction(PushReaction.DESTROY).noOcclusion().randomTicks()));
    public static final DeferredBlock<Block> CHEESE = registerBlockWithoutItem("cheese", AgedCheese::new);

    public static final DeferredBlock<Block> RAW_SHEEP_CHEESE = registerBlockWithoutItem("raw_sheep_cheese",
            () -> new RawSheepCheese(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).strength(0.2F).pushReaction(PushReaction.DESTROY).noOcclusion().randomTicks()));
    public static final DeferredBlock<Block> SHEEP_CHEESE = registerBlockWithoutItem("sheep_cheese", AgedCheese::new);

    public static final DeferredBlock<Block> RAW_LLAMA_CHEESE = registerBlockWithoutItem("raw_llama_cheese",
            () -> new RawLlamaCheese(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).strength(0.2F).pushReaction(PushReaction.DESTROY).noOcclusion().randomTicks()));
    public static final DeferredBlock<Block> LLAMA_CHEESE = registerBlockWithoutItem("llama_cheese", AgedCheese::new);

    public static final DeferredBlock<Block> RAW_GOAT_CHEESE = registerBlockWithoutItem("raw_goat_cheese",
            () -> new RawGoatCheese(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).strength(0.2F).pushReaction(PushReaction.DESTROY).noOcclusion().randomTicks()));
    public static final DeferredBlock<Block> GOAT_CHEESE = registerBlockWithoutItem("goat_cheese", AgedCheese::new);

    public static final DeferredBlock<Block> RAW_BEEF_JERKY_HANGING = registerBlockWithoutItem("raw_beef_jerky_hanging",
            () -> new RawBeefJerky(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).strength(0.2F).pushReaction(PushReaction.DESTROY).noOcclusion().noCollission().randomTicks()));
    public static final DeferredBlock<Block> BEEF_JERKY_HANGING = registerBlockWithoutItem("beef_jerky_hanging",
            () -> new DriedJerky(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).pushReaction(PushReaction.DESTROY).noOcclusion().noCollission().randomTicks().instabreak()));

    public static final DeferredBlock<Block> RAW_CHICKEN_JERKY_HANGING = registerBlockWithoutItem("raw_chicken_jerky_hanging",
            () -> new RawChickenJerky(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).strength(0.2F).pushReaction(PushReaction.DESTROY).noOcclusion().noCollission().randomTicks()));
    public static final DeferredBlock<Block> CHICKEN_JERKY_HANGING = registerBlockWithoutItem("chicken_jerky_hanging",
            () -> new DriedJerky(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).pushReaction(PushReaction.DESTROY).noOcclusion().noCollission().randomTicks().instabreak()));

    public static final DeferredBlock<Block> RAW_PORK_JERKY_HANGING = registerBlockWithoutItem("raw_pork_jerky_hanging",
            () -> new RawPorkJerky(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).strength(0.2F).pushReaction(PushReaction.DESTROY).noOcclusion().noCollission().randomTicks()));
    public static final DeferredBlock<Block> PORK_JERKY_HANGING = registerBlockWithoutItem("pork_jerky_hanging",
            () -> new DriedJerky(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).pushReaction(PushReaction.DESTROY).noOcclusion().noCollission().randomTicks().instabreak()));

    public static final DeferredBlock<Block> RAW_MUTTON_JERKY_HANGING = registerBlockWithoutItem("raw_mutton_jerky_hanging",
            () -> new RawMuttonJerky(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).strength(0.2F).pushReaction(PushReaction.DESTROY).noOcclusion().noCollission().randomTicks()));
    public static final DeferredBlock<Block> MUTTON_JERKY_HANGING = registerBlockWithoutItem("mutton_jerky_hanging",
            () -> new DriedJerky(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).pushReaction(PushReaction.DESTROY).noOcclusion().noCollission().randomTicks().instabreak()));

    public static final DeferredBlock<Block> RAW_FISH_JERKY_HANGING = registerBlockWithoutItem("raw_fish_jerky_hanging",
            () -> new RawFishJerky(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).strength(0.2F).pushReaction(PushReaction.DESTROY).noOcclusion().noCollission().randomTicks()));
    public static final DeferredBlock<Block> FISH_JERKY_HANGING = registerBlockWithoutItem("fish_jerky_hanging",
            () -> new DriedJerky(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).pushReaction(PushReaction.DESTROY).noOcclusion().noCollission().randomTicks().instabreak()));

    public static final DeferredBlock<Block> RAW_GAME_JERKY_HANGING = registerBlockWithoutItem("raw_game_jerky_hanging",
            () -> new RawGameJerky(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).strength(0.2F).pushReaction(PushReaction.DESTROY).noOcclusion().noCollission().randomTicks()));
    public static final DeferredBlock<Block> GAME_JERKY_HANGING = registerBlockWithoutItem("game_jerky_hanging",
            () -> new DriedJerky(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).pushReaction(PushReaction.DESTROY).noOcclusion().noCollission().randomTicks().instabreak()));

    public static final DeferredBlock<Block> RAW_GENERIC_JERKY_HANGING = registerBlockWithoutItem("raw_generic_jerky_hanging",
            () -> new RawGenericJerky(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).strength(0.2F).pushReaction(PushReaction.DESTROY).noOcclusion().noCollission().randomTicks()));
    public static final DeferredBlock<Block> GENERIC_JERKY_HANGING = registerBlockWithoutItem("generic_jerky_hanging",
            () -> new DriedJerky(BlockBehaviour.Properties.of().sound(SoundType.FUNGUS).pushReaction(PushReaction.DESTROY).noOcclusion().noCollission().randomTicks().instabreak()));

    public static <T extends Block>DeferredBlock<T> registerBlockWithoutItem(String name, Supplier<T> block){
        return BLOCKS.register(name, block);
    }

    public static <T extends Block>DeferredBlock<T> registerBlock(String name, Supplier<T> block){
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }
    public static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        LOItems.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {BLOCKS.register(eventBus);}
}
