package thebetweenlands.common.entity;

import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class EntityShockwaveBlock extends EntityModelObject {
    private BlockPos origin;
    private UUID owner;
    private double waveStartX, waveStartZ;
    private int jumpDelay;
    private int age;

    public EntityShockwaveBlock(EntityType<? extends EntityShockwaveBlock> type, Level level) {
        super(type, level, "shockwave_block");
    }

    public void setOrigin(BlockPos pos, int delay, double startX, double startZ, Entity source) {
        origin = pos.immutable();
        jumpDelay = delay;
        waveStartX = startX;
        waveStartZ = startZ;
        owner = source.getUUID();
        setPos(Vec3.atBottomCenterOf(pos));
    }

    @Override
    public void tick() {
        super.tick();
        if (!(level() instanceof ServerLevel server)) return;
        if (origin == null || getY() < level().getMinBuildHeight()) {
            discard();
            return;
        }
        if (++age < jumpDelay) return;
        double speed = age == jumpDelay ? 0.25 : getDeltaMovement().y - 0.05;
        if (age > jumpDelay && (getY() <= origin.getY() || onGround() || age >= jumpDelay + 20)) {
            discard();
            return;
        }
        if (getY() + speed <= origin.getY()) {
            setPos(getX(), origin.getY(), getZ());
            setDeltaMovement(Vec3.ZERO);
            return;
        }
        setDeltaMovement(0, speed, 0);
        move(MoverType.SELF, getDeltaMovement());
        if (speed <= 0.1) return;
        Entity source = owner == null ? null : server.getEntity(owner);
        Vec3 dir = new Vec3(getX() - waveStartX, 0, getZ() - waveStartZ).normalize();
        for (var victim : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(0.1))) {
            if (victim != source && victim.hurt(damageSources().thrown(this, source), 10)) {
                victim.setDeltaMovement(dir.x * 1.5, 0.5, dir.z * 1.5);
                victim.hurtMarked = true;
            }
        }
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (origin != null) {
            tag.putInt("originX", origin.getX());
            tag.putInt("originY", origin.getY());
            tag.putInt("originZ", origin.getZ());
        }
        if (owner != null) tag.putUUID("ownerUUID", owner);
        tag.putDouble("waveStartX", waveStartX);
        tag.putDouble("waveStartZ", waveStartZ);
        tag.putInt("jumpDelay", jumpDelay);
        tag.putInt("age", age);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("originX")) origin = new BlockPos(tag.getInt("originX"), tag.getInt("originY"), tag.getInt("originZ"));
        if (tag.hasUUID("ownerUUID")) owner = tag.getUUID("ownerUUID");
        waveStartX = tag.getDouble("waveStartX");
        waveStartZ = tag.getDouble("waveStartZ");
        jumpDelay = tag.getInt("jumpDelay");
        age = tag.getInt("age");
    }
}
