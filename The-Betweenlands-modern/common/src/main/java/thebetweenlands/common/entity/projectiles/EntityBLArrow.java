package thebetweenlands.common.entity.projectiles;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.mobs.EntityTinySludgeWormHelper;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public final class EntityBLArrow extends AbstractArrow {
    private boolean worm;
    private boolean barb;
    private boolean lightning;
    private int grounded;

    public EntityBLArrow(EntityType<? extends EntityBLArrow> type, Level level) {
        super(type, level);
    }

    public void setWormArrow() {
        worm = true;
        pickup = Pickup.ALLOWED;
        setPickupItemStack(new ItemStack(ItemRegistry.SLUDGE_WORM_ARROW.get()));
    }

    @Override
    protected void doPostHurtEffects(LivingEntity victim) {
        super.doPostHurtEffects(victim);
        if (!worm || level().isClientSide) return;
        var helper = (EntityTinySludgeWormHelper) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("tiny_sludge_worm_helper")).create(level());
        if (helper == null) return;
        helper.moveTo(getX(), getY(), getZ(), getYRot(), getXRot());
        if (getOwner() instanceof Player player) helper.setOwnerId(player.getUUID());
        if (helper.canAttack(victim)) helper.setTarget(victim);
        level().addFreshEntity(helper);
        discard();
    }

    public void launch(LivingEntity shooter, LivingEntity target, boolean electric) {
        setOwner(shooter);
        setPos(shooter.getX(), shooter.getEyeY() - 0.1, shooter.getZ());
        barb = true;
        lightning = electric;
        setSoundEvent(SoundRegistry.CHIROMAW_MATRIARCH_BARB_HIT);
        var velocity = target.getDeltaMovement();
        double dx = target.getX() - shooter.getX();
        double dz = target.getZ() - shooter.getZ();
        shoot(dx + velocity.x, target.getEyeY() - shooter.getY() + shooter.getEyeHeight(), dz + velocity.z, 1.2F, 0);
        float gravity = -0.03F;
        float vertical = 0.35F;
        float apex = -vertical / gravity;
        float fall = (float) (target.getY() + 0.5 - shooter.getY()) - (vertical * apex + 0.5F * gravity * apex * apex);
        if (fall < 0) {
            float time = apex + Mth.sqrt(fall * 2 / gravity);
            dx += (shooter.getRandom().nextFloat() - 0.5F) * 2.2F + velocity.x * time * 0.75;
            dz += (shooter.getRandom().nextFloat() - 0.5F) * 2.2F + velocity.z * time * 0.75;
            setDeltaMovement(dx / time * 1.5, vertical, dz / time * 1.5);
        }
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(ItemRegistry.CHIROMAW_BARB.get());
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && barb && inGround && ++grounded > 100) discard();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Worm", worm);
        tag.putBoolean("Barb", barb);
        tag.putBoolean("Lightning", lightning);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        worm = tag.getBoolean("Worm");
        barb = tag.getBoolean("Barb");
        lightning = tag.getBoolean("Lightning");
    }
}
