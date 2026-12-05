package com.dragn0007.dragnlivestock.util;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class LOTags {

    public static class Items {
        public static final TagKey<Item> O_BEE_EATS = tag("o_bee_eats");
        public static final TagKey<Item> O_CAMEL_EATS = tag("o_camel_eats");
        public static final TagKey<Item> CARIBOU_EATS = tag("caribou_eats");
        public static final TagKey<Item> O_CHICKEN_EATS = tag("o_chicken_eats");
        public static final TagKey<Item> O_COW_EATS = tag("o_cow_eats");
        public static final TagKey<Item> O_FROG_EATS = tag("o_frog_eats");
        public static final TagKey<Item> O_GOAT_EATS = tag("o_goat_eats");
        public static final TagKey<Item> O_HORSE_EATS = tag("o_horse_eats");
        public static final TagKey<Item> O_LLAMA_EATS = tag("o_llama_eats");
        public static final TagKey<Item> O_PIG_EATS = tag("o_pig_eats");
        public static final TagKey<Item> O_RABBIT_EATS = tag("o_rabbit_eats");
        public static final TagKey<Item> O_SHEEP_EATS = tag("o_sheep_eats");
        public static final TagKey<Item> FARM_GOAT_EATS = tag("farm_goat_eats");
        public static final TagKey<Item> GRUB_EATS = tag("grub_eats");

        public static final TagKey<Item> RAW_CHICKEN = cTag("raw_chicken");
        public static final TagKey<Item> RAW_PORK = cTag("raw_pork");
        public static final TagKey<Item> RAW_MUTTON = cTag("raw_mutton");
        public static final TagKey<Item> RAW_BEEF = cTag("raw_beef");
        public static final TagKey<Item> RAW_RABBIT = cTag("raw_rabbit");
        public static final TagKey<Item> COOKED_CHICKEN = cTag("cooked_chicken");
        public static final TagKey<Item> COOKED_PORK = cTag("cooked_pork");
        public static final TagKey<Item> COOKED_MUTTON = cTag("cooked_mutton");
        public static final TagKey<Item> COOKED_BEEF = cTag("cooked_beef");
        public static final TagKey<Item> COOKED_RABBIT = cTag("cooked_rabbit");

        public static final TagKey<Item> RAW_HORSE = cTag("raw_horse");
        public static final TagKey<Item> RAW_LLAMA = cTag("raw_llama");
        public static final TagKey<Item> RAW_UNICORN = cTag("raw_unicorn");
        public static final TagKey<Item> COOKED_HORSE = cTag("cooked_horse");
        public static final TagKey<Item> COOKED_LLAMA = cTag("cooked_llama");
        public static final TagKey<Item> COOKED_UNICORN = cTag("cooked_unicorn");

        public static final TagKey<Item> MAKES_BEEF_JERKY = tag("makes_beef_jerky");
        public static final TagKey<Item> MAKES_CHICKEN_JERKY = tag("makes_chicken_jerky");
        public static final TagKey<Item> MAKES_PORK_JERKY = tag("makes_pork_jerky");
        public static final TagKey<Item> MAKES_MUTTON_JERKY = tag("makes_mutton_jerky");
        public static final TagKey<Item> MAKES_FISH_JERKY = tag("makes_fish_jerky");
        public static final TagKey<Item> MAKES_GAME_JERKY = tag("makes_game_jerky");
        public static final TagKey<Item> MAKES_GENERIC_JERKY = tag("makes_generic_jerky");

        public static final TagKey<Item> WOOL_STAPLES = tag("wool_staples");

        public static final TagKey<Item> RAW_MEATS = cTag("cooked_fishes");
        public static final TagKey<Item> COOKED_MEATS = cTag("cooked_meats");

        public static final TagKey<Item> RAW_FISHES = cTag("raw_fishes");
        public static final TagKey<Item> COOKED_FISHES = cTag("cooked_fishes");

        public static final TagKey<Item> ROE = cTag("roe");
        public static final TagKey<Item> CHEESE = cTag("cheese");
        public static final TagKey<Item> MILK = cTag("milk");
        public static final TagKey<Item> EGG = cTag("egg");
        public static final TagKey<Item> VEGETABLES = cTag("vegetables");

        public static final TagKey<Item> SADDLE = tag("saddle");
        public static final TagKey<Item> DECOR_FOR_O_MOUNTS = tag("decor_for_o_mounts");
        public static final TagKey<Item> ARMOR_SLOT_OTHER = tag("armor_slot_other");
        public static final TagKey<Item> CARPET_BLANKETS = tag("carpet_blankets");
        public static final TagKey<Item> MEDIEVAL_BLANKETS = tag("medieval_blankets");
        public static final TagKey<Item> MODERN_BLANKETS = tag("modern_blankets");
        public static final TagKey<Item> RACING_BLANKETS = tag("racing_blankets");
        public static final TagKey<Item> WESTERN_BLANKETS = tag("western_blankets");
        public static final TagKey<Item> CAPARISONS = tag("caparisons");
        public static final TagKey<Item> SPECIAL_BLANKETS = tag("special_blankets");
        public static final TagKey<Item> HAIR_FLOWERS = tag("hair_flowers");
        public static final TagKey<Item> COSMETICS = tag("cosmetics");
        public static final TagKey<Item> DYES = tag("dyes");

        public static final TagKey<Item> LO_ARMORS = tag("lo_armor_do_not_change");
        public static final TagKey<Item> CAMEL_ARMOR = tag("camel_armor");

        public static final TagKey<Item> SHEARS = cTag("shears");
        public static final TagKey<Item> SPINDLE = cTag("spindle");
        public static final TagKey<Item> STRING = cTag("string");
        public static final TagKey<Item> CRAFTING_METALS = tag("crafting_metals");
        public static final TagKey<Item> CRAFTING_METAL_NUGGETS = tag("crafting_metal_nuggets");
        public static final TagKey<Item> GOLD_METALS = tag("gold_metals");
        public static final TagKey<Item> GOLD_METAL_NUGGETS = tag("gold_metal_nuggets");

        public static final TagKey<Item> HAM_KNIVES = cTag("ham_knives");
        public static final TagKey<Item> OIL_KNIVES = cTag("oil_knives");

        public static TagKey<Item> cTag(String name) {return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", name));}
        public static TagKey<Item> tag (String name) {return ItemTags.create(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, name));}
    }

    public static class Entity_Types {
        public static final TagKey<EntityType<?>> O_ANIMALS = tag("o_animals");
        public static final TagKey<EntityType<?>> SMALL_O_ANIMALS = tag("small_o_animals");
        public static final TagKey<EntityType<?>> HORSES = cTag("horses");
        public static final TagKey<EntityType<?>> WOLVES = cTag("wolves");
        public static final TagKey<EntityType<?>> FOXES = cTag("foxes");
        public static final TagKey<EntityType<?>> CATS = cTag("cats");
        public static final TagKey<EntityType<?>> DOGS = cTag("dogs");
        public static final TagKey<EntityType<?>> DRAUGHT_ANIMALS = tag("draught_animals");
        public static final TagKey<EntityType<?>> LARGE_DRAUGHT_ANIMALS = tag("large_draught_animals");
        public static final TagKey<EntityType<?>> MEDIUM_DRAUGHT_ANIMALS = tag("medium_draught_animals");
        public static final TagKey<EntityType<?>> MEDIUM_PLUS_DRAUGHT_ANIMALS = tag("medium_plus_draught_animals");
        public static final TagKey<EntityType<?>> SMALL_DRAUGHT_ANIMALS = tag("small_draught_animals");
        public static final TagKey<EntityType<?>> CANNOT_MOUNT_WAGON = tag("cannot_mount_wagon");
        public static final TagKey<EntityType<?>> ROOSTERS_FEND = cTag("roosters_fend");
        public static final TagKey<EntityType<?>> HUNTING_DOGS = cTag("hunting_dogs"); //this is just to appease Permafrost

        public static final TagKey<EntityType<?>> LUMBER_WAGON = tag("lumber_wagon");
        public static final TagKey<EntityType<?>> MINING_CART = tag("mining_cart");

        public static TagKey<EntityType<?>> cTag(String name) {return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("c", name));}
        public static TagKey<EntityType<?>> tag(String name) {return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, name));}
    }

    public static class Blocks {
        public static final TagKey<Block> GRASS_BLOCKS = cTag("grass_blocks");
        public static final TagKey<Block> FOLIAGE = cTag("foliage");
        public static final TagKey<Block> TWIGS = cTag("twigs");
        public static final TagKey<Block> LOOSE_ROCKS = cTag("loose_rocks");
        public static final TagKey<Block> SAND = cTag("sand");
        public static final TagKey<Block> DIRT = cTag("dirt");
        public static final TagKey<Block> RABBIT_HUTCHES = cTag("rabbit_hutches");

        public static TagKey<Block> cTag(String name) {return BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", name));}
    }

}
