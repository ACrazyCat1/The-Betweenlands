package thebetweenlands.common.entity.mobs;

import java.util.UUID;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.registries.BlockRegistry;

public class EntityFortressBossSpawner extends EntityModelMob {
    public int spawnDelay = 40;

    public EntityFortressBossSpawner(EntityType<? extends EntityFortressBossSpawner> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        setDeltaMovement(Vec3.ZERO);
        Entity owner = getOwner();
        if (level().getDifficulty() == Difficulty.PEACEFUL || owner != null && !owner.isAlive()) {
            discard();
            return;
        }
        if (spawnDelay > 0) {
            spawnDelay--;
            return;
        }
        var wight = (EntityWight) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("wight")).create(level());
        if (wight != null) {
            wight.setPos(position());
            wight.setCanTurnVolatile(false);
            wight.getAttribute(Attributes.MAX_HEALTH).setBaseValue(30);
            wight.setHealth(wight.getMaxHealth());
            if (owner instanceof Mob mob) wight.setTarget(mob.getTarget());
            level().addFreshEntity(wight);
        }
        discard();
    }

    private UUID ownerId;

    public void setOwner(Entity owner) {
        ownerId = owner == null ? null : owner.getUUID();
    }

    public Entity getOwner() {
        return ownerId != null && level() instanceof ServerLevel server ? server.getEntity(ownerId) : null;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (ownerId != null) tag.putUUID("owner", ownerId);
        tag.putInt("spawnDelay", spawnDelay);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        ownerId = tag.hasUUID("owner") ? tag.getUUID("owner") : null;
        if (tag.contains("spawnDelay")) spawnDelay = tag.getInt("spawnDelay");
    }
}
