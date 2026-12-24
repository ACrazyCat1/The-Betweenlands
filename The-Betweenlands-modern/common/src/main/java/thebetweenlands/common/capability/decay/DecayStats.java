package thebetweenlands.common.capability.decay;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.GameRules;
import thebetweenlands.common.capability.PlayerScent;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import thebetweenlands.common.registries.BlockRegistry;

public final class DecayStats {
    public interface Holder {
        DecayStats betweenlands$decay();
    }

    public static GameRules.Key<GameRules.BooleanValue> decayRule;
    private int decayLevel;
    private float decaySaturationLevel = 5;
    private float decayAccelerationLevel;

    public static DecayStats of(Player player) {
        return ((Holder) player).betweenlands$decay();
    }

    public static boolean isDecayEnabled(Player player) {
        if (player.level().isClientSide) return of(player).decayLevel >= 0;
        return player.level().getGameRules().getBoolean(decayRule) && !player.isCreative()
                && player.level().getDifficulty() != Difficulty.PEACEFUL && !player.getAbilities().invulnerable
                && player.level().dimension().location().equals(BlockRegistry.id("betweenlands"));
    }

    public void addDecayAcceleration(float acceleration) {
        decayAccelerationLevel = Math.min(40, decayAccelerationLevel + acceleration);
    }

    public int level() {
        return decayLevel;
    }

    public void setLevel(int level, int saturation) {
        decayLevel = level;
        if (saturation >= 0) decaySaturationLevel = saturation;
    }

    public void cure(int amount, float saturation) {
        decayLevel = Math.max(0, decayLevel - amount);
        decaySaturationLevel = Math.min((20 - decayLevel) / 4F, decaySaturationLevel + amount * saturation * 2);
    }

    private static float baseSpeed(Player player) {
        return switch (player.level().getDifficulty()) {
            case PEACEFUL -> 0;
            case EASY -> 0.0025F;
            case NORMAL -> 0.0033F;
            case HARD -> 0.005F;
        };
    }

    public void hurt(Player player) {
        addDecayAcceleration(baseSpeed(player) * 60);
    }

    public void tick(Player player) {
        boolean enabled = isDecayEnabled(player);
        if (!enabled) {
            decayLevel = 0;
            decaySaturationLevel = 1;
        }
        updateHealth(player);
        if (!enabled) return;

        if (decayLevel >= 10) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40,
                    decayLevel >= 16 ? 2 : decayLevel >= 13 ? 1 : 0, true, false, false));
        }
        if (!player.isPassenger() && player.level() instanceof ServerLevel level) {
            float speed = baseSpeed(player) * (PlayerScent.smelly(player) ? 1.5F : 1);
            float acceleration = Math.max(0, player.walkDist - player.walkDistO) * 4 * speed;
            if (BLEnvironmentEventRegistry.isHeavyRain(level) && level.canSeeSky(player.blockPosition())) {
                acceleration += speed;
            }
            if (player.isInWater()) acceleration += speed * 2.75F;
            addDecayAcceleration(acceleration);
        }
        updateAcceleration();
    }

    void updateAcceleration() {
        if (decayAccelerationLevel > 4) {
            decayAccelerationLevel -= 4;
            if (decaySaturationLevel > 0) decaySaturationLevel = Math.max(0, decaySaturationLevel - 1);
            else decayLevel = Math.min(20, decayLevel + 1);
        }
    }

    private void updateHealth(Player player) {
        var health = player.getAttribute(Attributes.MAX_HEALTH);
        var id = BlockRegistry.id("decay");
        var modifier = health.getModifier(id);
        int penalty = Math.max(0, (decayLevel - 5) / 2 * 2);
        if (modifier != null) {
            if (modifier.amount() == -penalty && health.getValue() >= 6) return;
            health.removeModifier(id);
        }
        penalty = Math.min(penalty, (int) health.getValue() - 6);
        if (penalty > 0) {
            health.addTransientModifier(new AttributeModifier(id, -penalty, AttributeModifier.Operation.ADD_VALUE));
            if (player.getHealth() > player.getMaxHealth()) player.setHealth(player.getMaxHealth());
        }
    }

    public void save(CompoundTag tag) {
        tag.putInt("decayLevel", decayLevel);
        tag.putFloat("decaySaturationLevel", decaySaturationLevel);
        tag.putFloat("decayAccelerationLevel", decayAccelerationLevel);
    }

    public void load(CompoundTag tag) {
        if (!tag.contains("decayLevel")) return;
        decayLevel = tag.getInt("decayLevel");
        decaySaturationLevel = tag.getFloat("decaySaturationLevel");
        decayAccelerationLevel = tag.getFloat("decayAccelerationLevel");
    }
}
