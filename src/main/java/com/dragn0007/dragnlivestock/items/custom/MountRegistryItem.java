package com.dragn0007.dragnlivestock.items.custom;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import com.dragn0007.dragnlivestock.entities.util.AbstractOMount;
import com.dragn0007.dragnlivestock.util.LODataComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;

import java.util.List;

public class MountRegistryItem extends Item {
   public MountRegistryItem() {super(new Properties().stacksTo(1).rarity(Rarity.RARE));}

   public static boolean hasMount(ItemStack stack) {
      return stack.get(LODataComponents.MOUNT_NAME.get()) != null && stack.get(LODataComponents.OWNER_NAME.get()) != null && stack.get(LODataComponents.OWNER_UUID.get()) != null;
   }

   @Override
   public InteractionResult interactLivingEntity(ItemStack pStack, Player pPlayer, LivingEntity pInteractionTarget, InteractionHand pUsedHand) {
      ItemStack stack = pPlayer.getItemInHand(pUsedHand);
      if (pInteractionTarget instanceof AbstractOMount entity && entity.getOwner() == pPlayer) {
         final var name = stack.get(LODataComponents.MOUNT_NAME.get());
         stack.set(LODataComponents.MOUNT_NAME.get(), entity.getName().getString());
         stack.set(LODataComponents.MOUNT_UUID.get(), entity.getUUID().toString());
         stack.set(LODataComponents.OWNER_NAME.get(), pPlayer.getName().getString());
         stack.set(LODataComponents.OWNER_UUID.get(), pPlayer.getUUID().toString());
         CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putBoolean(LivestockOverhaul.MODID + ":has_mount", true));
         pPlayer.displayClientMessage(Component.translatable(name + " has been registered in your name!").withStyle(ChatFormatting.GOLD), true);
      }
      return super.interactLivingEntity(pStack, pPlayer, pInteractionTarget, pUsedHand);
   }

   @Override
   public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> pTooltipComponents, TooltipFlag tooltipFlag) {
       if (hasMount(stack)) {
         final var name = stack.get(LODataComponents.MOUNT_NAME.get());
         final var ownerName = stack.get(LODataComponents.OWNER_NAME.get());
         pTooltipComponents.add(Component.translatable(name).withStyle(ChatFormatting.GOLD));
         pTooltipComponents.add(Component.translatable(ownerName).withStyle(ChatFormatting.GRAY));
      } else {
         pTooltipComponents.add(Component.literal("No mount registered.").withStyle(ChatFormatting.GRAY));
      }
   }

}