package thebetweenlands.common.entity.movement;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.phys.Vec3;

public class FlightMoveHelper extends MoveControl {
    private int cooldown;
    private boolean blocked;

    public FlightMoveHelper(Mob mob) {
        super(mob);
    }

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
        blocked = !isNotColliding(direction, distance);
        if (blocked || distance < 0.01) {
            operation = Operation.WAIT;
            mob.setZza(0);
            return;
        }
        double speed = getFlightSpeed() * mob.getAttributeValue(Attributes.MOVEMENT_SPEED);
        speed *= Math.min(1, distance / (mob.getBbWidth() + speed));
        mob.setDeltaMovement(mob.getDeltaMovement().add(direction.scale(speed)));
        float yaw = (float) Math.toDegrees(Math.atan2(delta.z, delta.x)) - 90;
        mob.setYRot(rotlerp(mob.getYRot(), yaw, 90));
        mob.setSpeed((float) speed);
    }

    protected double getFlightSpeed() {
        return speedModifier;
    }

    protected boolean isNotColliding(Vec3 direction, double distance) {
        return true;
    }
}
