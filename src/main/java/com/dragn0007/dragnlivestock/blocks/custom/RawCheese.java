package com.dragn0007.dragnlivestock.blocks.custom;

import com.dragn0007.dragnlivestock.blocks.LOBlocks;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

public class RawCheese extends CheeseBase {
    public static final MapCodec<RawCheese> CODEC = simpleCodec(RawCheese::new);

    public RawCheese(Properties properties) {super();}

    @Override
    protected MapCodec<? extends CheeseBase> codec() {return CODEC;}

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource source) {
        if (!level.isAreaLoaded(pos, 1)) return;
        int i = this.getAgeTime(state);

        if (i <= this.getMaxAgeTime()) {
            BlockState newState = this.getStateForAgeTime(i + 1);
            level.setBlockAndUpdate(pos, newState);
        }

        if (i >= this.getMaxAgeTime()) {
            level.setBlockAndUpdate(pos, LOBlocks.CHEESE.get().defaultBlockState());
        }
    }
}
