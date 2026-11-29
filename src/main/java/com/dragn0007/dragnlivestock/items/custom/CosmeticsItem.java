package com.dragn0007.dragnlivestock.items.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class CosmeticsItem extends Item {

   public CosmeticsItem(Properties properties) {
      super(properties);
      properties.stacksTo(1);
   }

   @Override
   public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> pTooltipComponents, TooltipFlag tooltipFlag) {
      pTooltipComponents.add(Component.translatable("For equines & caribou!").withStyle(ChatFormatting.GOLD));
   }
}