package thebetweenlands.common.entity.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.ai.EntityAIFlyRandomly;

final class FlightMoveControl extends MoveControl implements EntityAIFlyRandomly.FlightControl {
    private final boolean gasCloud;
    private final boolean wight;
    private int cooldown;
    private boolean blocked;

    FlightMoveControl(Mob mob, String id) {
        super(mob);
        gasCloud = id.equals("gas_cloud");
        wight = id.equals("wight");
    }

    @Override
    public boolean isBlocked() {
        return blocked;
    }

    @Override
    public void tick() {
        if (!hasWanted() || cooldown-- > 0) return;
        cooldown += mob.getRandom().nextInt(5) + 2;
        Vec3 delta = new Vec3(wantedX, wantedY, wantedZ).subtract(mob.position());
        double distance = delta.length();
        Vec3 direction = delta.normalize();
        blocked = gasCloud && !clearCourse(direction, distance);
        if (blocked || distance < 0.01) {
            operation = Operation.WAIT;
            mob.setZza(0);
            return;
        }
        double speed = (wight ? 0.32 : speedModifier) * mob.getAttributeValue(Attributes.MOVEMENT_SPEED);
        speed *= Math.min(1, distance / (mob.getBbWidth() + speed));
        mob.setDeltaMovement(mob.getDeltaMovement().add(direction.scale(speed)));
        float yaw = (float) Math.toDegrees(Math.atan2(delta.z, delta.x)) - 90;
        mob.setYRot(rotlerp(mob.getYRot(), yaw, 90));
        mob.setSpeed((float) speed);
    }

    private boolean clearCourse(Vec3 direction, double distance) {
        var level = mob.level();
        for (int i = 1; i < distance; i++) {
            BlockPos pos = BlockPos.containing(mob.position().add(direction.scale(i)));
            if (!level.hasChunkAt(pos)) return false;
            var state = level.getBlockState(pos);
            if (!state.getFluidState().isEmpty() || mob.getTarget() == null && state.isSolidRender(level, pos)) {
                return false;
            }
        }
        return true;
    }
}
