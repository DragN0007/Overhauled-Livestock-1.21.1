package com.dragn0007.dragnlivestock.entities.sheep;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import com.dragn0007.dragnlivestock.util.LivestockOverhaulClientConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class OSheepRenderLayer extends GeoRenderLayer<OSheep> {
    public OSheepRenderLayer(GeoRenderer entityRendererIn) {
        super(entityRendererIn);
    }

    @Override
    public void render(PoseStack poseStack, OSheep animatable, BakedGeoModel bakedModel, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
        if (!animatable.isDyed()) {
            if (!animatable.isBaby() && animatable.isSheared() || animatable.getBreed() == 6 || animatable.isBaby())
                return;
            RenderType renderMarkingType = RenderType.entityCutout(animatable.getWoolLocation());
            getRenderer().reRender(getDefaultBakedModel(animatable),
                    poseStack, bufferSource, animatable, renderMarkingType,
                    bufferSource.getBuffer(renderMarkingType), partialTick, packedLight, OverlayTexture.NO_OVERLAY,
                    1);
            super.render(poseStack, animatable, bakedModel, renderType, bufferSource, buffer, partialTick, packedLight, packedOverlay);
        } else {
            if (animatable.getBreed() == 6) return;
            RenderType renderMarkingType = RenderType.entityCutout(animatable.getWoolDyeLocation());
            getRenderer().reRender(getDefaultBakedModel(animatable),
                    poseStack, bufferSource, animatable, renderMarkingType,
                    bufferSource.getBuffer(renderMarkingType), partialTick, packedLight, OverlayTexture.NO_OVERLAY,
                    1);
            super.render(poseStack, animatable, bakedModel, renderType, bufferSource, buffer, partialTick, packedLight, packedOverlay);
        }

        if (animatable.getOverlayVariant() != 0 && ((!animatable.isDyed() && animatable.getOverlayVariant() != 3) && !animatable.isBaby())) {
            RenderType renderMarkingType = RenderType.entityCutout(animatable.getOverlayLocation());
            getRenderer().reRender(getDefaultBakedModel(animatable),
                    poseStack, bufferSource, animatable, renderMarkingType,
                    bufferSource.getBuffer(renderMarkingType), partialTick, packedLight, OverlayTexture.NO_OVERLAY,
                    1);
            super.render(poseStack, animatable, bakedModel, renderType, bufferSource, buffer, partialTick, packedLight, packedOverlay);
        }

        if (!LivestockOverhaulClientConfig.RENDER_BRAND_TAGS.get())
            return;
        if (animatable.isTagged()) {
            DyeColor dyeColor = animatable.getBrandTagColor();
            ResourceLocation resourceLocation = null;
            if (dyeColor != null) {
                resourceLocation = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/tag/" + dyeColor + ".png");
            }
            RenderType renderType1 = RenderType.entityCutout(resourceLocation);
            getRenderer().reRender(getDefaultBakedModel(animatable),
                    poseStack,
                    bufferSource,
                    animatable,
                    renderType1,
                    bufferSource.getBuffer(renderType1), partialTick, packedLight, OverlayTexture.NO_OVERLAY,
                    1);
        }
    }

    public enum Marking {
        NONE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/none.png")),
        BACKSPLASH(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/backsplash.png")),
        BLAZE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/blaze.png")),
        PURE_WHITE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/pure_white.png")),
        REVERSE_BACKSPLASH(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/reverse_backsplash.png")),
        REVERSE_SPLOTCHED(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/reverse_splotched.png")),
        REVERSE_STRIPE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/reverse_stripe.png")),
        RINGNECK(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/ringneck.png")),
        SOCKS(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/socks.png")),
        SPLOTCHED(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/splotched.png")),
        STRIPE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/stripe.png")),
        FANCY_LIGHT_SPLOTCHED(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/fancy_light_splotched.png")),
        FANCY_MEDIUM_SPLOTCHED(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/fancy_medium_splotched.png")),
        FANCY_SPLOTCHED(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/fancy_splotched.png")),
        FANCY_SOCKS_BACK(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/fancy_socks_back.png")),
        FANCY_SOCKS_FRONT(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/fancy_socks_front.png")),
        ROAN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/roan.png"));
        public final ResourceLocation resourceLocation;
        Marking(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static Marking overlayFromOrdinal(int overlay) { return Marking.values()[overlay % Marking.values().length];}
    }

    public static String default_path = "textures/entity/sheep/wool/";
    public enum WoolColor {
        BLACK(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "black.png")),
        BROWN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "brown.png")),
        GREY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "grey.png")),
        LIGHT_GREY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "light_grey.png")),
        TAN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "tan.png")),
        WHITE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, default_path + "white.png")),;
        public final ResourceLocation resourceLocation;
        WoolColor(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static WoolColor overlayFromOrdinal(int overlay) { return WoolColor.values()[overlay % WoolColor.values().length];}
    }

    public static String dye_default_path = "textures/entity/sheep/wool/";
    public enum DyeOverlay {
        NONE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/sheep/overlay/none.png")),
        BLACK(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "black.png")),
        BLUE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "blue.png")),
        BROWN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "brown.png")),
        CYAN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "cyan.png")),
        GREEN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "green.png")),
        GREY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "grey.png")),
        LIGHT_BLUE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "light_blue.png")),
        LIGHT_GREY(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "light_grey.png")),
        LIME(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "lime.png")),
        MAGENTA(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "magenta.png")),
        ORANGE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "orange.png")),
        PINK(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "pink.png")),
        PURPLE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "purple.png")),
        RED(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "red.png")),
        WHITE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "white.png")),
        YELLOW(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, dye_default_path + "yellow.png"));
        public final ResourceLocation resourceLocation;
        DyeOverlay(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static DyeOverlay overlayFromOrdinal(int overlay) { return DyeOverlay.values()[overlay % DyeOverlay.values().length];}
    }
}
