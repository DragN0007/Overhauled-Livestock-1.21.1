package com.dragn0007.dragnlivestock.entities.horse;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import com.dragn0007.dragnlivestock.util.LOUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class OHorseModel extends DefaultedEntityGeoModel<OHorse> {
    public OHorseModel() {
        super(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "o_horse"), true);
    }

    @Override
    public void setCustomAnimations(OHorse animatable, long instanceId, AnimationState<OHorse> animationState) {
        GeoBone neck = getAnimationProcessor().getBone("neck");

        EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
        float targetYaw = entityData.netHeadYaw();

        if (neck != null) {
            if (animatable.isVehicle()) {
                if (!animatable.onGround() || animatable.isJumping()) {
                    targetYaw = Mth.clamp(targetYaw, -25.0f, 25.0f);
                }
                neck.setRotY(targetYaw * Mth.DEG_TO_RAD);
                neck.setRotX(neck.getRotX() + (entityData.headPitch() * Mth.DEG_TO_RAD));
            } else {
                neck.setRotX(neck.getRotX() + (entityData.headPitch() * Mth.DEG_TO_RAD));
                float maxYaw = Mth.clamp(entityData.netHeadYaw(), -25.0f, 25.0f);
                neck.setRotY(neck.getRotY() + (maxYaw * Mth.DEG_TO_RAD));
            }
        }
    }

    public static String default_path = "textures/entity/horse/";

    public enum Variant {
        BAY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "bay.png")),
        BAY_ROAN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "bay_roan.png")),
        BLACK(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "black.png")),
        BLOOD_BAY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "blood_bay.png")),
        BLUE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "blue.png")),
        BLUE_ROAN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "blue_roan.png")),
        BROWN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "brown.png")),
        BUCKSKIN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "buckskin.png")),
        CHAMPAGNE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "champagne.png")),
        CHOCOLATE_ROAN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "chocolate_roan.png")),
        CHESTNUT(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "chestnut.png")),
        CREAMY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "creamy.png")),
        DARK_BAY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "dark_bay.png")),
        DARK_BROWN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "dark_brown.png")),
        FJORD(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "fjord.png")),
        GREY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "grey.png")),
        IVORY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "ivory.png")),
        LIVER_CHESTNUT(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "liver_chestnut.png")),
        PALOMINO(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "palomino.png")),
        PALOMINO_ORANGE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "palomino_orange.png")),
        SEAL_BAY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "seal_bay.png")),
        STRAWBERRY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "strawberry.png")),
        WARM_BLACK(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "warm_black.png")),
        WARM_GREY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "warm_grey.png")),
        WHITE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "white.png")),
        CREAM(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "cream.png")),
        RED_DUN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "red_dun.png")),
        BAY_DUN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "bay_dun.png")),
        GRULLA(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "grulla.png")),
        BLUE_DUN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "blue_dun.png")),
        CINNAMON(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "cinnamon.png")),
        STRAWBERRY_ROAN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "strawberry_roan.png")),
        GOLD(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "gold.png")),
        SILVER(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "silver.png")),
        GRULLO_DUN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "grullo_dun.png")),
        STEEL_GREY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "steel_grey.png")),;
        public final ResourceLocation resourceLocation;
        Variant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static Variant variantFromOrdinal(int variant) { return Variant.values()[variant % Variant.values().length];}
    }

    public static final ResourceLocation ANIMATION = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "animations/o_horse.animation.json");
    public static final ResourceLocation BABY_MODEL = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "geo/horse/baby_o_horse.geo.json");

    @Override
    public ResourceLocation getModelResource(OHorse object) {
        if (object.isBaby()) return BABY_MODEL;
        else return HorseBreeds.breedFromOrdinal(object.getBreed()).resourceLocation;
    }

    @Override
    public ResourceLocation getTextureResource(OHorse object) {
        if (!(object.getDecompVariant() > 3))
            return LOUtils.TEXTURE_CACHE.computeIfAbsent(object.getTextureResource(), ResourceLocation::tryParse);
        else return ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/none.png");
    }

    @Override
    public ResourceLocation getAnimationResource(OHorse animatable) {return ANIMATION;}
}

