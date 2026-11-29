package com.dragn0007.dragnlivestock.items;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import com.dragn0007.dragnlivestock.blocks.LOBlocks;
import com.dragn0007.dragnlivestock.entities.EntityTypes;
import com.dragn0007.dragnlivestock.items.custom.*;
import com.dragn0007.dragnlivestock.util.LOArmorMaterials;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.Map;

public class LOItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LivestockOverhaul.MODID);

    //Spawn Eggs
    public static final DeferredItem<SpawnEggItem> O_HORSE_SPAWN_EGG = ITEMS.register("o_horse_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_HORSE_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_COW_SPAWN_EGG = ITEMS.register("o_cow_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_COW_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_CHICKEN_SPAWN_EGG = ITEMS.register("o_chicken_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_CHICKEN_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_SALMON_SPAWN_EGG = ITEMS.register("o_salmon_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_SALMON_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_COD_SPAWN_EGG = ITEMS.register("o_cod_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_COD_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_BEE_SPAWN_EGG = ITEMS.register("o_bee_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_BEE_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_RABBIT_SPAWN_EGG = ITEMS.register("o_rabbit_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_RABBIT_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_SHEEP_SPAWN_EGG = ITEMS.register("o_sheep_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_SHEEP_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_LLAMA_SPAWN_EGG = ITEMS.register("o_llama_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_LLAMA_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_PIG_SPAWN_EGG = ITEMS.register("o_pig_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_PIG_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_DONKEY_SPAWN_EGG = ITEMS.register("o_donkey_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_DONKEY_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_MULE_SPAWN_EGG = ITEMS.register("o_mule_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_MULE_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_MOOSHROOM_SPAWN_EGG = ITEMS.register("o_mooshroom_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_MOOSHROOM_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_CAMEL_SPAWN_EGG = ITEMS.register("o_camel_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_CAMEL_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_GOAT_SPAWN_EGG = ITEMS.register("o_goat_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_GOAT_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> O_FROG_SPAWN_EGG = ITEMS.register("o_frog_spawn_egg", () -> new SpawnEggItem(EntityTypes.O_FROG_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> GRUB_SPAWN_EGG = ITEMS.register("grub_spawn_egg", () -> new SpawnEggItem(EntityTypes.GRUB_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> FARM_GOAT_SPAWN_EGG = ITEMS.register("farm_goat_spawn_egg", () -> new SpawnEggItem(EntityTypes.FARM_GOAT_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> CARIBOU_SPAWN_EGG = ITEMS.register("caribou_spawn_egg", () -> new SpawnEggItem(EntityTypes.CARIBOU_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> UNICORN_SPAWN_EGG = ITEMS.register("unicorn_spawn_egg", () -> new SpawnEggItem(EntityTypes.UNICORN_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));
    public static final DeferredItem<SpawnEggItem> MOOBLOOM_SPAWN_EGG = ITEMS.register("moobloom_spawn_egg", () -> new SpawnEggItem(EntityTypes.MOOBLOOM_ENTITY.get(), 0x00FFFFFF, 0x00FFFFFF, new Item.Properties().stacksTo(64)));

    //Misc
    public static final DeferredItem<Item> GENDER_TEST_STRIP = ITEMS.register("gender_test_strip",
            () -> new GenderTestKit(new Item.Properties().stacksTo(64)));
    public static final DeferredItem<Item> MALE_GENDER_TEST_STRIP = ITEMS.register("male_gender_test_strip",
            () -> new MaleGenderTestKit(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> FEMALE_GENDER_TEST_STRIP = ITEMS.register("female_gender_test_strip",
            () -> new FemaleGenderTestKit(new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> UTILITY_KNIFE = ITEMS.register("utility_knife", UtilityKnifeItem::new);
    public static final DeferredItem<Item> SPINDLE = ITEMS.register("spindle", SpindleItem::new);
    public static final DeferredItem<Item> MOUNT_KEY = ITEMS.register("mount_key", KeyItem::new);
    public static final DeferredItem<Item> MOUNT_REGISTRY = ITEMS.register("mount_registry", MountRegistryItem::new);
    public static final DeferredItem<Item> COAT_OSCILLATOR = ITEMS.register("coat_oscillator", OscillatorItem::new);
    public static final DeferredItem<Item> MARKING_OSCILLATOR = ITEMS.register("marking_oscillator", OscillatorItem::new);
    public static final DeferredItem<Item> BREED_OSCILLATOR = ITEMS.register("breed_oscillator", OscillatorItem::new);
    public static final DeferredItem<Item> VARA = ITEMS.register("vara", VaraItem::new);
    public static final DeferredItem<Item> ANIMAL_CRATE = ITEMS.register("animal_crate", AnimalCrateItem::new);

    public static final DeferredItem<Item> MANE_SCISSORS = ITEMS.register("mane_scissors",
            () -> new HairScissorItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> TAIL_SCISSORS = ITEMS.register("tail_scissors",
            () -> new HairScissorItem(new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> LIGHT_HORSE_ARMOR_SMITHING_TEMPLATE = ITEMS.register("light_horse_armor_smithing_template",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CHAINMAIL_HORSE_ARMOR = ITEMS.register("chainmail_horse_armor",
            () -> new AnimalArmorItem(ArmorMaterials.CHAIN,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> COPPER_HORSE_ARMOR = ITEMS.register("copper_horse_armor",
            () -> new AnimalArmorItem(ArmorMaterials.CHAIN,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> QUARTZ_HORSE_ARMOR = ITEMS.register("quartz_horse_armor",
            () -> new AnimalArmorItem(ArmorMaterials.GOLD,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> EMERALD_HORSE_ARMOR = ITEMS.register("emerald_horse_armor",
            () -> new AnimalArmorItem(ArmorMaterials.DIAMOND,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> NETHERITE_HORSE_ARMOR = ITEMS.register("netherite_horse_armor",
            () -> new AnimalArmorItem(ArmorMaterials.NETHERITE,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> OBSIDIAN_HORSE_ARMOR = ITEMS.register("obsidian_horse_armor",
            () -> new AnimalArmorItem(ArmorMaterials.NETHERITE,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> RIOT_HORSE_ARMOR = ITEMS.register("riot_horse_armor",
            () -> new LightHorseArmorItem(ArmorMaterials.LEATHER,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> MINIMAL_LEATHER_HORSE_ARMOR = ITEMS.register("minimal_leather_horse_armor",
            () -> new LightHorseArmorItem(LOArmorMaterials.LIGHT_LEATHER,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> MINIMAL_COPPER_HORSE_ARMOR = ITEMS.register("minimal_copper_horse_armor",
            () -> new LightHorseArmorItem(LOArmorMaterials.LIGHT_COPPER,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> MINIMAL_IRON_HORSE_ARMOR = ITEMS.register("minimal_iron_horse_armor",
            () -> new LightHorseArmorItem(LOArmorMaterials.LIGHT_IRON,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> MINIMAL_GOLDEN_HORSE_ARMOR = ITEMS.register("minimal_golden_horse_armor",
            () -> new LightHorseArmorItem(LOArmorMaterials.LIGHT_GOLD,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> MINIMAL_QUARTZ_HORSE_ARMOR = ITEMS.register("minimal_quartz_horse_armor",
            () -> new LightHorseArmorItem(LOArmorMaterials.LIGHT_QUARTZ,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> MINIMAL_EMERALD_HORSE_ARMOR = ITEMS.register("minimal_emerald_horse_armor",
            () -> new LightHorseArmorItem(LOArmorMaterials.LIGHT_EMERALD,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> MINIMAL_DIAMOND_HORSE_ARMOR = ITEMS.register("minimal_diamond_horse_armor",
            () -> new LightHorseArmorItem(LOArmorMaterials.LIGHT_DIAMOND,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> MINIMAL_NETHERITE_HORSE_ARMOR = ITEMS.register("minimal_netherite_horse_armor",
            () -> new LightHorseArmorItem(LOArmorMaterials.LIGHT_NETHERITE,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> MINIMAL_OBSIDIAN_HORSE_ARMOR = ITEMS.register("minimal_obsidian_horse_armor",
            () -> new LightHorseArmorItem(LOArmorMaterials.LIGHT_OBSIDIAN,  AnimalArmorItem.BodyType.EQUESTRIAN, false, (new Item.Properties()).stacksTo(1)));

    public static final DeferredItem<Item> BLACK_SADDLE = ITEMS.register("black_saddle",
            () -> new SaddleItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> WHITE_SADDLE = ITEMS.register("white_saddle",
            () -> new SaddleItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> LIGHT_SADDLE = ITEMS.register("light_saddle",
            () -> new SaddleItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> BLACK_LIGHT_SADDLE = ITEMS.register("black_light_saddle",
            () -> new SaddleItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> WHITE_LIGHT_SADDLE = ITEMS.register("white_light_saddle",
            () -> new SaddleItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> HEAVY_SADDLE = ITEMS.register("heavy_saddle",
            () -> new SaddleItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> BLACK_HEAVY_SADDLE = ITEMS.register("black_heavy_saddle",
            () -> new SaddleItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> WHITE_HEAVY_SADDLE = ITEMS.register("white_heavy_saddle",
            () -> new SaddleItem(new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> RODEO_HARNESS = ITEMS.register("rodeo_harness",
            () -> new HarnessItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> WAGON_HARNESS = ITEMS.register("wagon_harness",
            () -> new HarnessItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> BLACK_WAGON_HARNESS = ITEMS.register("black_wagon_harness",
            () -> new HarnessItem(new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> FERTILIZED_EGG = ITEMS.register("fertilized_egg",
            () -> new FertilizedEggItem((new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> FERTILIZED_AMERAUCANA_EGG = ITEMS.register("fertilized_ameraucana_egg",
            () -> new FertilizedEggItem((new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> FERTILIZED_CREAM_LEGBAR_EGG = ITEMS.register("fertilized_cream_legbar_egg",
            () -> new FertilizedEggItem((new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> FERTILIZED_MARANS_EGG = ITEMS.register("fertilized_marans_egg",
            () -> new FertilizedEggItem((new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> FERTILIZED_OLIVE_EGGER_EGG = ITEMS.register("fertilized_olive_egger_egg",
            () -> new FertilizedEggItem((new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> FERTILIZED_SUSSEX_SILKIE_EGG = ITEMS.register("fertilized_sussex_silkie_egg",
            () -> new FertilizedEggItem((new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> FERTILIZED_AYAM_CEMANI_EGG = ITEMS.register("fertilized_ayam_cemani_egg",
            () -> new FertilizedEggItem((new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> FERTILIZED_ORPINGTON_EGG = ITEMS.register("fertilized_orpington_egg",
            () -> new FertilizedEggItem((new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> FERTILIZED_POLISH_EGG = ITEMS.register("fertilized_polish_egg",
            () -> new FertilizedEggItem((new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> FERTILIZED_WYANDOTTE_EGG = ITEMS.register("fertilized_wyandotte_egg",
            () -> new FertilizedEggItem((new Item.Properties()).stacksTo(1)));
    public static final DeferredItem<Item> FERTILIZED_BRAHMA_EGG = ITEMS.register("fertilized_brahma_egg",
            () -> new FertilizedEggItem((new Item.Properties()).stacksTo(1)));

    public static final DeferredItem<Item> EGG = ITEMS.register("egg",
             () -> new Item((new Item.Properties()).stacksTo(64)));
    public static final DeferredItem<Item> AMERAUCANA_EGG = ITEMS.register("ameraucana_egg",
             () -> new Item((new Item.Properties()).stacksTo(64)));
    public static final DeferredItem<Item> CREAM_LEGBAR_EGG = ITEMS.register("cream_legbar_egg",
             () -> new Item((new Item.Properties()).stacksTo(64)));
    public static final DeferredItem<Item> MARANS_EGG = ITEMS.register("marans_egg",
             () -> new Item((new Item.Properties()).stacksTo(64)));
    public static final DeferredItem<Item> OLIVE_EGGER_EGG = ITEMS.register("olive_egger_egg",
             () -> new Item((new Item.Properties()).stacksTo(64)));
    public static final DeferredItem<Item> SUSSEX_SILKIE_EGG = ITEMS.register("sussex_silkie_egg",
             () -> new Item((new Item.Properties()).stacksTo(64)));
    public static final DeferredItem<Item> AYAM_CEMANI_EGG = ITEMS.register("ayam_cemani_egg",
            () -> new Item((new Item.Properties()).stacksTo(64)));
    public static final DeferredItem<Item> ORPINGTON_EGG = ITEMS.register("orpington_egg",
            () -> new Item((new Item.Properties()).stacksTo(64)));
    public static final DeferredItem<Item> POLISH_EGG = ITEMS.register("polish_egg",
            () -> new Item((new Item.Properties()).stacksTo(64)));
    public static final DeferredItem<Item> WYANDOTTE_EGG = ITEMS.register("wyandotte_egg",
            () -> new Item((new Item.Properties()).stacksTo(64)));
    public static final DeferredItem<Item> BRAHMA_EGG = ITEMS.register("brahma_egg",
            () -> new Item((new Item.Properties()).stacksTo(64)));

    public static final DeferredItem<Item> RABBIT_POOP = ITEMS.register("rabbit_poop",
            () -> new RabbitPoopItem((new Item.Properties())));


    //Food/ Items
    public static final DeferredItem<Item> SHEEP_MILK_BUCKET = ITEMS.register("sheep_milk_bucket",
         () -> new MilkBucketItem(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(1).build()).craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final DeferredItem<Item> LLAMA_MILK_BUCKET = ITEMS.register("llama_milk_bucket",
            () -> new MilkBucketItem(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(1).build()).craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final DeferredItem<Item> GOAT_MILK_BUCKET = ITEMS.register("goat_milk_bucket",
            () -> new MilkBucketItem(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(1).build()).craftRemainder(Items.BUCKET).stacksTo(1)));

    public static final DeferredItem<Item> COW_MILK_JUG = ITEMS.register("cow_milk_jug",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SHEEP_MILK_JUG = ITEMS.register("sheep_milk_jug",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LLAMA_MILK_JUG = ITEMS.register("llama_milk_jug",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GOAT_MILK_JUG = ITEMS.register("goat_milk_jug",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RAW_CHEESE = ITEMS.register("raw_cheese",
            () -> new ItemNameBlockItem(LOBlocks.RAW_CHEESE.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(4).build())));
    public static final DeferredItem<Item> RAW_SHEEP_CHEESE = ITEMS.register("raw_sheep_cheese",
            () -> new ItemNameBlockItem(LOBlocks.RAW_SHEEP_CHEESE.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(4).build())));
    public static final DeferredItem<Item> RAW_LLAMA_CHEESE = ITEMS.register("raw_llama_cheese",
            () -> new ItemNameBlockItem(LOBlocks.RAW_LLAMA_CHEESE.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(4).build())));
    public static final DeferredItem<Item> RAW_GOAT_CHEESE = ITEMS.register("raw_goat_cheese",
            () -> new ItemNameBlockItem(LOBlocks.RAW_GOAT_CHEESE.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(4).build())));

    public static final DeferredItem<Item> CHEESE = ITEMS.register("cheese",
            () -> new ItemNameBlockItem(LOBlocks.CHEESE.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(1).effect(new MobEffectInstance(MobEffects.ABSORPTION, 600, 0), 0.8F).build())));
    public static final DeferredItem<Item> SHEEP_CHEESE = ITEMS.register("sheep_cheese",
            () -> new ItemNameBlockItem(LOBlocks.SHEEP_CHEESE.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(1).effect(new MobEffectInstance(MobEffects.ABSORPTION, 600, 0), 0.8F).build())));
    public static final DeferredItem<Item> LLAMA_CHEESE = ITEMS.register("llama_cheese",
            () -> new ItemNameBlockItem(LOBlocks.LLAMA_CHEESE.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(1).effect(new MobEffectInstance(MobEffects.ABSORPTION, 600, 0), 0.8F).build())));
    public static final DeferredItem<Item> GOAT_CHEESE = ITEMS.register("goat_cheese",
            () -> new ItemNameBlockItem(LOBlocks.GOAT_CHEESE.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(1).effect(new MobEffectInstance(MobEffects.ABSORPTION, 600, 0), 0.8F).build())));

    public static final DeferredItem<Item> EGG_SALAD = ITEMS.register("egg_salad",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationModifier(1).usingConvertsTo(Items.BOWL).build()).stacksTo(1)));
    public static final DeferredItem<Item> OMELETTE = ITEMS.register("omelette",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(1).build())));
    public static final DeferredItem<Item> CHEESECAKE = ITEMS.register("cheesecake",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(12).saturationModifier(1).build())));

    public static final DeferredItem<Item> BEEF_STRIPS = ITEMS.register("beef_strips",
            () -> new ItemNameBlockItem(LOBlocks.RAW_BEEF_JERKY_HANGING.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(2).build())));
    public static final DeferredItem<Item> BEEF_JERKY = ITEMS.register("beef_jerky",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(9).saturationModifier(1).build())));
    public static final DeferredItem<Item> CHICKEN_STRIPS = ITEMS.register("chicken_strips",
            () -> new ItemNameBlockItem(LOBlocks.RAW_CHICKEN_JERKY_HANGING.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(2).build())));
    public static final DeferredItem<Item> CHICKEN_JERKY = ITEMS.register("chicken_jerky",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationModifier(1).build())));
    public static final DeferredItem<Item> PORK_STRIPS = ITEMS.register("pork_strips",
            () -> new ItemNameBlockItem(LOBlocks.RAW_PORK_JERKY_HANGING.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(2).build())));
    public static final DeferredItem<Item> PORK_JERKY = ITEMS.register("pork_jerky",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(9).saturationModifier(1).build())));
    public static final DeferredItem<Item> MUTTON_STRIPS = ITEMS.register("mutton_strips",
            () -> new ItemNameBlockItem(LOBlocks.RAW_MUTTON_JERKY_HANGING.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(2).build())));
    public static final DeferredItem<Item> MUTTON_JERKY = ITEMS.register("mutton_jerky",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationModifier(1).build())));
    public static final DeferredItem<Item> FISH_STRIPS = ITEMS.register("fish_strips",
            () -> new ItemNameBlockItem(LOBlocks.RAW_FISH_JERKY_HANGING.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(2).build())));
    public static final DeferredItem<Item> FISH_JERKY = ITEMS.register("fish_jerky",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(1).build())));
    public static final DeferredItem<Item> GAME_STRIPS = ITEMS.register("game_strips",
            () -> new ItemNameBlockItem(LOBlocks.RAW_GAME_JERKY_HANGING.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(2).build())));
    public static final DeferredItem<Item> GAME_JERKY = ITEMS.register("game_jerky",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(9).saturationModifier(1).build())));
    public static final DeferredItem<Item> GENERIC_STRIPS = ITEMS.register("generic_strips",
            () -> new ItemNameBlockItem(LOBlocks.RAW_GENERIC_JERKY_HANGING.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(2).build())));
    public static final DeferredItem<Item> GENERIC_JERKY = ITEMS.register("generic_jerky",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(9).saturationModifier(1).build())));

    public static final DeferredItem<Item> HORSE = ITEMS.register("horse",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(1).build())));
    public static final DeferredItem<Item> COOKED_HORSE = ITEMS.register("cooked_horse",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(1).build())));
    public static final DeferredItem<Item> LLAMA = ITEMS.register("llama",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(1).build())));
    public static final DeferredItem<Item> COOKED_LLAMA = ITEMS.register("cooked_llama",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationModifier(1).build())));
    public static final DeferredItem<Item> CAMEL = ITEMS.register("camel",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(1).build())));
    public static final DeferredItem<Item> COOKED_CAMEL = ITEMS.register("cooked_camel",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(9).saturationModifier(1).build())));
    public static final DeferredItem<Item> CHEVON = ITEMS.register("chevon",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(1).build())));
    public static final DeferredItem<Item> COOKED_CHEVON = ITEMS.register("cooked_chevon",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(1).build())));
    public static final DeferredItem<Item> FROG = ITEMS.register("frog",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(1).build())));
    public static final DeferredItem<Item> COOKED_FROG = ITEMS.register("cooked_frog",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationModifier(1).build())));
    public static final DeferredItem<Item> GRUB = ITEMS.register("grub",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(1).effect(new MobEffectInstance(MobEffects.CONFUSION, 600, 0), 1F).saturationModifier(1).build())));
    public static final DeferredItem<Item> COOKED_GRUB = ITEMS.register("cooked_grub",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(1).build())));
    public static final DeferredItem<Item> CARIBOU = ITEMS.register("caribou",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(1).build())));
    public static final DeferredItem<Item> COOKED_CARIBOU = ITEMS.register("cooked_caribou",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(1).build())));
    public static final DeferredItem<Item> UNICORN = ITEMS.register("unicorn",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(4).effect(new MobEffectInstance(MobEffects.REGENERATION, 600, 0), 0.8F).effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 0), 0.8F).saturationModifier(1).build())));
    public static final DeferredItem<Item> COOKED_UNICORN = ITEMS.register("cooked_unicorn",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(1).effect(new MobEffectInstance(MobEffects.REGENERATION, 600, 0), 0.8F).effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 0), 0.8F).build())));

    public static final DeferredItem<Item> FISH_OIL = ITEMS.register("fish_oil",
            () -> new FishOilItem(new MobEffectInstance(MobEffects.REGENERATION, 500, 0, true, false)));
    public static final DeferredItem<Item> ROE = ITEMS.register("roe",
            () -> new SalmonRoeItem(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).build())));
    public static final DeferredItem<Item> COD_ROE = ITEMS.register("cod_roe",
            () -> new CodRoeItem(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).build())));

    public static final DeferredItem<Item> GRAIN_SOUP = ITEMS.register("grain_soup",
            () -> new Item(new Item.Properties().stacksTo(1).food(new FoodProperties.Builder().nutrition(6).usingConvertsTo(Items.BOWL).build())));
    public static final DeferredItem<Item> PUMPKIN_SOUP = ITEMS.register("pumpkin_soup",
            () -> new Item(new Item.Properties().stacksTo(1).food(new FoodProperties.Builder().nutrition(6).usingConvertsTo(Items.BOWL).build())));
    public static final DeferredItem<Item> CARROT_SOUP = ITEMS.register("carrot_soup",
            () -> new Item(new Item.Properties().stacksTo(1).food(new FoodProperties.Builder().nutrition(6).usingConvertsTo(Items.BOWL).build())));
    public static final DeferredItem<Item> POTATO_SOUP = ITEMS.register("potato_soup",
            () -> new Item(new Item.Properties().stacksTo(1).food(new FoodProperties.Builder().nutrition(6).usingConvertsTo(Items.BOWL).build())));
    public static final DeferredItem<Item> MELON_SOUP = ITEMS.register("melon_soup",
            () -> new Item(new Item.Properties().stacksTo(1).food(new FoodProperties.Builder().nutrition(6).usingConvertsTo(Items.BOWL).build())));
    public static final DeferredItem<Item> GLOW_BERRY_SOUP = ITEMS.register("glow_berry_soup",
            () -> new Item(new Item.Properties().stacksTo(1).food(new FoodProperties.Builder().nutrition(6).usingConvertsTo(Items.BOWL).build())));
    public static final DeferredItem<Item> SWEET_BERRY_SOUP = ITEMS.register("sweet_berry_soup",
            () -> new Item(new Item.Properties().stacksTo(1).food(new FoodProperties.Builder().nutrition(6).usingConvertsTo(Items.BOWL).build())));

    public static final DeferredItem<Item> OVERWORLD_UNICORN_HORN = ITEMS.register("overworld_unicorn_horn",
            () -> new UnicornHornItem(
                    new MobEffectInstance(MobEffects.REGENERATION, 2880, 1, true, false),
                    new MobEffectInstance(MobEffects.LUCK, 2880, 2, true, false),
                    new MobEffectInstance(MobEffects.SLOW_FALLING, 2880, 1, true, false)
            ));

    public static final DeferredItem<Item> NETHER_UNICORN_HORN = ITEMS.register("nether_unicorn_horn",
            () -> new UnicornHornItem(
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 2880, 1, true, false),
                    new MobEffectInstance(MobEffects.ABSORPTION, 2880, 2, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 2880, 1, true, false)
            ));

    public static final DeferredItem<Item> END_UNICORN_HORN = ITEMS.register("end_unicorn_horn",
            () -> new UnicornHornItem(
                    new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, 2880, 1, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 2880, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 2880, 2, true, false)
            ));

    public static final DeferredItem<Item> MAGNIFYING_GLASS = ITEMS.register("magnifying_glass",
            () -> new Item(new Item.Properties()));

    //Special Carpets
    public static final DeferredItem<Item> AMERICAN_MEDIEVAL_BLANKET = ITEMS.register("american_medieval_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> AMERICAN_MODERN_BLANKET = ITEMS.register("american_modern_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> AMERICAN_RACING_BLANKET = ITEMS.register("american_racing_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> AMERICAN_WESTERN_BLANKET = ITEMS.register("american_western_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> AUTUMN_MEDIEVAL_BLANKET = ITEMS.register("autumn_medieval_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> AUTUMN_MODERN_BLANKET = ITEMS.register("autumn_modern_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> AUTUMN_RACING_BLANKET = ITEMS.register("autumn_racing_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> AUTUMN_WESTERN_BLANKET = ITEMS.register("autumn_western_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> ELDERBERRY_MEDIEVAL_BLANKET = ITEMS.register("elderberry_medieval_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> ELDERBERRY_MODERN_BLANKET = ITEMS.register("elderberry_modern_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> ELDERBERRY_RACING_BLANKET = ITEMS.register("elderberry_racing_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> ELDERBERRY_WESTERN_BLANKET = ITEMS.register("elderberry_western_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> PEACH_MEDIEVAL_BLANKET = ITEMS.register("peach_medieval_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> PEACH_MODERN_BLANKET = ITEMS.register("peach_modern_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> PEACH_RACING_BLANKET = ITEMS.register("peach_racing_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> PEACH_WESTERN_BLANKET = ITEMS.register("peach_western_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> SPRING_MEDIEVAL_BLANKET = ITEMS.register("spring_medieval_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> SPRING_MODERN_BLANKET = ITEMS.register("spring_modern_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> SPRING_RACING_BLANKET = ITEMS.register("spring_racing_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> SPRING_WESTERN_BLANKET = ITEMS.register("spring_western_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> SUMMER_MEDIEVAL_BLANKET = ITEMS.register("summer_medieval_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> SUMMER_MODERN_BLANKET = ITEMS.register("summer_modern_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> SUMMER_RACING_BLANKET = ITEMS.register("summer_racing_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> SUMMER_WESTERN_BLANKET = ITEMS.register("summer_western_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> WINTER_MEDIEVAL_BLANKET = ITEMS.register("winter_medieval_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> WINTER_MODERN_BLANKET = ITEMS.register("winter_modern_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> WINTER_RACING_BLANKET = ITEMS.register("winter_racing_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> WINTER_WESTERN_BLANKET = ITEMS.register("winter_western_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> PRIDE_MEDIEVAL_BLANKET = ITEMS.register("pride_medieval_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> PRIDE_MODERN_BLANKET = ITEMS.register("pride_modern_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> PRIDE_RACING_BLANKET = ITEMS.register("pride_racing_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> PRIDE_WESTERN_BLANKET = ITEMS.register("pride_western_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> LESBIAN_MEDIEVAL_BLANKET = ITEMS.register("lesbian_medieval_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> LESBIAN_MODERN_BLANKET = ITEMS.register("lesbian_modern_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> LESBIAN_RACING_BLANKET = ITEMS.register("lesbian_racing_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> LESBIAN_WESTERN_BLANKET = ITEMS.register("lesbian_western_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> BI_MEDIEVAL_BLANKET = ITEMS.register("bi_medieval_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> BI_MODERN_BLANKET = ITEMS.register("bi_modern_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> BI_RACING_BLANKET = ITEMS.register("bi_racing_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> BI_WESTERN_BLANKET = ITEMS.register("bi_western_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> NONBINARY_MEDIEVAL_BLANKET = ITEMS.register("nonbinary_medieval_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> NONBINARY_MODERN_BLANKET = ITEMS.register("nonbinary_modern_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> NONBINARY_RACING_BLANKET = ITEMS.register("nonbinary_racing_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> NONBINARY_WESTERN_BLANKET = ITEMS.register("nonbinary_western_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> TRANS_MEDIEVAL_BLANKET = ITEMS.register("trans_medieval_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> TRANS_MODERN_BLANKET = ITEMS.register("trans_modern_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> TRANS_RACING_BLANKET = ITEMS.register("trans_racing_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));
    public static final DeferredItem<Item> TRANS_WESTERN_BLANKET = ITEMS.register("trans_western_blanket",
            () -> new BlanketItem(DyeColor.WHITE, new Item.Properties()));

    //Dyed Stuff
    public static final Map<DyeColor, DeferredItem<Item>> BRAND_TAGS = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getName() + "_brand_tag";
            DeferredItem<Item> item = ITEMS.register(name, () -> new BrandTagItem(color, new Item.Properties()));
            BRAND_TAGS.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> WOOL_DYE = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getName() + "_wool_dye";
            DeferredItem<Item> item = ITEMS.register(name, () -> new WoolDyeItem(color, new Item.Properties()));
            WOOL_DYE.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> WOOL_STAPLES = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getName() + "_wool_staple";
            DeferredItem<Item> item = ITEMS.register(name, () -> new WoolStapleItem(color, new Item.Properties()));
            WOOL_STAPLES.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> MEDIEVAL_BLANKETS = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getName() + "_medieval_blanket";
            DeferredItem<Item> item = ITEMS.register(name, () -> new BlanketItem(color, new Item.Properties()));
            MEDIEVAL_BLANKETS.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> MODERN_BLANKETS  = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getName() + "_modern_blanket";
            DeferredItem<Item> item = ITEMS.register(name, () -> new BlanketItem(color, new Item.Properties()));
            MODERN_BLANKETS.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> RACING_BLANKETS  = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getName() + "_racing_blanket";
            DeferredItem<Item> item = ITEMS.register(name, () -> new BlanketItem(color, new Item.Properties()));
            RACING_BLANKETS.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> WESTERN_BLANKETS  = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getName() + "_western_blanket";
            DeferredItem<Item> item = ITEMS.register(name, () -> new BlanketItem(color, new Item.Properties()));
            WESTERN_BLANKETS.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> GRUB_SWEATERS  = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getName() + "_grub_sweater";
            DeferredItem<Item> item = ITEMS.register(name, () -> new GrubSweaterItem(color, new Item.Properties()));
            GRUB_SWEATERS.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> ACCENTED_BLACK_LIGHT_SADDLES  = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            if (color == DyeColor.BLACK)
                continue;
            String name = color.getName() + "_accented_black_light_saddle";
            DeferredItem<Item> item = ITEMS.register(name, () -> new SaddleItem(new Item.Properties()));
            ACCENTED_BLACK_LIGHT_SADDLES.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> ACCENTED_BLACK_SADDLES  = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            if (color == DyeColor.BLACK)
                continue;
            String name = color.getName() + "_accented_black_saddle";
            DeferredItem<Item> item = ITEMS.register(name, () -> new SaddleItem(new Item.Properties()));
            ACCENTED_BLACK_SADDLES.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> ACCENTED_BLACK_HEAVY_SADDLES  = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            if (color == DyeColor.BLACK)
                continue;
            String name = color.getName() + "_accented_black_heavy_saddle";
            DeferredItem<Item> item = ITEMS.register(name, () -> new SaddleItem(new Item.Properties()));
            ACCENTED_BLACK_HEAVY_SADDLES.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> ACCENTED_LIGHT_SADDLES  = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getName() + "_accented_light_saddle";
            DeferredItem<Item> item = ITEMS.register(name, () -> new SaddleItem(new Item.Properties()));
            ACCENTED_LIGHT_SADDLES.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> ACCENTED_SADDLES  = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getName() + "_accented_saddle";
            DeferredItem<Item> item = ITEMS.register(name, () -> new SaddleItem(new Item.Properties()));
            ACCENTED_SADDLES.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> ACCENTED_HEAVY_SADDLES  = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            String name = color.getName() + "_accented_heavy_saddle";
            DeferredItem<Item> item = ITEMS.register(name, () -> new SaddleItem(new Item.Properties()));
            ACCENTED_HEAVY_SADDLES.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> ACCENTED_WHITE_LIGHT_SADDLES  = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            if (color == DyeColor.WHITE)
                continue;
            String name = color.getName() + "_accented_white_light_saddle";
            DeferredItem<Item> item = ITEMS.register(name, () -> new SaddleItem(new Item.Properties()));
            ACCENTED_WHITE_LIGHT_SADDLES.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> ACCENTED_WHITE_SADDLES  = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            if (color == DyeColor.WHITE)
                continue;
            String name = color.getName() + "_accented_white_saddle";
            DeferredItem<Item> item = ITEMS.register(name, () -> new SaddleItem(new Item.Properties()));
            ACCENTED_WHITE_SADDLES.put(color, item);
        }
    }

    public static final Map<DyeColor, DeferredItem<Item>> ACCENTED_WHITE_HEAVY_SADDLES  = new EnumMap<>(DyeColor.class);
    static {
        for (DyeColor color : DyeColor.values()) {
            if (color == DyeColor.WHITE)
                continue;
            String name = color.getName() + "_accented_white_heavy_saddle";
            DeferredItem<Item> item = ITEMS.register(name, () -> new SaddleItem(new Item.Properties()));
            ACCENTED_WHITE_HEAVY_SADDLES.put(color, item);
        }
    }

    public static final DeferredItem<Item> HOLIDAY_SADDLE = ITEMS.register("holiday_saddle",
            () -> new SaddleItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> HOLIDAY_LIGHT_SADDLE = ITEMS.register("holiday_light_saddle",
            () -> new SaddleItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> HOLIDAY_HEAVY_SADDLE = ITEMS.register("holiday_heavy_saddle",
            () -> new SaddleItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> HOLIDAY_WAGON_HARNESS = ITEMS.register("holiday_wagon_harness",
            () -> new HarnessItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> RED_NOSE = ITEMS.register("red_nose",
            () -> new CosmeticsItem(new Item.Properties()));
    public static final DeferredItem<Item> RAINBOW_STRING_LIGHTS = ITEMS.register("rainbow_string_lights",
            () -> new CosmeticsItem(new Item.Properties()));
    public static final DeferredItem<Item> BLUE_STRING_LIGHTS = ITEMS.register("blue_string_lights",
            () -> new CosmeticsItem(new Item.Properties()));
    public static final DeferredItem<Item> RED_STRING_LIGHTS = ITEMS.register("red_string_lights",
            () -> new CosmeticsItem(new Item.Properties()));
    public static final DeferredItem<Item> YELLOW_STRING_LIGHTS = ITEMS.register("yellow_string_lights",
            () -> new CosmeticsItem(new Item.Properties()));

    public static final DeferredItem<Item> HALLOW_HEART = ITEMS.register("hallow_heart", HallowHeartItem::new);

    //Icons (UNOBTAINABLE)
    public static final DeferredItem<Item> LIVESTOCK_OVERHAUL = ITEMS.register("livestock_overhaul",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LIVESTOCK_OVERHAUL_FOOD = ITEMS.register("livestock_overhaul_food",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> COVERED_WAGON = ITEMS.register("covered_wagon",
            () -> new WagonItem(EntityTypes.COVERED_WAGON::get, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> LIVESTOCK_WAGON = ITEMS.register("livestock_wagon",
            () -> new WagonItem(EntityTypes.LIVESTOCK_WAGON::get, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> LUMBER_WAGON = ITEMS.register("lumber_wagon",
            () -> new WagonItem(EntityTypes.LUMBER_WAGON::get, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> GOODS_CART = ITEMS.register("goods_cart",
            () -> new WagonItem(EntityTypes.GOODS_CART::get, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> DOG_SLED = ITEMS.register("dog_sled",
            () -> new WagonItem(EntityTypes.DOG_SLED::get, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MINING_CART = ITEMS.register("mining_cart",
            () -> new WagonItem(EntityTypes.MINING_CART::get, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> TRANSPORT_CART = ITEMS.register("transport_cart",
            () -> new WagonItem(EntityTypes.TRANSPORT_CART::get, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> PLOW = ITEMS.register("plow",
            () -> new WagonItem(EntityTypes.PLOW::get, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MOWER = ITEMS.register("mower",
            () -> new WagonItem(EntityTypes.MOWER::get, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> COUPE = ITEMS.register("coupe",
            () -> new WagonItem(EntityTypes.COUPE::get, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> CABRIOLET = ITEMS.register("cabriolet",
            () -> new WagonItem(EntityTypes.CABRIOLET::get, new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> SLEIGH = ITEMS.register("sleigh",
            () -> new WagonItem(EntityTypes.SLEIGH::get, new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> WAGON_WHEEL_FRAME = ITEMS.register("wagon_wheel_frame",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> WAGON_WHEEL = ITEMS.register("wagon_wheel",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> WAGON_AXEL = ITEMS.register("wagon_axel",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> WAGON_BODY = ITEMS.register("wagon_body",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> WAGON_COVER = ITEMS.register("wagon_cover",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {ITEMS.register(eventBus);}
}