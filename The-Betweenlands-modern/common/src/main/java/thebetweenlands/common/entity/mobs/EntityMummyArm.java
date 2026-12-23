package thebetweenlands.common.entity.mobs;

import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;

public class EntityMummyArm extends EntityModelMob {
    private int spawnTicks, despawnTicks, attackSwing;
    private UUID owner;

    public EntityMummyArm(EntityType<? extends EntityMummyArm> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0)
                .add(Attributes.ATTACK_DAMAGE, 3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (level().isEmptyBlock(blockPosition().below())) {
            discard();
            return;
        }
        Player player = owner == null ? null : level().getPlayerByUUID(owner);
        if (owner != null && (player == null || distanceToSqr(player) > 1024) || despawnTicks >= 150) {
            setHealth(0);
            return;
        }
        if (spawnTicks < 40) {
            setAnimationValue("Spawn", ++spawnTicks / 40F);
            return;
        }
        despawnTicks++;
        if (attackSwing > 0) attackSwing--;
        for (LivingEntity victim : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox())) {
            if (owner == null ? !(victim instanceof Player) : victim == player || victim.getType().getCategory() != MobCategory.MONSTER) continue;
            if (victim instanceof Player p && (p.isCreative() || p.isSpectator())) continue;
            victim.makeStuckInBlock(Blocks.COBWEB.defaultBlockState(), new Vec3(0.25, 0.05, 0.25));
            if (victim.invulnerableTime < 10 && victim.hurt(damageSources().mobAttack(this), 3) && attackSwing == 0) attackSwing = 20;
        }
        setAnimationValue("AttackTicks", attackSwing);
    }

    @Override
    public boolean isPushable() {
        return false;
    }
    public void setPlayerOwner(Player player) {
        owner = player.getUUID();
    }

        @Override
        public void addAdditionalSaveData(CompoundTag tag) {
            super.addAdditionalSaveData(tag);
            if (owner != null) tag.putUUID("OwnerUUID", owner);
            tag.putInt("spawnTicks", spawnTicks);
            tag.putInt("despawnTicks", despawnTicks);
        }

        @Override
        public void readAdditionalSaveData(CompoundTag tag) {
            super.readAdditionalSaveData(tag);
            owner = tag.hasUUID("OwnerUUID") ? tag.getUUID("OwnerUUID") : null;
            if (tag.contains("spawnTicks")) spawnTicks = tag.getInt("spawnTicks");
            if (tag.contains("despawnTicks")) despawnTicks = tag.getInt("despawnTicks");
        }
}
