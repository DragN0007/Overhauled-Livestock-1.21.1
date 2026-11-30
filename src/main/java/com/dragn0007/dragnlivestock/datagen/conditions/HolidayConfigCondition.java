package com.dragn0007.dragnlivestock.datagen.conditions;

import com.dragn0007.dragnlivestock.util.LivestockOverhaulCommonConfig;
import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;

public class HolidayConfigCondition implements ICondition {
    @Override
    public boolean test(ICondition.IContext iContext) {return LivestockOverhaulCommonConfig.ALLOW_HOLIDAY_EVENTS.get();}

    @Override
    public MapCodec<? extends ICondition> codec() {return CODEC;}

    public static final MapCodec<HolidayConfigCondition> CODEC = MapCodec.unit(HolidayConfigCondition::new);
}