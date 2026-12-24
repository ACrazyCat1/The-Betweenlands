package thebetweenlands.common.capability.recruitment;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.mobs.EntityFortressBoss;
import thebetweenlands.common.registries.SoundRegistry;

public final class RecruitmentShield {
    private int faces;
    private int rotation;

    public int faces() {
        return faces;
    }

    public int rotation() {
        return rotation;
    }

    public void restore(int mask) {
        faces = mask & 0xFFFFF;
    }

    public void tick(boolean active) {
        if (!active) faces = 0;
        if (faces != 0) rotation++;
    }

    public void charge(RandomSource random) {
        int[] indices = new int[20];
        for (int i = 0; i < indices.length; i++) indices[i] = i;
        for (int i = indices.length; i > 1; i--) {
            int j = random.nextInt(i);
            int swap = indices[i - 1];
            indices[i - 1] = indices[j];
            indices[j] = swap;
        }
        for (int index : indices) {
            if ((faces & (1 << index)) == 0) {
                faces |= 1 << index;
                break;
            }
        }
    }

    public boolean deflect(ServerPlayer player, DamageSource source) {
        if (faces == 0 || !player.isShiftKeyDown()) return false;
        Entity direct = source.getDirectEntity();
        Entity attacker = direct != null ? direct : source.getEntity();
        if (attacker == null || attacker instanceof Player p && p.isCreative() && !p.isShiftKeyDown()) return false;
        Vec3 ray = attacker instanceof LivingEntity ? attacker.getLookAngle() : attacker.getDeltaMovement().normalize();
        Vec3 center = player.position().add(0, 1, 0);
        int removed = 20 - Integer.bitCount(faces);
        float time = (rotation + 1) * 0.5F;
        int hit = EntityFortressBoss.rayTraceShield(faces, center, time * (1 + 0.3F * removed),
                time * (1.4F + 0.4F * removed), time * (1.6F + 0.5F * removed), 0.15F,
                attacker.getEyePosition(), ray.scale(64), false);
        if (hit < 0) return false;
        faces &= ~(1 << hit);
        repel(attacker, center);
        if (source.getEntity() != null && source.getEntity() != attacker) repel(source.getEntity(), center);
        player.level().playSound(null, center.x, center.y, center.z, SoundRegistry.FORTRESS_BOSS_NOPE,
                SoundSource.HOSTILE, 1, 1);
        return true;
    }

    private static void repel(Entity attacker, Vec3 center) {
        attacker.setDeltaMovement(attacker.position().subtract(center).normalize().scale(0.8F));
        attacker.hurtMarked = true;
        attacker.hasImpulse = true;
        attacker.hurt(attacker.damageSources().magic(), 2);
    }
}
