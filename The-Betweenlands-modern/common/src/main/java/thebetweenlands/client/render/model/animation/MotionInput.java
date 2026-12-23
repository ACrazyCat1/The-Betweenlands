package thebetweenlands.client.render.model.animation;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.EntityModelObject;
import thebetweenlands.common.entity.EntityTameableBL;
import thebetweenlands.common.entity.mobs.EntityFrog;

/** Per-frame values shared by the world renderer and the model browser. */
public record MotionInput(String skin, Entity entity, float age, float partial, float swing, float speed,
                          float yaw, float pitch, CompoundTag channels) {
    public static MotionInput of(String skin, Entity entity, float partial) {
        LivingEntity living = entity instanceof LivingEntity mob ? mob : null;
        float yaw = living == null ? 0 : Mth.wrapDegrees(Mth.rotLerp(partial, living.yHeadRotO, living.yHeadRot)
                - Mth.rotLerp(partial, living.yBodyRotO, living.yBodyRot));
        return new MotionInput(skin, entity, entity.tickCount + partial, partial,
                living == null ? 0 : living.walkAnimation.position(partial),
                living == null ? 0 : living.walkAnimation.speed(partial),
                yaw, entity.getViewXRot(partial), channels(entity));
    }

    public static CompoundTag channels(Entity entity) {
        if (entity instanceof EntityModelMob mob) {
            return mob.animation();
        }
        if (entity instanceof EntityTameableBL pet) return pet.animation();
        return entity instanceof EntityModelObject object ? object.animation() : new CompoundTag();
    }

    public float value(String key, float fallback) {
        if (!channels.contains(key, 99)) {
            return fallback;
        }
        float value = channels.getFloat(key);
        return Float.isFinite(value) ? value : fallback;
    }

    public boolean flag(String key) {
        return channels.getBoolean(key);
    }

    public boolean grounded() {
        return entity == null ? speed == 0 : entity.onGround();
    }

    public boolean water() {
        return entity != null && entity.isInWater();
    }

    public boolean riding() {
        return entity != null && entity.isPassenger();
    }

    public boolean ridden() {
        return entity != null && entity.isVehicle();
    }

    public float attack() {
        return value("Attack", entity instanceof LivingEntity mob ? mob.getAttackAnim(partial) : 0);
    }

    public float jumpFrame() {
        return value("JumpTicks", entity instanceof EntityFrog mob ? mob.jumpFrame(partial) : age % 14);
    }

    public float leap() {
        return value("Leap", entity == null || grounded() ? 0 : Mth.clamp(1 - Math.abs((float) entity.getDeltaMovement().y), 0, 1));
    }

    public float verticalSpeed() {
        return entity == null ? 0 : (float) entity.getDeltaMovement().y;
    }

    public int hurtTicks() {
        return entity instanceof LivingEntity mob ? mob.hurtTime : 0;
    }

    public int deathTicks() {
        return (int) value("DeathTicks", entity instanceof LivingEntity mob ? mob.deathTime : 0);
    }
}
