package com.dragn0007.dragnlivestock.blocks.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.stream.Stream;

public class DriedJerky extends JerkyBase {
    public static final MapCodec<DriedJerky> CODEC = simpleCodec(DriedJerky::new);

    public DriedJerky(Properties properties) {super(NORTH, EAST, SOUTH, WEST, properties);}

    @Override
    protected MapCodec<? extends JerkyBase> codec() {return CODEC;}

    public static final VoxelShape NORTH = Stream.of(Block.box(3, 0, 14, 13, 14, 16)).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();
    public static final VoxelShape EAST = Stream.of(Block.box(0, 0, 3, 2, 14, 13)).reduce((v1, v2) -> Shapes.join(v1, v2,BooleanOp.OR)).get();
    public static final VoxelShape SOUTH = Stream.of(Block.box(3, 0, 0, 13, 14, 2)).reduce((v1, v2) -> Shapes.join(v1, v2,BooleanOp.OR)).get();
    public static final VoxelShape WEST = Stream.of(Block.box(14, 0, 3, 16, 14, 13)).reduce((v1, v2) -> Shapes.join(v1, v2,BooleanOp.OR)).get();
}
