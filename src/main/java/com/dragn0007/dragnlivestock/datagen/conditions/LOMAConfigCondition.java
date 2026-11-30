package com.dragn0007.dragnlivestock.datagen.conditions;

import com.dragn0007.dragnlivestock.util.LivestockOverhaulCommonConfig;
import com.mojang.serialization.MapCodec;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.conditions.ICondition;

public class LOMAConfigCondition implements ICondition {
    @Override
    public boolean test(ICondition.IContext iContext) {
        return !ModList.get().isLoaded("dragnloequestrian") ||
                (LivestockOverhaulCommonConfig.ALLOW_ACCENTED_SADDLES.get() && ModList.get().isLoaded("dragnloequestrian"));
    }

    @Override
    public MapCodec<? extends ICondition> codec() {return CODEC;}

    public static final MapCodec<LOMAConfigCondition> CODEC = MapCodec.unit(LOMAConfigCondition::new);
}