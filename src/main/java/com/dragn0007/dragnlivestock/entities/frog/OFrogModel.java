package com.dragn0007.dragnlivestock.entities.frog;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class OFrogModel extends GeoModel<OFrog> {

    public enum Variant {
        BLACK(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/black.png")),
        BLUE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/blue.png")),
        BROWN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/brown.png")),
        CYAN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/cyan.png")),
        GRAY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/gray.png")),
        GREEN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/green.png")),
        LIGHT_BLUE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/light_blue.png")),
        LIGHT_GRAY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/light_gray.png")),
        LIME(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/lime.png")),
        ORANGE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/orange.png")),
        MAGENTA(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/magenta.png")),
        PINK(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/pink.png")),
        PURPLE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/purple.png")),
        RED(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/red.png")),
        WHITE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/white.png")),
        YELLOW(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/frog/yellow.png"));
        public final ResourceLocation resourceLocation;
        Variant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static Variant variantFromOrdinal(int variant) { return Variant.values()[variant % Variant.values().length];}
    }

    public static final ResourceLocation MODEL = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/o_frog.geo.json");
    public static final ResourceLocation ANIMATION = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "animations/o_frog.animation.json");

    @Override
    public ResourceLocation getModelResource(OFrog object) {return MODEL;}

    @Override
    public ResourceLocation getTextureResource(OFrog object) {return object.getTextureLocation();}

    @Override
    public ResourceLocation getAnimationResource(OFrog animatable) {return ANIMATION;}
}

