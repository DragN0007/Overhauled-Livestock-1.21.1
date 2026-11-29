package com.dragn0007.dragnlivestock.util;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import com.dragn0007.dragnlivestock.items.LOItems;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public class LOArmorMaterials {
    public static final Holder<ArmorMaterial> LIGHT_LEATHER = register("light_leather",
            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute ->
                    attribute.put(ArmorItem.Type.BODY, 1)), 10, 0.0F, 0.0f, () -> Items.LEATHER);
    public static final Holder<ArmorMaterial> LIGHT_COPPER = register("light_copper",
            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute ->
                    attribute.put(ArmorItem.Type.BODY, 2)), 10, 0.0F, 0.0f, () -> Items.COPPER_INGOT);
    public static final Holder<ArmorMaterial> LIGHT_IRON = register("light_iron",
            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute ->
                    attribute.put(ArmorItem.Type.BODY, 3)), 10, 0.0F, 0.0f, () -> Items.IRON_INGOT);
    public static final Holder<ArmorMaterial> LIGHT_GOLD = register("light_gold",
            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute ->
                    attribute.put(ArmorItem.Type.BODY, 5)), 10, 0.0F, 0.0f, () -> Items.GOLD_INGOT);
    public static final Holder<ArmorMaterial> LIGHT_QUARTZ = register("light_quartz",
            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute ->
                    attribute.put(ArmorItem.Type.BODY, 7)), 10, 0.0F, 0.0f, () -> Items.QUARTZ);
    public static final Holder<ArmorMaterial> LIGHT_EMERALD = register("light_emerald",
            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute ->
                    attribute.put(ArmorItem.Type.BODY, 8)), 10, 1.5F, 0.0f, () -> Items.EMERALD);
    public static final Holder<ArmorMaterial> LIGHT_DIAMOND = register("light_diamond",
            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute ->
                    attribute.put(ArmorItem.Type.BODY, 9)), 10, 2.0F, 0.0f, () -> Items.DIAMOND);
    public static final Holder<ArmorMaterial> LIGHT_NETHERITE = register("light_netherite",
            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute ->
                    attribute.put(ArmorItem.Type.BODY, 12)), 10, 3.0F, 0.0f, () -> Items.NETHERITE_INGOT);
    public static final Holder<ArmorMaterial> LIGHT_OBSIDIAN = register("light_obsidian",
            Util.make(new EnumMap<>(ArmorItem.Type.class), attribute ->
                    attribute.put(ArmorItem.Type.BODY, 14)), 10, 3.0F, 0.0f, () -> Items.OBSIDIAN);


    private static Holder<ArmorMaterial> register(String name, EnumMap<ArmorItem.Type, Integer> typeProtection, int enchantability, float toughness, float knockbackResistance, Supplier<Item> ingredientItem) {
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, name);
        Holder<SoundEvent> equipSound = SoundEvents.ARMOR_EQUIP_NETHERITE;
        Supplier<Ingredient> ingredient = () -> Ingredient.of(ingredientItem.get());
        List<ArmorMaterial.Layer> layers = List.of(new ArmorMaterial.Layer(location));
        EnumMap<ArmorItem.Type, Integer> typeMap = new EnumMap<>(ArmorItem.Type.class);
        for (ArmorItem.Type type : ArmorItem.Type.values()) {typeMap.put(type, typeProtection.get(type));}
        return Registry.registerForHolder(BuiltInRegistries.ARMOR_MATERIAL, location, new ArmorMaterial(typeProtection, enchantability, equipSound, ingredient, layers, toughness, knockbackResistance));
    }
}