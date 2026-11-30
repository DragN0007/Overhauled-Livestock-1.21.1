package com.dragn0007.dragnlivestock.datagen.conditions;

import com.mojang.serialization.MapCodec;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.conditions.ICondition;

public class TFCCondition implements ICondition {
    @Override
    public boolean test(ICondition.IContext iContext) {return ModList.get().isLoaded("tfc");}

    @Override
    public MapCodec<? extends ICondition> codec() {return CODEC;}

    public static final MapCodec<BlanketConfigCondition> CODEC = MapCodec.unit(BlanketConfigCondition::new);
}