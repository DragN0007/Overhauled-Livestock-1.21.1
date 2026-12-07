package com.dragn0007.dragnlivestock.entities.ai;

import com.dragn0007.dragnlivestock.entities.cow.OCow;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.EnumSet;
import java.util.function.Predicate;

public class OAvoidEntityGoal<T extends LivingEntity> extends Goal {
   public final PathfinderMob mob;
   protected final double walkSpeedModifier;
   protected final double sprintSpeedModifier;
   @Nullable
   public T toAvoid;
   public final float maxDist;
   @Nullable
   public Path path;
   public final PathNavigation pathNav;
   public final Class<T> avoidClass;
   public final Predicate<LivingEntity> avoidPredicate;
   public final Predicate<LivingEntity> predicateOnAvoidEntity;
   protected final TargetingConditions avoidEntityTargeting;

   public OAvoidEntityGoal(PathfinderMob mob, Class<T> entityClassToAvoid, Predicate<LivingEntity> avoidPredicate, float maxDistance, double walkSpeedModifier, double sprintSpeedModifier, Predicate<LivingEntity> predicateOnAvoidEntity) {
      this.mob = mob;
      this.avoidClass = entityClassToAvoid;
      this.avoidPredicate = avoidPredicate;
      this.maxDist = maxDistance;
      this.walkSpeedModifier = walkSpeedModifier;
      this.sprintSpeedModifier = sprintSpeedModifier;
      this.predicateOnAvoidEntity = predicateOnAvoidEntity;
      this.pathNav = mob.getNavigation();
      this.setFlags(EnumSet.of(Flag.MOVE));
      this.avoidEntityTargeting = TargetingConditions.forCombat().range(maxDistance).selector(predicateOnAvoidEntity.and(avoidPredicate));
   }

   public OAvoidEntityGoal(PathfinderMob mob, Class<T> entityClassToAvoid, float maxDistance, double walkSpeedModifier, double sprintSpeedModifier, Predicate<LivingEntity> predicateOnAvoidEntity) {
      this(mob, entityClassToAvoid, (p_25049_) -> true, maxDistance, walkSpeedModifier, sprintSpeedModifier, predicateOnAvoidEntity);
   }

   public boolean canUse() {
      this.toAvoid = this.mob.level().getNearestEntity(this.mob.level().getEntitiesOfClass(this.avoidClass, this.mob.getBoundingBox().inflate(this.maxDist, 3.0, this.maxDist), (p_148078_) -> true), this.avoidEntityTargeting, this.mob, this.mob.getX(), this.mob.getY(), this.mob.getZ());
      if (this.toAvoid == null) {
         return false;
      } else {
         Vec3 vec3 = DefaultRandomPos.getPosAway(this.mob, 16, 7, this.toAvoid.position());
         if (vec3 == null) {
            return false;
         } else if (this.toAvoid.distanceToSqr(vec3.x, vec3.y, vec3.z) < this.toAvoid.distanceToSqr(this.mob)) {
            return false;
         } else {
            this.path = this.pathNav.createPath(vec3.x, vec3.y, vec3.z, 10);
            return this.path != null;
         }
      }
   }

   public boolean canContinueToUse() {return this.path != null;}
   public void start() {this.pathNav.moveTo(this.path, this.walkSpeedModifier);}
   public void stop() {this.toAvoid = null;}

   public void tick() {
      if (this.mob.distanceToSqr(this.toAvoid) < 49.0) this.mob.getNavigation().setSpeedModifier(this.sprintSpeedModifier);
      else this.mob.getNavigation().setSpeedModifier(this.walkSpeedModifier);

      if (this.toAvoid != null) {
         Vec3 vec3 = DefaultRandomPos.getPosAway(this.mob, 16, 7, this.toAvoid.position());
         if (vec3 != null) this.path = this.pathNav.createPath(vec3.x, vec3.y, vec3.z, 10);
      }

      double dx = mob.getX() - this.toAvoid.getX();
      double dz = mob.getZ() - this.toAvoid.getZ();
      double angle = Math.atan2(dz, dx);
      float yaw = (float) (Math.toDegrees(angle)) - 90F;
      mob.setYRot(yaw);
      mob.yBodyRot = yaw;
      mob.yHeadRot = yaw;
   }
}