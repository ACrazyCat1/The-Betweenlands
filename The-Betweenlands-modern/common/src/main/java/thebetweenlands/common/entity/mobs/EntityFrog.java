package thebetweenlands.common.entity.mobs;

import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;

public class EntityFrog extends EntityModelMob {
    private int jumpTicks, previousJumpTicks, strokeTicks, ticksOnGround;

    public EntityFrog(EntityType<? extends EntityFrog> type, Level level) {
        super(type, level);
        if (!level.isClientSide) entityData.set(VARIANT, random.nextInt(5));
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.05);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new PanicGoal(this, 1));
        goalSelector.addGoal(1, new RandomStrollGoal(this, 1, 40));
        goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 6));
        goalSelector.addGoal(3, new RandomLookAroundGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        previousJumpTicks = jumpTicks;
        jumpTicks = onGround() || (isInWater() && strokeTicks == 0) ? 0 : jumpTicks + 1;
        if (strokeTicks > 0) strokeTicks--;
        if (level().isClientSide || isNoAi()) return;
        ticksOnGround = onGround() ? ticksOnGround + 1 : 0;
        Path path = getNavigation().getPath();
        if (path == null || path.isDone() || !(onGround() || isInWater())) return;
        Vec3 delta = path.getNextEntityPos(this).subtract(position());
        double length = delta.length();
        if (length <= 0.5) return;
        double scale = Math.min(1, length / 2);
        Vec3 forward = delta.multiply(1, 0, 1).normalize();
        if (isInWater() && strokeTicks == 0) {
            strokeTicks = 20;
            setDeltaMovement(getDeltaMovement().add(forward.scale(0.45 * scale)).add(0, (delta.y < 0 ? -0.2 : 0.2) * scale, 0));
        } else if (!isInWater() && ticksOnGround > 5) {
            setDeltaMovement(getDeltaMovement().add(forward.scale(0.4 * scale)).add(0, 0.4, 0));
            ticksOnGround = 0;
        }
    }

    public float jumpFrame(float partial) {
        return Mth.lerp(partial, previousJumpTicks, jumpTicks);
    }

    @Override
    public void playerTouch(Player player) {
        super.playerTouch(player);
        if (level().isClientSide || variant() != 4 || player.isCreative() || player.isSpectator()) return;
        int seconds = switch (level().getDifficulty()) {
            case EASY -> 4;
            case NORMAL -> 7;
            case HARD -> 10;
            default -> 0;
        };
        if (seconds > 0) player.addEffect(new MobEffectInstance(MobEffects.POISON, seconds * 20));
    }
}
