package com.dragn0007.dragnlivestock.entities.chicken;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import net.minecraft.resources.ResourceLocation;

public enum ChickenBreeds {
    LEGHORN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/chicken/o_chicken.geo.json")),
    AMERAUCANA(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/chicken/ameraucana.geo.json")),
    CREAM_LEGBAR(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/chicken/cream_legbar.geo.json")),
    MARANS(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/chicken/marans.geo.json")),
    OLIVE_EGGER(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/chicken/olive_egger.geo.json")),
    SUSSEX_SILKIE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/chicken/sussex_silkie.geo.json")),
    AYAM_CEMANI(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/chicken/o_chicken.geo.json")),
    ORPINGTON(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/chicken/orpington.geo.json")),
    POLISH(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/chicken/polish.geo.json")),
    WYANDOTTE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/chicken/wyandotte.geo.json")),
    BRAHMA(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/chicken/brahma.geo.json")),;
    public final ResourceLocation resourceLocation;
    ChickenBreeds(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
    public static ChickenBreeds breedFromOrdinal(int ordinal) {return ChickenBreeds.values()[ordinal % ChickenBreeds.values().length];}
    public ChickenBreeds next() {return ChickenBreeds.values()[(this.ordinal() + 1) % ChickenBreeds.values().length];}
}