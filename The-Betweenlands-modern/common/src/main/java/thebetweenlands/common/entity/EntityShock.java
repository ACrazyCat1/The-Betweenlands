package thebetweenlands.common.entity;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import thebetweenlands.common.herblore.elixir.ElixirEffectRegistry;
import thebetweenlands.common.registries.ItemRegistry;

public class EntityShock extends EntityModelObject {
    private final Set<LivingEntity> targets = new HashSet<>();
    private LivingEntity source;
    private float damage;
    private int jumps, maxJumps;

    public EntityShock(EntityType<? extends EntityShock> type, Level level) {
        super(type, level, "shock");
    }

    public void start(LivingEntity source, LivingEntity hit, float damage, boolean wet) {
        this.source = source;
        setPos(source.position());
        targets.add(hit);
        this.damage = damage;
        maxJumps = (2 + random.nextInt(3)) * (wet ? 2 : 1);
    }

    @Override
    public void tick() {
        super.tick();
        if (!(level() instanceof ServerLevel server)) return;
        if (source == null || jumps >= maxJumps) {
            discard();
            return;
        }
        if (tickCount == 0 || tickCount % 3 != 0) return;
        Set<LivingEntity> next = new HashSet<>();
        for (LivingEntity from : targets) {
            if (from.level() != level() || from.isRemoved()) continue;
            boolean wet = from.isInWaterRainOrBubble() || level().isRainingAt(from.blockPosition().above());
            var nearby = level().getEntitiesOfClass(LivingEntity.class, from.getBoundingBox().inflate(wet ? 6 : 4),
                    e -> !targets.contains(e) && !next.contains(e)
                            && (e.getRootVehicle() == e || !(e.getRootVehicle() instanceof LivingEntity)));
            LivingEntity victim = nearby.stream().min(Comparator.comparingDouble(from::distanceToSqr)).orElse(null);
            if (victim == null) continue;
            next.add(victim);
            var start = from.getBoundingBox().getCenter();
            var delta = victim.getBoundingBox().getCenter().subtract(start);
            for (int i = 0; i < 12; i++) {
                var point = start.add(delta.scale(i / 12.0));
                server.sendParticles(ParticleTypes.ELECTRIC_SPARK, point.x, point.y, point.z, 1, 0.04, 0.04, 0.04, 0);
            }
            boolean blocked = false;
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                var stack = victim.getItemBySlot(slot);
                if (stack.is(ItemRegistry.RUBBER_BOOTS.get())) {
                    stack.hurtAndBreak(2, victim, slot);
                    blocked = true;
                }
            }
            boolean shocked = false;
            if (!blocked) {
                float amount = wet ? 2 * damage : damage;
                shocked = victim.hurt(damageSources().mobAttack(source), amount);
                for (Entity rider : victim.getIndirectPassengers()) {
                    if (rider instanceof LivingEntity living && !targets.contains(living) && next.add(living)) {
                        living.hurt(damageSources().mobAttack(source), amount);
                    }
                }
            }
            if (!shocked) victim.addEffect(new MobEffectInstance(BuiltInRegistries.MOB_EFFECT.getHolderOrThrow(
                    ElixirEffectRegistry.EFFECT_SHOCKED), victim instanceof Player ? 30 : 80));
        }
        targets.addAll(next);
        jumps++;
    }

    @Override public boolean isPickable() { return false; }
    @Override public boolean shouldBeSaved() { return false; }
}
