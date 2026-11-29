package com.dragn0007.dragnlivestock.entities.util.marking_layer;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import net.minecraft.resources.ResourceLocation;

public enum EquineMarkingOverlay {
        NONE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/none.png")),
        BALD(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/bald.png")),
        BLANKET_APPALOOSA(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/blanket_appaloosa.png")),
        BLAZE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/blaze.png")),
        FLEABITTEN(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/fleabitten.png")),
        FULL_SOCKS(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/full_socks.png")),
        HALF_SOCKS(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/half_socks.png")),
        OVERO(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/overo.png")),
        PAINT(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/paint.png")),
        REVERSED_HALF_SOCKS(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/reverse_half_socks.png")),
        REVERSED_FULL_SOCKS(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/reverse_full_socks.png")),
        SNIP(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/snip.png")),
        SPLASHED(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/splashed.png")),
        STAR(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/star.png")),
        TOBAINO(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/tobaino.png")),
        FULL_SILVER(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/full_silver.png")),
        CORONET(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/coronet.png")),
        FEW_SPOT_LEOPARD(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/few_spot_leopard.png")),
        LEOPARD(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/leopard.png")),
        PURE_WHITE(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/pure_white.png")),
        RABICANO(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/rabicano.png")),
        SPOTTED(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/spotted.png")),
        SNOWCAP(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/snowcap.png")),
        HALF_BALD(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/half_bald.png")),
        DAPPLES(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/dapples.png")),
        REVERSE_FULL_SILVER(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/reverse_full_silver.png")),
        MINIMAL_SABINO(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/minimal_sabino.png")),
        LIGHT_MARKER_OVERO(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/entity/horse/overlay/light_marker_overo.png"));

        public final ResourceLocation resourceLocation;
        EquineMarkingOverlay(ResourceLocation resourceLocation) {this.resourceLocation = resourceLocation;}
        public static EquineMarkingOverlay overlayFromOrdinal(int overlay) { return EquineMarkingOverlay.values()[overlay % EquineMarkingOverlay.values().length];}
}
