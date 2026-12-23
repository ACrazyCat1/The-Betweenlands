package thebetweenlands.common.entity.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;

public abstract class EntityWallFace extends EntityModelMob {
    protected BlockPos anchor;
    protected Direction facing = Direction.NORTH;
    protected Direction facingUp = Direction.UP;
    private BlockPos nextAnchor;
    private Direction nextFacing;
    private float movementProgress;

    protected EntityWallFace(EntityType<? extends EntityWallFace> type, Level level) {
        super(type, level);
        setNoGravity(true);
        noPhysics = true;
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (anchor == null) {
            if (tickCount == 1 || tickCount % 20 == 0) findAnchor();
            return;
        }
        if (tickCount % 20 == 0 && !canResideInBlock(anchor, facing)) {
            onAnchorInvalid();
            return;
        }
        if (nextAnchor != null) {
            movementProgress += Math.max(0.025F, Math.min(0.25F, (float) getAttributeValue(Attributes.MOVEMENT_SPEED) * 0.1F));
            if (movementProgress >= 0.5F) {
                anchor = nextAnchor;
                facing = nextFacing;
            }
            if (movementProgress >= 1) {
                movementProgress = 0;
                nextAnchor = null;
            }
            setAnimationValue("Move", movementProgress);
        }
        float offset = 0.55F * Math.abs(1 - movementProgress * 2);
        setPos(Vec3.atCenterOf(anchor).add(Vec3.atLowerCornerOf(facing.getNormal()).scale(offset)).add(0, -getBbHeight() / 2, 0));
        setYRot(facing.toYRot());
        yBodyRot = getYRot();
        setDeltaMovement(Vec3.ZERO);
    }

    @Override
    public boolean isPushable() {
        return false;
    }
    @Override
    public boolean hurt(DamageSource source, float amount) {
        return !source.is(DamageTypes.IN_WALL) && super.hurt(source, amount);
    }

    public boolean isAnchored() {
        return anchor != null;
    }

    protected void onAnchorInvalid() {
        anchor = null;
        findAnchor();
    }

    protected boolean isValidBlockForMovement(BlockPos pos, BlockState state) {
        return state.isSolidRender(level(), pos);
    }

    public boolean canResideInBlock(BlockPos pos, Direction side) {
        return level().hasChunkAt(pos) && isValidBlockForMovement(pos, level().getBlockState(pos))
                && level().getBlockState(pos.relative(side)).getCollisionShape(level(), pos.relative(side)).isEmpty();
    }

    private void findAnchor() {
        for (var pos : BlockPos.withinManhattan(blockPosition(), 1, 1, 1)) {
            for (var side : Direction.values()) {
                if (!canResideInBlock(pos, side)) continue;
                anchor = pos.immutable();
                facing = side;
                return;
            }
        }
    }

    protected boolean moveToAnchor(BlockPos pos, Direction side) {
        if (nextAnchor != null || !canResideInBlock(pos, side)) return false;
        nextAnchor = pos.immutable();
        nextFacing = side;
        return true;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("anchored", isAnchored());
        if (anchor != null) tag.putLong("anchor", anchor.asLong());
        tag.putInt("facing", facing.get3DDataValue());
        tag.putInt("facingUp", facingUp.get3DDataValue());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        anchor = tag.getBoolean("anchored") ? BlockPos.of(tag.getLong("anchor")) : null;
        facing = Direction.from3DDataValue(tag.getInt("facing"));
        facingUp = Direction.from3DDataValue(tag.getInt("facingUp"));
    }
}
