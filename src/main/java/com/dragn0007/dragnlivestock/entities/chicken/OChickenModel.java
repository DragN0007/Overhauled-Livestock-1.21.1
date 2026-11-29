package com.dragn0007.dragnlivestock.entities.chicken;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class OChickenModel extends DefaultedEntityGeoModel<OChicken> {

    public OChickenModel() {
        super(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "o_chicken"), true);
    }

    @Override
    public void setCustomAnimations(OChicken animatable, long instanceId, AnimationState<OChicken> animationState) {
        GeoBone neck = getAnimationProcessor().getBone("neck");
        GeoBone head = getAnimationProcessor().getBone("head");

        if (neck != null) {
            EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
            neck.setRotX(neck.getRotX() + (entityData.headPitch() * Mth.DEG_TO_RAD));
            float maxYaw = Mth.clamp(entityData.netHeadYaw(), -25.0f, 25.0f);
            neck.setRotY(neck.getRotY() + (maxYaw * Mth.DEG_TO_RAD));
        }

        if (head != null) {
            EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
            head.setRotX(head.getRotX() + (entityData.headPitch() * Mth.DEG_TO_RAD));
            float maxYaw = Mth.clamp(entityData.netHeadYaw(), -25.0f, 25.0f);
            head.setRotY(head.getRotY() + (maxYaw * Mth.DEG_TO_RAD));
        }
    }

    public static String default_path = "textures/entity/chicken/";

    public enum Variant {
        BLACK(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "black.png")),
        BLUE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "blue.png")),
        BROWN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "brown.png")),
        CHOCOLATE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "chocolate.png")),
        CREAM(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "cream.png")),
        GOLD(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "gold.png")),
        LILAC(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "lilac.png")),
        MAHOGANY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "mahogany.png")),
        RED(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "red.png")),
        SILVER(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "silver.png")),
        TAN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "tan.png")),
        VOID(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "void.png")),
        WHITE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "white.png")),;
        public final ResourceLocation resourceLocation;
        Variant(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static Variant variantFromOrdinal(int variant) { return Variant.values()[variant % Variant.values().length];}
    }

    public static final ResourceLocation ANIMATION = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "animations/o_chicken.animation.json");
    public static final ResourceLocation BABY_TEXTURE = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/chicken/cream.png");

    @Override
    public ResourceLocation getModelResource(OChicken object) {return ChickenBreed.Breed.breedFromOrdinal(object.getBreed()).resourceLocation;}

    @Override
    public ResourceLocation getTextureResource(OChicken object) {
        if(object.isBaby()) return BABY_TEXTURE;
        else return object.getTextureResource();
    }

    @Override
    public ResourceLocation getAnimationResource(OChicken animatable) {return ANIMATION;}
}

