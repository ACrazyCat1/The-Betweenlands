package thebetweenlands.common.entity.mobs;

import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.capability.recruitment.Puppet;
import thebetweenlands.common.capability.recruitment.Puppeteer;
import thebetweenlands.common.entity.EntityModelMob;

public class EntityFortressBossBlockade extends EntityModelMob {
    private float triangleSize = 1;
    private float triangleRotation;
    private int despawnTicks;
    private int maxDespawnTicks = 160;

    public EntityFortressBossBlockade(EntityType<? extends EntityFortressBossBlockade> type, Level level) {
        super(type, level);
        setNoGravity(true);
        triangleRotation = random.nextFloat() * 360;
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0)
                .add(Attributes.ATTACK_DAMAGE, 2);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        setDeltaMovement(Vec3.ZERO);
        Entity owner = getOwner();
        if (playerControlled && owner == null || level().getDifficulty() == Difficulty.PEACEFUL || owner != null && !owner.isAlive()) {
            discard();
            return;
        }
        if (++despawnTicks >= maxDespawnTicks) {
            discard();
            return;
        }
        triangleRotation++;
        setAnimationValue("Rotation", triangleRotation - tickCount);
        Vec3[] vertices = getTriangleVertices();
        var bounds = getBoundingBox().inflate(triangleSize * 2, 0, triangleSize * 2);
        if (owner instanceof ServerPlayer controller) {
            for (Mob mob : level().getEntitiesOfClass(Mob.class, bounds)) {
                if (!Puppet.of(mob).belongsTo(controller) || mob.getHealth() * 0.7F <= 5) continue;
                Vec3 origin = new Vec3(mob.getX() - getX(), 1, mob.getZ() - getZ());
                if (!EntityFortressBoss.rayTraceTriangle(origin, new Vec3(0, -2, 0), vertices[0], vertices[1], vertices[2])) continue;
                float health = mob.getHealth();
                float cost = health * 0.3F;
                if (mob.hurt(damageSources().magic(), cost) && health - mob.getHealth() >= cost * 0.5F) {
                    Puppeteer.of(controller).shield().charge(random);
                    maxDespawnTicks = despawnTicks + 8;
                }
            }
            return;
        }
        for (Player player : level().getEntitiesOfClass(Player.class, bounds)) {
            Vec3 origin = new Vec3(player.getX() - getX(), 1, player.getZ() - getZ());
            if (!EntityFortressBoss.rayTraceTriangle(origin, new Vec3(0, -2, 0), vertices[0], vertices[1], vertices[2])) continue;
            float damage = (float) getAttributeValue(Attributes.ATTACK_DAMAGE);
            if (player.hurt(damageSources().magic(), damage) && owner instanceof LivingEntity living
                    && living.getHealth() < living.getMaxHealth() - damage) living.heal(damage * 3);
        }
    }

    private UUID ownerId;
    private boolean playerControlled;

    public void setOwner(Entity owner) {
        playerControlled = owner instanceof Player;
        ownerId = owner == null ? null : owner.getUUID();
    }

    public Entity getOwner() {
        return ownerId != null && level() instanceof ServerLevel server ? server.getEntity(ownerId) : null;
    }

    public void setTriangleSize(float size) {
        triangleSize = size;
        setAnimationValue("TriangleSize", size);
    }

    public void setMaxDespawnTicks(int ticks) {
        maxDespawnTicks = ticks;
    }

    public Vec3[] getTriangleVertices() {
        Vec3[] vertices = new Vec3[3];
        double rot = Math.toRadians(triangleRotation);
        double angle = Math.PI * 2 / 3;
        for (int i = 0; i < 3; i++) {
            double sin = Math.sin(angle * i + rot);
            double cos = Math.cos(angle * i + rot);
            vertices[i] = new Vec3(sin * triangleSize, 0, cos * triangleSize);
        }
        return vertices;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (ownerId != null) tag.putUUID("owner", ownerId);
        tag.putBoolean("playerControlled", playerControlled);
        tag.putFloat("triangleSize", triangleSize);
        tag.putFloat("triangleRotation", triangleRotation);
        tag.putInt("despawnTicks", despawnTicks);
        tag.putInt("maxDespawnTicks", maxDespawnTicks);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        ownerId = tag.hasUUID("owner") ? tag.getUUID("owner") : null;
        playerControlled = tag.getBoolean("playerControlled");
        if (tag.contains("triangleSize")) setTriangleSize(tag.getFloat("triangleSize"));
        if (tag.contains("triangleRotation")) triangleRotation = tag.getFloat("triangleRotation");
        if (tag.contains("despawnTicks")) despawnTicks = tag.getInt("despawnTicks");
        if (tag.contains("maxDespawnTicks")) maxDespawnTicks = tag.getInt("maxDespawnTicks");
    }
}
