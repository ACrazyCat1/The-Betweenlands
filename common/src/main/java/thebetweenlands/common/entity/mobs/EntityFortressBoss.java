package thebetweenlands.common.entity.mobs;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;
import thebetweenlands.common.world.storage.location.LocationGuarded;
import thebetweenlands.util.RotationMatrix;

public class EntityFortressBoss extends EntityModelMob {
    private static final double ICOSAHEDRON_X = 0.525731112119133606D;
    private static final double ICOSAHEDRON_Z = 0.850650808352039932D;
    public static final double[][] ICOSAHEDRON_VERTICES = new double[][] {{-ICOSAHEDRON_X, 0.0, ICOSAHEDRON_Z}, {ICOSAHEDRON_X, 0.0, ICOSAHEDRON_Z}, {-ICOSAHEDRON_X, 0.0, -ICOSAHEDRON_Z}, {ICOSAHEDRON_X, 0.0, -ICOSAHEDRON_Z},
        {0.0, ICOSAHEDRON_Z, ICOSAHEDRON_X}, {0.0, ICOSAHEDRON_Z, -ICOSAHEDRON_X}, {0.0, -ICOSAHEDRON_Z, ICOSAHEDRON_X}, {0.0, -ICOSAHEDRON_Z, -ICOSAHEDRON_X},
        {ICOSAHEDRON_Z, ICOSAHEDRON_X, 0.0}, {-ICOSAHEDRON_Z, ICOSAHEDRON_X, 0.0}, {ICOSAHEDRON_Z, -ICOSAHEDRON_X, 0.0}, {-ICOSAHEDRON_Z, -ICOSAHEDRON_X, 0.0}
    };
    public static final int[][] ICOSAHEDRON_INDICES = new int[][] {
        {0,4,1}, {0,9,4}, {9,5,4}, {4,5,8}, {4,8,1},
        {8,10,1}, {8,3,10},{5,3,8}, {5,2,3}, {2,7,3},
        {7,10,3}, {7,6,10}, {7,11,6}, {11,0,6}, {0,1,6},
        {6,1,10}, {9,0,11}, {9,11,2}, {9,2,5}, {7,2,11}
    };

    private final ServerBossEvent bossInfo = new ServerBossEvent(getDisplayName(),
            BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.PROGRESS);
    private final Map<UUID, Integer> deflectionDamageCooldowns = new HashMap<>();
    private BlockPos anchor;
    private double anchorRadius = 10;
    private int shields = (1 << 20) - 1;
    private boolean floating = true;
    private int groundTicks;
    private int turretTicks = -1;
    private int groundAttackTicks = -1;
    private int turretStreak = -1;
    private int turretStreakTicks;
    private int wightSpawnTicks = -1;
    private int teleportTicks = -1;
    private int blockadeSpawnTicks = -1;
    private int deathTicks;

    public EntityFortressBoss(EntityType<? extends EntityFortressBoss> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.ATTACK_DAMAGE, 6);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        bossInfo.setProgress(getHealth() / getMaxHealth());
        deflectionDamageCooldowns.values().removeIf(expiry -> expiry <= tickCount);
        if (anchor == null) setAnchor(blockPosition(), 10);
        Vec3 center = getAnchorCenter();
        setAnimationValue("Shields", shields);
        setAnimationValue("ShieldRotation", tickCount);
        if (floating) {
            setDeltaMovement(0, getY() < center.y ? 0.1 : 0, 0);
            if (position().subtract(center).horizontalDistance() > anchorRadius || Math.abs(getY() - center.y) > anchorRadius) {
                playSound(SoundRegistry.FORTRESS_BOSS_TELEPORT, 1, 1);
                setPos(center);
            }
        } else {
            setDeltaMovement(getDeltaMovement().add(0, -0.1, 0));
            if (++groundTicks > 180 && groundAttackTicks > 20) {
                groundTicks = 0;
                setFloating(true);
            }
        }
        List<Player> players = level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(32, 16, 32),
                player -> player.isAlive() && !player.isSpectator());
        if (tickCount % 12 == 0 && players.stream().noneMatch(player ->
                player.position().subtract(center).horizontalDistance() <= anchorRadius + 4
                        && Math.abs(player.getY() - center.y) <= anchorRadius)) heal(1);
        if (players.isEmpty()) return;
        setTarget(players.stream().min(Comparator.comparingDouble(this::distanceToSqr)).orElse(null));
        if (floating && getY() >= center.y) {
            updateSummons();
            if (--teleportTicks <= 0) {
                if (teleportTicks == 0) {
                    playSound(SoundRegistry.FORTRESS_BOSS_TELEPORT, 1, 1);
                    setPos(center.add((random.nextFloat() - 0.5) * 2 * (anchorRadius - 1), 0,
                            (random.nextFloat() - 0.5) * 2 * (anchorRadius - 1)));
                }
                teleportTicks = 140 + random.nextInt(200);
            }
            updateTurrets();
        } else if (!floating && onGround()) {
            if (--groundAttackTicks <= 0) {
                if (groundAttackTicks == 0) shootRing(32, 0, 0.5);
                groundAttackTicks = 40 + random.nextInt(80);
                turretStreak = -1;
                turretTicks = -1;
            }
            setAnimationFlag("GroundAttack", groundAttackTicks < 20);
        }
    }

    public void setAnchor(BlockPos pos, double radius) {
        anchor = pos.immutable();
        anchorRadius = radius;
    }

    public Vec3 getAnchorCenter() {
        return Vec3.atCenterOf(anchor == null ? blockPosition() : anchor);
    }

    public boolean isFloating() {
        return floating;
    }

    public void setFloating(boolean value) {
        floating = value;
        setAnimationFlag("Floating", value);
    }

    private void updateSummons() {
        AABB area = getBoundingBox().inflate(16);
        if (level().getEntitiesOfClass(EntityWight.class, area).isEmpty()
                && level().getEntitiesOfClass(EntityFortressBossSpawner.class, area).isEmpty() && --wightSpawnTicks <= 0) {
            if (wightSpawnTicks == 0) {
                int y = level().getHeight(Heightmap.Types.MOTION_BLOCKING, getBlockX(), getBlockZ());
                if (Math.abs(y - getY()) < anchorRadius) {
                    var spawner = (EntityFortressBossSpawner) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("fortress_boss_spawner")).create(level());
                    if (spawner != null) {
                        spawner.setPos(getBlockX(), y, getBlockZ());
                        spawner.setOwner(this);
                        level().addFreshEntity(spawner);
                    }
                }
            }
            wightSpawnTicks = 160 + random.nextInt(200);
        }
        if (level().getEntitiesOfClass(EntityFortressBossBlockade.class, area).isEmpty() && --blockadeSpawnTicks <= 0) {
            if (blockadeSpawnTicks == 0) {
                int y = level().getHeight(Heightmap.Types.MOTION_BLOCKING, getBlockX(), getBlockZ());
                if (Math.abs(y - getY()) < anchorRadius) {
                    var blockade = (EntityFortressBossBlockade) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("fortress_boss_blockade")).create(level());
                    if (blockade != null) {
                        blockade.setPos(getX(), y, getZ());
                        blockade.setTriangleSize(1.2F + random.nextFloat() * 1.6F);
                        blockade.setOwner(this);
                        blockade.setMaxDespawnTicks(400);
                        level().addFreshEntity(blockade);
                    }
                }
            }
            blockadeSpawnTicks = 190 + random.nextInt(160);
        }
    }

    private void updateTurrets() {
        if (turretStreak <= 0 && getHealth() < getMaxHealth() / 2) {
            if (turretStreak == 0) {
                turretStreakTicks++;
                int frequency = Math.max(1, Mth.floor(15 - 14.0 / 300 * turretStreakTicks));
                if (turretStreakTicks % frequency == 0) {
                    double angle = Math.PI * 2 / 150 * turretStreakTicks;
                    for (int d = 0; d < 2; d++) {
                        spawnTurret(angle + Math.PI * d, anchorRadius, frequency, false);
                        playSound(SoundRegistry.FORTRESS_BOSS_SUMMON_PROJECTILES, 0.25F, 0.3F + 0.7F / 300 * turretStreakTicks);
                    }
                }
                if (turretStreakTicks >= 300) {
                    for (int i = 0; i < 32; i++) spawnTurret(Math.PI * 2 / 32 * i, anchorRadius, 5 + i / 3, false);
                    turretStreak = -1;
                }
            }
            if (turretStreak < 0) {
                turretStreak = 250 + random.nextInt(200);
                turretStreakTicks = 0;
            }
        } else if (--turretTicks <= 0) {
            if (turretTicks == 0) {
                for (int i = 0; i < 9; i++) {
                    if (random.nextInt(3) == 0) spawnTurret(Math.PI * 2 / 9 * i, 8, 40, random.nextInt(2) != 0);
                }
                playSound(SoundRegistry.FORTRESS_BOSS_SUMMON_PROJECTILES, 1, 1);
            }
            turretTicks = 100 + random.nextInt(200);
        } else if (turretStreak > 0) {
            turretStreak--;
        }
    }

    private void spawnTurret(double angle, double radius, int delay, boolean deflectable) {
        var turret = (EntityFortressBossTurret) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("fortress_boss_turret")).create(level());
        if (turret == null) return;
        turret.setOwner(this);
        turret.setPos(getAnchorCenter().add(Math.sin(angle) * radius, 0, Math.cos(angle) * radius));
        turret.setAttackDelay(delay);
        turret.setDeflectable(deflectable);
        level().addFreshEntity(turret);
    }

    private void shootRing(int count, double vertical, double offset) {
        for (int i = 0; i < count; i++) {
            double angle = Math.PI * 2 / count * i;
            var bullet = (EntityFortressBossProjectile) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("fortress_boss_projectile")).create(level());
            if (bullet == null) continue;
            bullet.setPos(getX(), getY() + offset, getZ());
            bullet.setOwner(this);
            bullet.setDeltaMovement(new Vec3(Math.sin(angle), vertical, Math.cos(angle)).normalize().scale(0.8));
            level().addFreshEntity(bullet);
        }
    }

    private int shieldHit(Vec3 pos, Vec3 ray, boolean returned) {
        int removed = 20 - Integer.bitCount(shields);
        float yaw = tickCount * (1 + 6F / 20 * removed);
        float pitch = tickCount * (1.4F + 8F / 20 * removed);
        float roll = tickCount * (1.6F + 10F / 20 * removed);
        return rayTraceShield(shields, position().add(0, 1, 0), yaw, pitch, returned ? yaw : roll, 0.2F, pos, ray, false);
    }

    void onProjectileImpact(EntityFortressBossProjectile bullet) {
        int hit = shieldHit(bullet.position(), bullet.getDeltaMovement().normalize().scale(64), true);
        if (hit >= 0) {
            shields &= ~(1 << hit);
            playSound(SoundRegistry.FORTRESS_BOSS_SHIELD_DOWN, 1, 1);
            shootRing(18, 0, 0);
        } else {
            super.hurt(damageSources().generic(), 10);
        }
        setFloating(false);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return super.hurt(source, amount);
        Entity attacker = source.getDirectEntity();
        if (!isAlive() || attacker == null || level().isClientSide) return false;
        Vec3 ray = (attacker instanceof LivingEntity ? attacker.getLookAngle() : attacker.getDeltaMovement().normalize()).scale(64);
        Vec3 pos = attacker.getEyePosition();
        boolean creative = attacker instanceof Player player && player.isCreative();
        int hit = creative && !attacker.isShiftKeyDown() ? -1 : shieldHit(pos, ray, false);
        if (hit >= 0) {
            if (creative) shields &= ~(1 << hit);
            else if (!deflectionDamageCooldowns.containsKey(attacker.getUUID())) {
                deflectionDamageCooldowns.put(attacker.getUUID(), tickCount + 10);
                attacker.hurt(damageSources().magic(), 2);
                attacker.push(attacker.position().subtract(position()).normalize().scale(0.8));
            }
            return false;
        }
        AABB core = new AABB(-0.5, 0.475, -0.5, 0.5, 1.475, 0.5).move(position());
        return core.clip(pos, pos.add(ray)).isPresent() && super.hurt(source, amount);
    }

    @Override
    protected void tickDeath() {
        if (!(level() instanceof ServerLevel server)) return;
        bossInfo.setProgress(0);
        if (deathTicks == 0) {
            setPos(getAnchorCenter());
            playSound(SoundRegistry.FORTRESS_BOSS_TELEPORT, 1, 1);
            for (EntityWight wight : level().getEntitiesOfClass(EntityWight.class, getBoundingBox().inflate(anchorRadius))) {
                if (wight.position().subtract(position()).horizontalDistance() <= anchorRadius) wight.discard();
            }
        }
        deathTicks++;
        setAnimationValue("ShieldRotation", deathTicks * deathTicks / 9F);
        setAnimationValue("DeathTicks", deathTicks);
        shields = 0;
        for (int i = 0; i < 20; i++) {
            if (i * (130F / 19) > deathTicks) shields |= 1 << i;
        }
        setAnimationValue("Shields", shields);
        if (deathTicks > 100 && deathTicks % 5 == 0) ExperienceOrb.award(server, getBoundingBox().getCenter(), 800);
        if (deathTicks > 130) {
            if (anchor != null) LocationGuarded.clearTower(server, anchor);
            ExperienceOrb.award(server, getBoundingBox().getCenter(), 3000);
            for (int c = 0; c < 4; c++) shootRing(6, (c - 2) / 2.0, 0.5);
            remove(RemovalReason.KILLED);
        }
    }

    public static int rayTraceShield(int shields, Vec3 centerPos, float shieldRotationYaw, float shieldRotationPitch, float shieldRotationRoll, float shieldExplosion, Vec3 pos, Vec3 ray, boolean back) {
        int shieldIndex = -1;
        double centroidX = 0;
        double centroidY = 0;
        double centroidZ = 0;

        RotationMatrix rotationMatrix = new RotationMatrix();
        rotationMatrix.setRotations((float)Math.toRadians(-shieldRotationPitch), (float)Math.toRadians(-shieldRotationYaw), (float)Math.toRadians(-shieldRotationRoll));

        //Transform position and ray to local space
        pos = rotationMatrix.transformVec(pos, centerPos);
        ray = rotationMatrix.transformVec(ray, new Vec3(0, 0, 0));

        for(int i = 0; i <= 19; i++) {
            if((shields & (1 << i)) == 0) {
                continue;
            }
            double v3[] = ICOSAHEDRON_VERTICES[ICOSAHEDRON_INDICES[i][0]];
            double v2[] = ICOSAHEDRON_VERTICES[ICOSAHEDRON_INDICES[i][1]];
            double v1[] = ICOSAHEDRON_VERTICES[ICOSAHEDRON_INDICES[i][2]];
            double centerX = (v1[0]+v2[0]+v3[0])/3;
            double centerY = (v1[1]+v2[1]+v3[1])/3;
            double centerZ = (v1[2]+v2[2]+v3[2])/3;
            double len = Math.sqrt(centerX*centerX + centerY*centerY + centerZ*centerZ);
            double a = len + shieldExplosion;
            Vec3 center = new Vec3(centerX, centerY, centerZ);
            centerX += centerPos.x;
            centerY += centerPos.y;
            centerZ += centerPos.z;
            Vec3 vert1Exploded = new Vec3(v1[0], v1[1], v1[2]);
            double b = vert1Exploded.dot(center);
            double d = a * Math.tan(b);
            double vertexExplode = Math.sqrt(a*a + d*d) - 1;
            Vec3 v1Normalized = new Vec3(v1[0], v1[1], v1[2]).normalize();
            Vec3 v2Normalized = new Vec3(v2[0], v2[1], v2[2]).normalize();
            Vec3 v3Normalized = new Vec3(v3[0], v3[1], v3[2]).normalize();
            Vec3 vert1 = new Vec3(v1[0]+v1Normalized.x*vertexExplode, v1[1]+v1Normalized.y*vertexExplode, v1[2]+v1Normalized.z*vertexExplode);
            Vec3 vert2 = new Vec3(v2[0]+v2Normalized.x*vertexExplode, v2[1]+v2Normalized.y*vertexExplode, v2[2]+v2Normalized.z*vertexExplode);
            Vec3 vert3 = new Vec3(v3[0]+v3Normalized.x*vertexExplode, v3[1]+v3Normalized.y*vertexExplode, v3[2]+v3Normalized.z*vertexExplode);
            vert1 = vert1.add(centerPos);
            vert2 = vert2.add(centerPos);
            vert3 = vert3.add(centerPos);
            Vec3 normal = vert2.subtract(vert1).cross(vert3.subtract(vert1));

            if(rayTraceTriangle(pos, ray, vert1, vert2, vert3) && (back || normal.normalize().dot(ray.normalize()) < Math.cos(Math.toRadians(90)))) {
                double dx = centerX - pos.x;
                double dy = centerY - pos.y;
                double dz = centerZ - pos.z;
                double pdx = centroidX - pos.x;
                double pdy = centroidY - pos.y;
                double pdz = centroidZ - pos.z;
                if(shieldIndex == -1 || (Math.sqrt(dx*dx+dy*dy+dz*dz) < Math.sqrt(pdx*pdx+pdy*pdy+pdz*pdz))) {
                    shieldIndex = i;
                    centroidX = centerX;
                    centroidY = centerY;
                    centroidZ = centerZ;
                }
            }
        }

        return shieldIndex;
    }

    public static boolean rayTraceTriangle(Vec3 pos, Vec3 ray, Vec3 v0, Vec3 v1, Vec3 v2) {
        final double epsilon = 0.00001;
        Vec3 diff1 = v1.subtract(v0);
        Vec3 diff2 = v2.subtract(v0);
        Vec3 rayCross = ray.cross(diff2);
        double angleDifference = diff1.dot(rayCross);
        if (angleDifference > -epsilon && angleDifference < epsilon)
            return false;
        double f = 1.0D / angleDifference;
        Vec3 s = pos.subtract(v0);
        double u = f * (s.dot(rayCross));
        if (u < 0.0 || u > 1.0) {
            return false;
        }
        Vec3 q = s.cross(diff1);
        double v = f * ray.dot(q);
        if (v < 0.0 || u + v > 1.0) {
            return false;
        }
        double t = f * diff2.dot(q);
        if (1 - t > epsilon) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bossInfo.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bossInfo.removePlayer(player);
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (anchor != null) {
            tag.putDouble("anchorX", anchor.getX());
            tag.putDouble("anchorY", anchor.getY());
            tag.putDouble("anchorZ", anchor.getZ());
        }
        tag.putInt("shields", shields);
        tag.putDouble("anchorRadius", anchorRadius);
        tag.putBoolean("floating", floating);
        tag.putInt("groundTicks", groundTicks);
        tag.putInt("turretTicks", turretTicks);
        tag.putInt("groundAttackTicks", groundAttackTicks);
        tag.putInt("turretStreak", turretStreak);
        tag.putInt("turretStreakTicks", turretStreakTicks);
        tag.putInt("wightSpawnTicks", wightSpawnTicks);
        tag.putInt("teleportTicks", teleportTicks);
        tag.putInt("blockadeSpawnTicks", blockadeSpawnTicks);
        tag.putInt("deathTicks", deathTicks);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("anchorX")) anchor = BlockPos.containing(tag.getDouble("anchorX"), tag.getDouble("anchorY"), tag.getDouble("anchorZ"));
        if (tag.contains("shields")) shields = tag.getInt("shields");
        if (tag.contains("anchorRadius")) anchorRadius = tag.getDouble("anchorRadius");
        if (tag.contains("floating")) floating = tag.getBoolean("floating");
        if (tag.contains("groundTicks")) groundTicks = tag.getInt("groundTicks");
        if (tag.contains("turretTicks")) turretTicks = tag.getInt("turretTicks");
        if (tag.contains("groundAttackTicks")) groundAttackTicks = tag.getInt("groundAttackTicks");
        if (tag.contains("turretStreak")) turretStreak = tag.getInt("turretStreak");
        if (tag.contains("turretStreakTicks")) turretStreakTicks = tag.getInt("turretStreakTicks");
        if (tag.contains("wightSpawnTicks")) wightSpawnTicks = tag.getInt("wightSpawnTicks");
        if (tag.contains("teleportTicks")) teleportTicks = tag.getInt("teleportTicks");
        if (tag.contains("blockadeSpawnTicks")) blockadeSpawnTicks = tag.getInt("blockadeSpawnTicks");
        if (tag.contains("deathTicks")) deathTicks = tag.getInt("deathTicks");
    }
}
