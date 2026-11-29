package com.dragn0007.dragnlivestock.datagen;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import com.dragn0007.dragnlivestock.items.LOItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

public class LOItemModelProvider extends ItemModelProvider {
    public LOItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, LivestockOverhaul.MODID, existingFileHelper);
    }

    @Override
    public void registerModels() {
        basicItem(LOItems.LIVESTOCK_OVERHAUL.get());
        basicItem(LOItems.LIVESTOCK_OVERHAUL_FOOD.get());

        basicItem(LOItems.O_HORSE_SPAWN_EGG.get());
        basicItem(LOItems.O_MULE_SPAWN_EGG.get());
        basicItem(LOItems.O_DONKEY_SPAWN_EGG.get());
        basicItem(LOItems.O_CAMEL_SPAWN_EGG.get());
        basicItem(LOItems.O_PIG_SPAWN_EGG.get());
        basicItem(LOItems.O_COW_SPAWN_EGG.get());
        basicItem(LOItems.O_CHICKEN_SPAWN_EGG.get());
        basicItem(LOItems.O_SHEEP_SPAWN_EGG.get());
        basicItem(LOItems.O_LLAMA_SPAWN_EGG.get());
        basicItem(LOItems.O_GOAT_SPAWN_EGG.get());
        basicItem(LOItems.O_RABBIT_SPAWN_EGG.get());
        basicItem(LOItems.O_FROG_SPAWN_EGG.get());
        basicItem(LOItems.O_MOOSHROOM_SPAWN_EGG.get());
        basicItem(LOItems.O_SALMON_SPAWN_EGG.get());
        basicItem(LOItems.O_COD_SPAWN_EGG.get());
        basicItem(LOItems.O_BEE_SPAWN_EGG.get());
        basicItem(LOItems.MOOBLOOM_SPAWN_EGG.get());
        basicItem(LOItems.GRUB_SPAWN_EGG.get());
        basicItem(LOItems.FARM_GOAT_SPAWN_EGG.get());
        basicItem(LOItems.CARIBOU_SPAWN_EGG.get());
        basicItem(LOItems.UNICORN_SPAWN_EGG.get());

        basicItem(LOItems.MAGNIFYING_GLASS.get());
        basicItem(LOItems.LIGHT_HORSE_ARMOR_SMITHING_TEMPLATE.get());

        basicItem(LOItems.CHAINMAIL_HORSE_ARMOR.get());
        basicItem(LOItems.COPPER_HORSE_ARMOR.get());
        basicItem(LOItems.QUARTZ_HORSE_ARMOR.get());
        basicItem(LOItems.EMERALD_HORSE_ARMOR.get());
        basicItem(LOItems.NETHERITE_HORSE_ARMOR.get());
        basicItem(LOItems.OBSIDIAN_HORSE_ARMOR.get());
        basicItem(LOItems.RIOT_HORSE_ARMOR.get());
        basicItem(LOItems.MINIMAL_LEATHER_HORSE_ARMOR.get());
        basicItem(LOItems.MINIMAL_COPPER_HORSE_ARMOR.get());
        basicItem(LOItems.MINIMAL_IRON_HORSE_ARMOR.get());
        basicItem(LOItems.MINIMAL_GOLDEN_HORSE_ARMOR.get());
        basicItem(LOItems.MINIMAL_QUARTZ_HORSE_ARMOR.get());
        basicItem(LOItems.MINIMAL_EMERALD_HORSE_ARMOR.get());
        basicItem(LOItems.MINIMAL_DIAMOND_HORSE_ARMOR.get());
        basicItem(LOItems.MINIMAL_NETHERITE_HORSE_ARMOR.get());
        basicItem(LOItems.MINIMAL_OBSIDIAN_HORSE_ARMOR.get());
        basicItem(LOItems.BLACK_SADDLE.get());
        basicItem(LOItems.WHITE_SADDLE.get());
        basicItem(LOItems.LIGHT_SADDLE.get());
        basicItem(LOItems.BLACK_LIGHT_SADDLE.get());
        basicItem(LOItems.WHITE_LIGHT_SADDLE.get());
        basicItem(LOItems.HEAVY_SADDLE.get());
        basicItem(LOItems.BLACK_HEAVY_SADDLE.get());
        basicItem(LOItems.WHITE_HEAVY_SADDLE.get());
        basicItem(LOItems.RODEO_HARNESS.get());
        basicItem(LOItems.WAGON_HARNESS.get());
        basicItem(LOItems.BLACK_WAGON_HARNESS.get());

        basicItem(LOItems.UTILITY_KNIFE.get());
        basicItem(LOItems.SPINDLE.get());
        basicItem(LOItems.MOUNT_KEY.get());
        basicItem(LOItems.MOUNT_REGISTRY.get());
        basicItem(LOItems.COAT_OSCILLATOR.get());
        basicItem(LOItems.MARKING_OSCILLATOR.get());
        basicItem(LOItems.BREED_OSCILLATOR.get());
        basicItem(LOItems.VARA.get());

        basicItem(LOItems.WAGON_WHEEL_FRAME.get());
        basicItem(LOItems.WAGON_WHEEL.get());
        basicItem(LOItems.WAGON_AXEL.get());
        basicItem(LOItems.WAGON_BODY.get());
        basicItem(LOItems.WAGON_COVER.get());

        for (DyeColor color : DyeColor.values()) {
            basicItem(LOItems.WOOL_STAPLES.get(color).get());
            basicItem(LOItems.WOOL_DYE.get(color).get());
            basicItem(LOItems.BRAND_TAGS.get(color).get());
            basicItem(LOItems.GRUB_SWEATERS.get(color).get());
            basicItem(LOItems.MEDIEVAL_BLANKETS.get(color).get());
            basicItem(LOItems.MODERN_BLANKETS.get(color).get());
            basicItem(LOItems.RACING_BLANKETS.get(color).get());
            basicItem(LOItems.WESTERN_BLANKETS.get(color).get());
            basicItem(LOItems.ACCENTED_SADDLES.get(color).get());
            basicItem(LOItems.ACCENTED_LIGHT_SADDLES.get(color).get());
            basicItem(LOItems.ACCENTED_HEAVY_SADDLES.get(color).get());
        }

        for (DyeColor color : DyeColor.values()) {
            if (color == DyeColor.BLACK)
                continue;
            basicItem(LOItems.ACCENTED_BLACK_SADDLES.get(color).get());
            basicItem(LOItems.ACCENTED_BLACK_LIGHT_SADDLES.get(color).get());
            basicItem(LOItems.ACCENTED_BLACK_HEAVY_SADDLES.get(color).get());
        }

        for (DyeColor color : DyeColor.values()) {
            if (color == DyeColor.WHITE)
                continue;
            basicItem(LOItems.ACCENTED_WHITE_SADDLES.get(color).get());
            basicItem(LOItems.ACCENTED_WHITE_LIGHT_SADDLES.get(color).get());
            basicItem(LOItems.ACCENTED_WHITE_HEAVY_SADDLES.get(color).get());
        }

        basicItem(LOItems.TAIL_SCISSORS.get());
        basicItem(LOItems.MANE_SCISSORS.get());

        basicItem(LOItems.RABBIT_POOP.get());

        basicItem(LOItems.GENDER_TEST_STRIP.get());
        basicItem(LOItems.MALE_GENDER_TEST_STRIP.get());
        basicItem(LOItems.FEMALE_GENDER_TEST_STRIP.get());

        basicItem(LOItems.FERTILIZED_EGG.get());
        basicItem(LOItems.FERTILIZED_AMERAUCANA_EGG.get());
        basicItem(LOItems.FERTILIZED_CREAM_LEGBAR_EGG.get());
        basicItem(LOItems.FERTILIZED_MARANS_EGG.get());
        basicItem(LOItems.FERTILIZED_OLIVE_EGGER_EGG.get());
        basicItem(LOItems.FERTILIZED_SUSSEX_SILKIE_EGG.get());
        basicItem(LOItems.FERTILIZED_AYAM_CEMANI_EGG.get());
        basicItem(LOItems.FERTILIZED_ORPINGTON_EGG.get());
        basicItem(LOItems.FERTILIZED_POLISH_EGG.get());
        basicItem(LOItems.FERTILIZED_WYANDOTTE_EGG.get());
        basicItem(LOItems.FERTILIZED_BRAHMA_EGG.get());

        advancedItem(LOItems.EGG, "fertilized_egg");
        advancedItem(LOItems.AMERAUCANA_EGG, "fertilized_ameraucana_egg");
        advancedItem(LOItems.CREAM_LEGBAR_EGG, "fertilized_cream_legbar_egg");
        advancedItem(LOItems.MARANS_EGG, "fertilized_marans_egg");
        advancedItem(LOItems.OLIVE_EGGER_EGG, "fertilized_olive_egger_egg");
        advancedItem(LOItems.SUSSEX_SILKIE_EGG, "fertilized_sussex_silkie_egg");
        advancedItem(LOItems.AYAM_CEMANI_EGG, "fertilized_ayam_cemani_egg");
        advancedItem(LOItems.ORPINGTON_EGG, "fertilized_orpington_egg");
        advancedItem(LOItems.POLISH_EGG, "fertilized_polish_egg");
        advancedItem(LOItems.WYANDOTTE_EGG, "fertilized_wyandotte_egg");
        advancedItem(LOItems.BRAHMA_EGG, "fertilized_brahma_egg");

//        basicItem(LOItems.COVERED_WAGON.get());

        basicItem(LOItems.GLOW_BERRY_SOUP.get());
        basicItem(LOItems.GRAIN_SOUP.get());
        basicItem(LOItems.CARROT_SOUP.get());
        basicItem(LOItems.SWEET_BERRY_SOUP.get());
        basicItem(LOItems.POTATO_SOUP.get());
        basicItem(LOItems.PUMPKIN_SOUP.get());
        basicItem(LOItems.MELON_SOUP.get());

        basicItem(LOItems.SHEEP_MILK_BUCKET.get());
        basicItem(LOItems.LLAMA_MILK_BUCKET.get());
        basicItem(LOItems.GOAT_MILK_BUCKET.get());

        basicItem(LOItems.RAW_CHEESE.get());
        basicItem(LOItems.RAW_SHEEP_CHEESE.get());
        basicItem(LOItems.RAW_LLAMA_CHEESE.get());
        basicItem(LOItems.RAW_GOAT_CHEESE.get());

        basicItem(LOItems.CHEESE.get());
        basicItem(LOItems.SHEEP_CHEESE.get());
        basicItem(LOItems.LLAMA_CHEESE.get());
        basicItem(LOItems.GOAT_CHEESE.get());

        basicItem(LOItems.COW_MILK_JUG.get());
        basicItem(LOItems.SHEEP_MILK_JUG.get());
        basicItem(LOItems.LLAMA_MILK_JUG.get());
        basicItem(LOItems.GOAT_MILK_JUG.get());

        basicItem(LOItems.EGG_SALAD.get());
        basicItem(LOItems.OMELETTE.get());
        basicItem(LOItems.CHEESECAKE.get());

        basicItem(LOItems.BEEF_STRIPS.get());
        basicItem(LOItems.BEEF_JERKY.get());
        basicItem(LOItems.CHICKEN_STRIPS.get());
        basicItem(LOItems.CHICKEN_JERKY.get());
        basicItem(LOItems.PORK_STRIPS.get());
        basicItem(LOItems.PORK_JERKY.get());
        basicItem(LOItems.MUTTON_STRIPS.get());
        basicItem(LOItems.MUTTON_JERKY.get());
        basicItem(LOItems.FISH_STRIPS.get());
        basicItem(LOItems.FISH_JERKY.get());
        basicItem(LOItems.GAME_STRIPS.get());
        basicItem(LOItems.GAME_JERKY.get());
        basicItem(LOItems.GENERIC_STRIPS.get());
        basicItem(LOItems.GENERIC_JERKY.get());

        basicItem(LOItems.HORSE.get());
        basicItem(LOItems.COOKED_HORSE.get());
        basicItem(LOItems.LLAMA.get());
        basicItem(LOItems.COOKED_LLAMA.get());
        basicItem(LOItems.CHEVON.get());
        basicItem(LOItems.COOKED_CHEVON.get());
        basicItem(LOItems.CAMEL.get());
        basicItem(LOItems.COOKED_CAMEL.get());
        basicItem(LOItems.FROG.get());
        basicItem(LOItems.COOKED_FROG.get());
        basicItem(LOItems.GRUB.get());
        basicItem(LOItems.COOKED_GRUB.get());
        advancedItem(LOItems.CARIBOU, "horse");
        advancedItem(LOItems.COOKED_CARIBOU, "cooked_horse");
        basicItem(LOItems.UNICORN.get());
        basicItem(LOItems.COOKED_UNICORN.get());

        basicItem(LOItems.FISH_OIL.get());
        basicItem(LOItems.ROE.get());
        basicItem(LOItems.COD_ROE.get());

        basicItem(LOItems.OVERWORLD_UNICORN_HORN.get());
        basicItem(LOItems.NETHER_UNICORN_HORN.get());
        basicItem(LOItems.END_UNICORN_HORN.get());

        basicItem(LOItems.AMERICAN_MEDIEVAL_BLANKET.get());
        basicItem(LOItems.AMERICAN_MODERN_BLANKET.get());
        basicItem(LOItems.AMERICAN_RACING_BLANKET.get());
        basicItem(LOItems.AMERICAN_WESTERN_BLANKET.get());
        basicItem(LOItems.AUTUMN_MEDIEVAL_BLANKET.get());
        basicItem(LOItems.AUTUMN_MODERN_BLANKET.get());
        basicItem(LOItems.AUTUMN_RACING_BLANKET.get());
        basicItem(LOItems.AUTUMN_WESTERN_BLANKET.get());
        basicItem(LOItems.ELDERBERRY_MEDIEVAL_BLANKET.get());
        basicItem(LOItems.ELDERBERRY_MODERN_BLANKET.get());
        basicItem(LOItems.ELDERBERRY_RACING_BLANKET.get());
        basicItem(LOItems.ELDERBERRY_WESTERN_BLANKET.get());
        basicItem(LOItems.PEACH_MEDIEVAL_BLANKET.get());
        basicItem(LOItems.PEACH_MODERN_BLANKET.get());
        basicItem(LOItems.PEACH_RACING_BLANKET.get());
        basicItem(LOItems.PEACH_WESTERN_BLANKET.get());
        basicItem(LOItems.SPRING_MEDIEVAL_BLANKET.get());
        basicItem(LOItems.SPRING_MODERN_BLANKET.get());
        basicItem(LOItems.SPRING_RACING_BLANKET.get());
        basicItem(LOItems.SPRING_WESTERN_BLANKET.get());
        basicItem(LOItems.SUMMER_MEDIEVAL_BLANKET.get());
        basicItem(LOItems.SUMMER_MODERN_BLANKET.get());
        basicItem(LOItems.SUMMER_RACING_BLANKET.get());
        basicItem(LOItems.SUMMER_WESTERN_BLANKET.get());
        basicItem(LOItems.WINTER_MEDIEVAL_BLANKET.get());
        basicItem(LOItems.WINTER_MODERN_BLANKET.get());
        basicItem(LOItems.WINTER_RACING_BLANKET.get());
        basicItem(LOItems.WINTER_WESTERN_BLANKET.get());
        basicItem(LOItems.PRIDE_MEDIEVAL_BLANKET.get());
        basicItem(LOItems.PRIDE_MODERN_BLANKET.get());
        basicItem(LOItems.PRIDE_RACING_BLANKET.get());
        basicItem(LOItems.PRIDE_WESTERN_BLANKET.get());
        basicItem(LOItems.LESBIAN_MEDIEVAL_BLANKET.get());
        basicItem(LOItems.LESBIAN_MODERN_BLANKET.get());
        basicItem(LOItems.LESBIAN_RACING_BLANKET.get());
        basicItem(LOItems.LESBIAN_WESTERN_BLANKET.get());
        basicItem(LOItems.BI_MEDIEVAL_BLANKET.get());
        basicItem(LOItems.BI_MODERN_BLANKET.get());
        basicItem(LOItems.BI_RACING_BLANKET.get());
        basicItem(LOItems.BI_WESTERN_BLANKET.get());
        basicItem(LOItems.NONBINARY_MEDIEVAL_BLANKET.get());
        basicItem(LOItems.NONBINARY_MODERN_BLANKET.get());
        basicItem(LOItems.NONBINARY_RACING_BLANKET.get());
        basicItem(LOItems.NONBINARY_WESTERN_BLANKET.get());
        basicItem(LOItems.TRANS_MEDIEVAL_BLANKET.get());
        basicItem(LOItems.TRANS_MODERN_BLANKET.get());
        basicItem(LOItems.TRANS_RACING_BLANKET.get());
        basicItem(LOItems.TRANS_WESTERN_BLANKET.get());

        basicItem(LOItems.HOLIDAY_SADDLE.get());
        basicItem(LOItems.HOLIDAY_LIGHT_SADDLE.get());
        basicItem(LOItems.HOLIDAY_HEAVY_SADDLE.get());
        basicItem(LOItems.HOLIDAY_WAGON_HARNESS.get());
        basicItem(LOItems.RAINBOW_STRING_LIGHTS.get());
        basicItem(LOItems.BLUE_STRING_LIGHTS.get());
        basicItem(LOItems.RED_STRING_LIGHTS.get());
        basicItem(LOItems.YELLOW_STRING_LIGHTS.get());
        basicItem(LOItems.RED_NOSE.get());
        basicItem(LOItems.HALLOW_HEART.get());
    }

    private ItemModelBuilder advancedItem(DeferredItem<?> item, String getTextureName) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID,"item/" + getTextureName));
    }

    private ItemModelBuilder simpleMedievalItem(DeferredItem<?> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath("medievalembroidery","item/" + item.getId().getPath()));
    }
}