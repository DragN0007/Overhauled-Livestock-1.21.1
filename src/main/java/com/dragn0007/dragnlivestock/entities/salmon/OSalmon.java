package com.dragn0007.dragnlivestock.entities.salmon;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import com.dragn0007.dragnlivestock.entities.EntityTypes;
import com.dragn0007.dragnlivestock.entities.util.AbstractSchoolingOFish;
import com.dragn0007.dragnlivestock.entities.util.LOAnims;
import com.dragn0007.dragnlivestock.util.LivestockOverhaulCommonConfig;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.fml.ModList;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.Random;

public class OSalmon extends AbstractSchoolingOFish implements GeoEntity {

	public OSalmon(EntityType<? extends OSalmon> type, Level level) {super(type, level);}

	public static final ResourceLocation LOOT_TABLE = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "entities/o_salmon");
	public static final ResourceLocation VANILLA_LOOT_TABLE = ResourceLocation.fromNamespaceAndPath("minecraft", "entities/salmon");
	public static final ResourceLocation TFC_LOOT_TABLE = ResourceLocation.fromNamespaceAndPath(LivestockOverhaul.MODID, "entities/tfc_o_salmon");
	@Override
	protected ResourceKey<LootTable> getDefaultLootTable() {
		if (LivestockOverhaulCommonConfig.USE_VANILLA_LOOT.get()) return ResourceKey.create(Registries.LOOT_TABLE, VANILLA_LOOT_TABLE);
		else if (ModList.get().isLoaded("tfc")) return ResourceKey.create(Registries.LOOT_TABLE, TFC_LOOT_TABLE);
		else return ResourceKey.create(Registries.LOOT_TABLE, LOOT_TABLE);
	}

	@Override
	public Component getTypeName() {
		if (LivestockOverhaulCommonConfig.VANILLA_NAMES.get()) return Component.translatable("entity.minecraft.salmon");
		else return super.getTypeName();
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 3.0D);
	}

	public OSalmon getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
		return EntityTypes.O_SALMON_ENTITY.get().create(serverLevel);
	}

	public int getMaxSchoolSize() {return 5;}

	public ItemStack getBucketItemStack() {return new ItemStack(Items.SALMON_BUCKET);}
	public SoundEvent getAmbientSound() {return SoundEvents.SALMON_AMBIENT;}
	public SoundEvent getDeathSound() {return SoundEvents.SALMON_DEATH;}
	public SoundEvent getHurtSound(DamageSource p_29795_) {return SoundEvents.SALMON_HURT;}
	public SoundEvent getFlopSound() {return SoundEvents.SALMON_FLOP;}

	protected final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

	private <T extends GeoAnimatable> PlayState predicate(software.bernie.geckolib.animation.AnimationState<T> tAnimationState) {
		double x = this.getX() - this.xo;
		double z = this.getZ() - this.zo;
		double currentSpeed = this.getDeltaMovement().lengthSqr();
		double speedThreshold = 0.01;
		boolean isMoving = (x * x + z * z) > 0.0001;

		AnimationController<T> controller = tAnimationState.getController();

		if(isMoving) {
			if (currentSpeed > speedThreshold) {
				controller.setAnimation(RawAnimation.begin().then("swim_sprint", Animation.LoopType.LOOP));
			} else if(currentSpeed < speedThreshold) {
				controller.setAnimation(RawAnimation.begin().then("swim", Animation.LoopType.LOOP));
			} else {
				controller.setAnimation(LOAnims.IDLE);
			}
		}

		if(!this.isInFluidType(Fluids.WATER.getFluidType())) {
			controller.setAnimation(RawAnimation.begin().then("flop", Animation.LoopType.LOOP));
		}

		return PlayState.CONTINUE;
	}

	@Override
	public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
		controllers.add(new AnimationController<>(this, "controller", 2, this::predicate));
	}

	@Override
	public AnimatableInstanceCache getAnimatableInstanceCache() {return this.geoCache;}

	// Generates the base texture
	public ResourceLocation getTextureResource() {return OSalmonModel.Variant.variantFromOrdinal(getVariant()).resourceLocation;}
	public static final EntityDataAccessor<Integer> VARIANT = SynchedEntityData.defineId(OSalmon.class, EntityDataSerializers.INT);
	public int getVariant() {return this.entityData.get(VARIANT);}
	public void setVariant(int variant) {this.entityData.set(VARIANT, variant);}

	@Override
	public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @org.jetbrains.annotations.Nullable SpawnGroupData spawnGroupData) {
		if (spawnGroupData == null) {spawnGroupData = new AgeableMobGroupData(0.2F);}
		Random random = new Random();
		setVariant(random.nextInt(OSalmonModel.Variant.values().length));
		return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
	}

	@Override
	public void readAdditionalSaveData(CompoundTag tag) {
		super.readAdditionalSaveData(tag);
		if (tag.contains("Variant")) {setVariant(tag.getInt("Variant"));}
	}

	@Override
	public void addAdditionalSaveData(CompoundTag tag) {
		super.addAdditionalSaveData(tag);
		tag.putInt("Variant", getVariant());
	}

	@Override
	public void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(VARIANT, 0);
	}
}
