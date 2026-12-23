package thebetweenlands.common.capability.decay;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Difficulty;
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

    private int decayLevel;
    private float decaySaturationLevel = 5;
    private float decayAccelerationLevel;

    public static DecayStats of(Player player) {
        return ((Holder) player).betweenlands$decay();
    }

    public static boolean isDecayEnabled(Player player) {
        return player.level().getDifficulty() != Difficulty.PEACEFUL && !player.getAbilities().invulnerable
                && player.level().dimension().location().equals(BlockRegistry.id("betweenlands"));
    }

    public void addDecayAcceleration(float acceleration) {
        decayAccelerationLevel = Math.min(40, decayAccelerationLevel + acceleration);
    }

    public void tick(Player player) {
        boolean enabled = isDecayEnabled(player);
        if (enabled && decayAccelerationLevel > 4) {
            decayAccelerationLevel -= 4;
            if (decaySaturationLevel > 0) decaySaturationLevel = Math.max(0, decaySaturationLevel - 1);
            else decayLevel = Math.min(20, decayLevel + 1);
        }
        int penalty = enabled ? Math.max(0, (decayLevel - 5) / 2 * 2) : 0;
        var health = player.getAttribute(Attributes.MAX_HEALTH);
        var id = BlockRegistry.id("decay");
        var modifier = health.getModifier(id);
        if (modifier != null && modifier.amount() != -penalty) health.removeModifier(id);
        if (penalty > 0 && !health.hasModifier(id)) {
            health.addTransientModifier(new AttributeModifier(id, -penalty, AttributeModifier.Operation.ADD_VALUE));
            if (player.getHealth() > player.getMaxHealth()) player.setHealth(player.getMaxHealth());
        }
        if (enabled && decayLevel >= 10) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40,
                    decayLevel >= 16 ? 2 : decayLevel >= 13 ? 1 : 0, true, false));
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
