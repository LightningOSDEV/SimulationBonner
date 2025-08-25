
package com.emmett.humanlifemod.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class FollowAsphaltGoal extends Goal {
    private static final TagKey<Block> ASPHALT_LINE =
            TagKey.create(net.minecraft.core.registries.Registries.BLOCK, new ResourceLocation("traffic_plus", "asphaltwhitecenterl"));

    private final Mob mob;
    private final double speed;
    private final int searchRadius;
    private BlockPos currentTarget;

    public FollowAsphaltGoal(Mob mob, double speed, int searchRadius) {
        this.mob = mob;
        this.speed = speed;
        this.searchRadius = searchRadius;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        currentTarget = findNearestLine(mob.level(), mob.blockPosition(), searchRadius);
        return currentTarget != null;
    }

    @Override
    public void start() {
        if (currentTarget != null) {
            mob.getNavigation().moveTo(currentTarget.getX() + 0.5, currentTarget.getY(), currentTarget.getZ() + 0.5, speed);
        }
    }

    @Override
    public boolean canContinueToUse() {
        return currentTarget != null && mob.distanceToSqr(Vec3.atCenterOf(currentTarget)) > 2.0;
    }

    @Override
    public void tick() {
        if (currentTarget == null) return;
        BlockPos next = findNextAlongLine(mob.level(), currentTarget);
        if (next != null && !next.equals(currentTarget)) {
            currentTarget = next;
            mob.getNavigation().moveTo(next.getX() + 0.5, next.getY(), next.getZ() + 0.5, speed);
        }
    }

    private static boolean isLine(Level level, BlockPos pos) {
        BlockState st = level.getBlockState(pos);
        return st.is(ASPHALT_LINE);
    }

    private static BlockPos findNearestLine(Level level, BlockPos origin, int r) {
        BlockPos.MutableBlockPos m = new BlockPos.MutableBlockPos();
        int bestDist = Integer.MAX_VALUE;
        BlockPos best = null;
        for (int dx = -r; dx <= r; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
                for (int dz = -r; dz <= r; dz++) {
                    m.set(origin.getX()+dx, origin.getY()+dy, origin.getZ()+dz);
                    if (isLine(level, m)) {
                        int d = dx*dx + dy*dy + dz*dz;
                        if (d < bestDist) {
                            bestDist = d;
                            best = m.immutable();
                        }
                    }
                }
            }
        }
        return best;
    }

    private static final BlockPos[] OFFSETS = new BlockPos[]{
            new BlockPos(1,0,0), new BlockPos(-1,0,0), new BlockPos(0,0,1), new BlockPos(0,0,-1),
            new BlockPos(1,0,1), new BlockPos(-1,0,1), new BlockPos(1,0,-1), new BlockPos(-1,0,-1)
    };

    private static BlockPos findNextAlongLine(Level level, BlockPos from) {
        for (BlockPos d : OFFSETS) {
            BlockPos n = from.offset(d);
            if (isLine(level, n)) return n;
        }
        return null;
    }
}
