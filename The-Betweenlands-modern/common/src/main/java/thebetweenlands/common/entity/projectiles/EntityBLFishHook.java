package thebetweenlands.common.entity.projectiles;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelObject;
import thebetweenlands.common.entity.mobs.EntityAnadia;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityBLFishHook extends EntityModelObject {
    private static final EntityDataAccessor<Integer> ANGLER = SynchedEntityData.defineId(EntityBLFishHook.class, EntityDataSerializers.INT);

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ANGLER, -1);
    }

    private boolean baited;
    private boolean bobbing;

    public EntityBLFishHook(EntityType<? extends EntityBLFishHook> type, Level level) {
        super(type, level, "betweenlands_fish_hook");
    }

    public boolean getBaited() { return baited; }
    public void setBaited(boolean value) { baited = value; }

    public Player getAngler() {
        return level().getEntity(entityData.get(ANGLER)) instanceof Player player ? player : null;
    }

    public void shoot(Player angler) {
        entityData.set(ANGLER, angler.getId());
        float yaw = angler.getYRot() * Mth.DEG_TO_RAD;
        float pitch = angler.getXRot() * Mth.DEG_TO_RAD;
        double x = -Mth.sin(yaw);
        double y = Mth.clamp(-Math.tan(pitch), -5, 5);
        double z = Mth.cos(yaw);
        setPos(angler.getEyePosition().add(x * 0.3, 0, z * 0.3));
        double speed = 0.6 / Math.sqrt(1 + y * y) + 0.5;
        setDeltaMovement(x * (speed + random.nextGaussian() * 0.0045),
                y * (speed + random.nextGaussian() * 0.0045), z * (speed + random.nextGaussian() * 0.0045));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) return;
        Player angler = getAngler();
        if (angler == null || !angler.isAlive() || !angler.isHolding(ItemRegistry.WEEDWOOD_FISHING_ROD.get())
                || (int) distanceTo(angler) > 32) {
            discard();
            return;
        }
        if (isPassenger()) return;
        Vec3 motion = getDeltaMovement();
        if (isInWater() && !bobbing) {
            setDeltaMovement(motion.multiply(0.3, 0.2, 0.3));
            bobbing = true;
            return;
        }
        if (bobbing) {
            double depth = getY() + motion.y - getBlockY() - level().getFluidState(blockPosition()).getHeight(level(), blockPosition());
            if (Math.abs(depth) < 0.01) depth += Math.signum(depth) * 0.1;
            motion = motion.multiply(0.9, 1, 0.9).add(0, -depth * random.nextFloat() * 0.2, 0);
        }
        if (!isInWater()) motion = motion.add(0, -0.03, 0);
        setDeltaMovement(motion);
        move(MoverType.SELF, motion);
        setDeltaMovement(getDeltaMovement().scale(0.92));
    }

    public int handleHookRetraction() {
        Player angler = getAngler();
        if (angler == null) return 0;
        Vec3 pull = angler.position().subtract(position());
        if (getVehicle() instanceof EntityAnadia fish) {
            if (fish.getStaminaTicks() > 0) {
                if (!fish.isObstructed()) fish.setStaminaTicks(fish.getStaminaTicks() - 2);
                if (fish.isObstructed()) fish.setEscapeTicks(fish.getEscapeTicks() - 16);
                if (fish.lootState().getBoolean("isTreasureFish") && fish.isObstructedTreasure()) {
                    if (!fish.lootState().getBoolean("isTreasureUnlocked")) {
                        playSound(SoundRegistry.ANADIA_TREASURE_COLLECTED, 0.25F, 1);
                    }
                    fish.lootState().putBoolean("isTreasureUnlocked", true);
                }
                if (fish.getStaminaTicks() % 40 == 0) angler.causeFoodExhaustion(8);
            }
            fish.push(pull.scale(0.045 - fish.getStrengthMods() * 0.005));
            return Math.round(fish.getStrengthMods());
        }
        push(pull.scale(0.06));
        return onGround() ? 2 : 1;
    }

    @Override
    public boolean shouldBeSaved() {
        return false;
    }
}
