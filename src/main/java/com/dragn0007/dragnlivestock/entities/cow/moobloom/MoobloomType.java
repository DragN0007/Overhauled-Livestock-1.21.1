package com.dragn0007.dragnlivestock.entities.cow.moobloom;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import net.minecraft.resources.ResourceLocation;

public enum MoobloomType {
    ALLIUM(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    AZURE_BLUET(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    BLUE_ORCHID(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    CORNFLOWER(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    DANDELION(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    LILAC(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    LILY_OF_THE_VALLEY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    OXEYE_DAISY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    PEONY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    POPPY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    ROSE_BUSH(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    SUNFLOWER(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    TULIP(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    BEETROOT(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/crop_moobloom.geo.json")),
    CARROT(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/crop_moobloom.geo.json")),
    MELON(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/crop_moobloom.geo.json")),
    POTATO(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/crop_moobloom.geo.json")),
    PUMPKIN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/crop_moobloom.geo.json")),
    WHEAT(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/crop_moobloom.geo.json")),
    AZALEA(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    SWEET_BERRY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json")),
    PEACH(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/moobloom/moobloom.geo.json"));
    public final ResourceLocation resourceLocation;
    MoobloomType(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
    public static MoobloomType breedFromOrdinal(int ordinal) {return MoobloomType.values()[ordinal % MoobloomType.values().length];}
    public MoobloomType next() {return MoobloomType.values()[(this.ordinal() + 1) % MoobloomType.values().length];}
}
