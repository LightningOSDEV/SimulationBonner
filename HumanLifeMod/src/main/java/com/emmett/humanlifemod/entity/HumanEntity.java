
package com.emmett.humanlifemod.entity;

import com.emmett.humanlifemod.entity.ai.DriveAutomobileGoal;
import com.emmett.humanlifemod.entity.ai.FollowAsphaltGoal;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class HumanEntity extends PathfinderMob {

    public HumanEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new FollowAsphaltGoal(this, 1.05D, 16));
        this.goalSelector.addGoal(3, new DriveAutomobileGoal(this, 1.2D, 24));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));
    }
}
