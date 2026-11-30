package com.dragn0007.dragnlivestock.client.gui;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import com.dragn0007.dragnlivestock.entities.wagon.Mower;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

@EventBusSubscriber(modid = LivestockOverhaul.MODID, value = Dist.CLIENT)
public class MowerHUD {

    @SubscribeEvent
    public static void onFMLClientSetupEvent(RegisterGuiLayersEvent event) {
        event.registerAboveAll(ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "mower_hud"), (guiGraphics, deltaTracker) -> {
            Minecraft minecraft = Minecraft.getInstance();
            LivingEntity player = (LivingEntity) minecraft.getCameraEntity();
            int screenWidth = guiGraphics.guiWidth();
            int screenHeight = guiGraphics.guiHeight();

            if(!minecraft.options.hideGui && player instanceof LocalPlayer && player.getVehicle() instanceof Mower mower) {
                Mower.Mode mode = Mower.Mode.values()[mower.mode()];
                ResourceLocation texture = mode.texture;
                int x = (screenWidth / 2) + 92;
                int y = screenHeight - 32;
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.disableDepthTest();
                guiGraphics.blit(texture, x, y, 0, 0, 32, 32);
            }
        });
    }
}