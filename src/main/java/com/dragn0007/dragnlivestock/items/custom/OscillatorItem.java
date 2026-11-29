package com.dragn0007.dragnlivestock.items.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class OscillatorItem extends Item {

    public OscillatorItem() {super(new Properties().stacksTo(1).rarity(Rarity.EPIC));}

    @Override
    public void modifyDefaultComponentsFrom(DataComponentPatch patch) {
        super.modifyDefaultComponentsFrom(patch);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> pTooltipComponents, TooltipFlag tooltipFlag) {
        pTooltipComponents.add(Component.translatable("tooltip.dragnlivestock.oscillator.tooltip").withStyle(ChatFormatting.GOLD));
    }
}
