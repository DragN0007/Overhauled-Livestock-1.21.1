package com.dragn0007.dragnlivestock.blocks.custom;

import com.dragn0007.dragnlivestock.blocks.LOBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class AnimalCrateBlockEntity extends BlockEntity {
    public CompoundTag animal;
    public ResourceLocation type;

    public AnimalCrateBlockEntity(BlockPos pos, BlockState state) {
        super(LOBlockEntities.ANIMAL_CRATE.get(), pos, state);
    }

    public void setAnimalNBT(CompoundTag tag) {this.animal = tag;}
    public CompoundTag getAnimalNBT() {return this.animal;}

    public void setTypeNBT(ResourceLocation tag) {this.type = tag;}
    public ResourceLocation getTypeNBT() {return this.type;}

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Animal")) this.setAnimalNBT((CompoundTag) tag.get("Animal"));
        if (tag.contains("Entity_Type")) this.setTypeNBT(ResourceLocation.parse(tag.getString("Entity_Type")));
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (this.getAnimalNBT() != null) tag.put("Animal", this.animal);
        if (this.getTypeNBT() != null) tag.putString("Entity_Type", String.valueOf(this.type));
    }
}
