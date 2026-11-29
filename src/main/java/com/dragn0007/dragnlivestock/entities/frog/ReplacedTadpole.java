package com.dragn0007.dragnlivestock.entities.frog;

import com.dragn0007.dragnlivestock.entities.util.LOAnims;
import net.minecraft.world.entity.EntityType;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.GeoReplacedEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.util.GeckoLibUtil;

public class ReplacedTadpole implements GeoReplacedEntity {

	protected final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

	private <T extends GeoAnimatable> PlayState predicate(software.bernie.geckolib.animation.AnimationState<T> tAnimationState) {
		AnimationController<T> controller = tAnimationState.getController();
		if (tAnimationState.isMoving()) {
				controller.setAnimation(RawAnimation.begin().then("swim", Animation.LoopType.LOOP));
		} else {
			controller.setAnimation(LOAnims.IDLE);
		}
		return PlayState.CONTINUE;
	}

	@Override
	public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
		controllers.add(new AnimationController<>(this, "controller", 2, this::predicate));
	}

	@Override
	public AnimatableInstanceCache getAnimatableInstanceCache() {return this.geoCache;}

	@Override
	public EntityType<?> getReplacingEntityType() {return EntityType.TADPOLE;}
}
