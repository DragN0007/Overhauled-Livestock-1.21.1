package com.dragn0007.dragnlivestock.entities.util;

import com.dragn0007.dragnlivestock.entities.ai.OFollowFlockLeaderGoal;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

import javax.annotation.Nullable;
import java.util.List;
import java.util.stream.Stream;

public abstract class AbstractSchoolingOFish extends AbstractOFish {
    @Nullable
    protected AbstractSchoolingOFish leader;
    protected int schoolSize = 1;

    public AbstractSchoolingOFish(EntityType<? extends AbstractSchoolingOFish> p_27523_, Level p_27524_) {
        super(p_27523_, p_27524_);
    }

    public void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(5, new OFollowFlockLeaderGoal(this));
    }

    public int getMaxSpawnClusterSize() {return this.getMaxSchoolSize();}
    public int getMaxSchoolSize() {return super.getMaxSpawnClusterSize();}
    public boolean canRandomSwim() {return !this.isFollower();}
    public boolean isFollower() {return this.leader != null && this.leader.isAlive();}
    protected void addFollower() {++this.schoolSize;}
    protected void removeFollower() {--this.schoolSize;}
    public boolean canBeFollowed() {return this.hasFollowers() && this.schoolSize < this.getMaxSchoolSize();}
    public boolean hasFollowers() {return this.schoolSize > 1;}
    public boolean inRangeOfLeader() {return this.distanceToSqr(this.leader) <= 121.0D;}

    public AbstractSchoolingOFish startFollowing(AbstractSchoolingOFish p_27526_) {
        this.leader = p_27526_;
        p_27526_.addFollower();
        return p_27526_;
    }

    public void stopFollowing() {
        this.leader.removeFollower();
        this.leader = null;
    }

    public void tick() {
        super.tick();
        if (this.hasFollowers() && this.level().random.nextInt(200) == 1) {
            List<? extends AbstractOFish> list = this.level().getEntitiesOfClass(this.getClass(), this.getBoundingBox().inflate(8.0D, 8.0D, 8.0D));
            if (list.size() <= 1) {this.schoolSize = 1;}
        }
    }

    public void pathToLeader() {
        if (this.isFollower()) {this.getNavigation().moveTo(this.leader, 1.0D);}
    }

    public void addFollowers(Stream<? extends AbstractSchoolingOFish> p_27534_) {
        p_27534_.limit(this.getMaxSchoolSize() - this.schoolSize)
                .filter((p_27538_) -> p_27538_ != this).forEach((p_27536_) -> p_27536_.startFollowing(this));
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @org.jetbrains.annotations.Nullable SpawnGroupData groupData) {
        if (groupData == null) {groupData = new AgeableMobGroupData(0.2F);}

        if (groupData instanceof SchoolSpawnGroupData) {
            this.startFollowing(((SchoolSpawnGroupData) groupData).leader);
        } else {
            groupData = new SchoolSpawnGroupData(this);
        }

        return groupData;
    }

    public static class SchoolSpawnGroupData implements SpawnGroupData {
        public final AbstractSchoolingOFish leader;
        public SchoolSpawnGroupData(AbstractSchoolingOFish p_27553_) {
            this.leader = p_27553_;
        }
    }
}