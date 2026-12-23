package thebetweenlands.common.entity.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.registries.BlockRegistry;

public class EntityMovingSpawnerHole extends EntityMovingWallFace {
    private int spawnCount = 2 + random.nextInt(3);
    private int spawnCooldown;

    public EntityMovingSpawnerHole(EntityType<? extends EntityMovingSpawnerHole> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.08)
                .add(Attributes.FOLLOW_RANGE, 48);
    }

    @Override
    protected void registerGoals() {
        targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, 0, true, false, null));
        goalSelector.addGoal(0, new AITrackTarget(28));
        goalSelector.addGoal(1, new AISpawnMob(7, 18));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (spawnCooldown > 0) spawnCooldown--;
        if (spawnCount <= 0 && spawnCooldown == 0) discard();
    }

    @Override
    public boolean canResideInBlock(BlockPos pos, Direction side) {
        return side != Direction.UP && super.canResideInBlock(pos, side);
    }

    @Override
    protected boolean isValidBlockForMovement(BlockPos pos, BlockState state) {
        return state.isSolidRender(level(), pos) && state.getDestroySpeed(level(), pos) > 0 && state.is(BlockTags.MINEABLE_WITH_PICKAXE);
    }

    private class AISpawnMob extends Goal {
        private final int minDelay, maxDelay;
        private int delay;

        AISpawnMob(int min, int max) {
            minDelay = min;
            maxDelay = max;
            delay = min + random.nextInt(max - min);
        }

        @Override
        public boolean canUse() {
            return isAnchored() && spawnCount > 0 && spawnCooldown == 0 && getTarget() != null
                    && hasLineOfSight(getTarget()) && --delay <= 0;
        }

        @Override
        public void start() {
            delay = minDelay + random.nextInt(maxDelay - minDelay);
            var worm = (EntitySludgeWorm) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("small_sludge_worm")).create(level());
            worm.setPos(Vec3.atCenterOf(anchor.relative(facing)));
            worm.setTarget(getTarget());
            if (level().addFreshEntity(worm)) {
                spawnCount--;
                spawnCooldown = 40;
            }
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("spawnCount", spawnCount);
        tag.putInt("spawnCooldown", spawnCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("spawnCount")) spawnCount = tag.getInt("spawnCount");
        if (tag.contains("spawnCooldown")) spawnCooldown = tag.getInt("spawnCooldown");
    }
}
