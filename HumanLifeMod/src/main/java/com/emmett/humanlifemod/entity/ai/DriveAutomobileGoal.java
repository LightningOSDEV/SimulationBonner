
package com.emmett.humanlifemod.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.fml.ModList;

import java.util.EnumSet;

public class DriveAutomobileGoal extends Goal {
    private static final TagKey<Block> ASPHALT_LINE =
            TagKey.create(net.minecraft.core.registries.Registries.BLOCK, new ResourceLocation("traffic_plus", "asphaltwhitecenterl"));

    private final Mob mob;
    private final double speed;
    private final int scan;
    private boolean active = false;

    public DriveAutomobileGoal(Mob mob, double speed, int scanRadius) {
        this.mob = mob;
        this.speed = speed;
        this.scan = scanRadius;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (!ModList.get().isLoaded("automobility")) return false;
        if (mob.getRandom().nextFloat() > 0.02f) return false; // rare
        return findNearestLine(mob.level(), mob.blockPosition(), scan) != null;
    }

    @Override
    public void start() {
        active = true;
        // TODO: find nearest Automobility automobile and mount it.
        // This is left as integration hook to avoid hard dependency in compile.
    }

    @Override
    public boolean canContinueToUse() {
        return active;
    }

    @Override
    public void stop() {
        active = false;
    }

    @Override
    public void tick() {
        // While mounted, steer along the asphalt line (stubbed as walking for now)
        BlockPos target = findNearestLine(mob.level(), mob.blockPosition(), scan);
        if (target != null) {
            mob.getNavigation().moveTo(target.getX() + 0.5, target.getY(), target.getZ() + 0.5, speed);
        } else {
            active = false;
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
}
