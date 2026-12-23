package thebetweenlands.common.entity.ai;

import java.util.EnumSet;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import thebetweenlands.common.entity.mobs.EntitySwampHag;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityAIWightBuffSwampHag extends Goal {
    protected final PathfinderMob wight;
    private final BooleanSupplier volatileForm;
    private final Consumer<Boolean> setVolatile;
    private final Runnable particles;
    protected EntitySwampHag hag;
    protected int cooldown;

    public EntityAIWightBuffSwampHag(
            PathfinderMob wight, BooleanSupplier volatileForm, Consumer<Boolean> setVolatile, Runnable particles) {
        this.wight = wight;
        this.volatileForm = volatileForm;
        this.setVolatile = setVolatile;
        this.particles = particles;
        cooldown = 10 + wight.level().random.nextInt(20);
        setFlags(EnumSet.of(Flag.TARGET));
    }

    @Override
    public boolean canUse() {
        if (wight.getTarget() == null || wight.isPassenger() || getTargetSwampHag() == null)
            return false;
        if (cooldown <= 0 && wight.level().random.nextInt(20) == 0)
            return true;
        cooldown--;
        return false;
    }

    @Override
    public void start() {
        hag = getTargetSwampHag();
    }

    @Override
    public boolean canContinueToUse() {
        return hag != null && hag.isAlive();
    }

    @Override
    public void stop() {
        wight.getNavigation().stop();
        cooldown = 80 + wight.level().random.nextInt(60);
        if (!wight.isPassenger() && (hag == null || !hag.isAlive()))
            setVolatile.accept(false);
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (hag == null)
            return;
        if (!volatileForm.getAsBoolean()) {
            setVolatile.accept(true);
            particles.run();
            wight.level().playSound(null, wight.getX(), wight.getY(), wight.getZ(), SoundRegistry.WIGHT_ATTACK,
                    net.minecraft.sounds.SoundSource.HOSTILE, 1.6F, 1);
        }
        if (!wight.isPassenger()) {
            if (wight.distanceTo(hag) < 1.75)
                wight.startRiding(hag);
            wight.getLookControl().setLookAt(hag, 10, wight.getMaxHeadXRot());
            wight.getMoveControl().setWantedPosition(hag.getX(), hag.getY(), hag.getZ(), 1);
        }
    }

    protected EntitySwampHag getTargetSwampHag() {
        LivingEntity target = wight.getTarget();
        if (target == null)
            return null;
        EntitySwampHag closest = null;
        for (var candidate :
                wight.level().getEntitiesOfClass(EntitySwampHag.class, wight.getBoundingBox().inflate(16))) {
            if (candidate.getTarget() == target && !candidate.isVehicle() && candidate.distanceTo(wight) <= 16
                    && (closest == null || candidate.distanceTo(target) <= closest.distanceTo(target)))
                closest = candidate;
        }
        return closest;
    }
}
