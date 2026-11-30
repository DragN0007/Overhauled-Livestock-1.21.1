package com.dragn0007.dragnlivestock.client.gui;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import com.dragn0007.dragnlivestock.entities.caribou.Caribou;
import com.dragn0007.dragnlivestock.util.LivestockOverhaulClientConfig;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

@EventBusSubscriber(modid = LivestockOverhaul.MODID, value = Dist.CLIENT)
public class CaribouSprintHUD {

    @SubscribeEvent
    public static void onFMLClientSetupEvent(RegisterGuiLayersEvent event) {
        event.registerAboveAll(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "caribou_sprint_hud"), (guiGraphics, deltaTracker) -> {
            Minecraft minecraft = Minecraft.getInstance();
            LivingEntity livingEntity = (LivingEntity) minecraft.getCameraEntity();
            int screenWidth = guiGraphics.guiWidth();
            int screenHeight = guiGraphics.guiHeight();

            if(!minecraft.options.hideGui && livingEntity.getVehicle() instanceof Caribou caribou) {
                if (caribou.getControllingPassenger() instanceof LocalPlayer && livingEntity instanceof LocalPlayer) {
                    int x = (screenWidth / 2) + LivestockOverhaulClientConfig.SPRINT_X.get();
                    int y = screenHeight - LivestockOverhaulClientConfig.SPRINT_Y.get();

                    if (caribou.sprintTick >= (caribou.maxSprint * 0.90)) {
                        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/gui/horse_stamina_bar_full.png");
                        guiGraphics.blit(location, x, y, 0, 0, 32, 50);
                    } else if ((caribou.sprintTick < (caribou.maxSprint * 0.90) && (caribou.sprintTick > (caribou.maxSprint * 0.65)))) {
                        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/gui/horse_stamina_bar_quarter_empty.png");
                        guiGraphics.blit(location, x, y, 0, 0, 32, 50);
                    } else if ((caribou.sprintTick < (caribou.maxSprint * 0.65) && (caribou.sprintTick > (caribou.maxSprint * 0.35)))) {
                        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/gui/horse_stamina_bar_half_empty.png");
                        guiGraphics.blit(location, x, y, 0, 0, 32, 50);
                    } else if ((caribou.sprintTick < (caribou.maxSprint * 0.35) && (caribou.sprintTick > (caribou.maxSprint * 0.05)))) {
                        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/gui/horse_stamina_bar_3_quarters_empty.png");
                        guiGraphics.blit(location, x, y, 0, 0, 32, 50);
                    } else if (caribou.sprintTick < (caribou.maxSprint * 0.05)) {
                        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "textures/gui/horse_stamina_bar_empty.png");
                        guiGraphics.blit(location, x, y, 0, 0, 32, 50);
                    }

                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.disableDepthTest();
                }
            }
        });
    }
}