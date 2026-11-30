package com.dragn0007.dragnlivestock.datagen.conditions;

import com.dragn0007.dragnlivestock.util.LivestockOverhaulCommonConfig;
import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;

public class BlanketConfigCondition implements ICondition {
    @Override
    public boolean test(IContext iContext) {return LivestockOverhaulCommonConfig.ALLOW_SPECIAL_BLANKET_CRAFTING.get();}

    @Override
    public MapCodec<? extends ICondition> codec() {return CODEC;}

    public static final MapCodec<BlanketConfigCondition> CODEC = MapCodec.unit(BlanketConfigCondition::new);
}