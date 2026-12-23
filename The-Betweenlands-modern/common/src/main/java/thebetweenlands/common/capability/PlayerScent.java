package thebetweenlands.common.capability;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

/** Absolute level times, including time spent offline. Immunity masks new exposure without erasing it. */
public final class PlayerScent {
    public interface Holder {
        PlayerScent betweenlands$scent();
    }

    private long smellUntil = -1;
    private long immuneUntil = -1;
    private long infestationUntil = -1;

    public static PlayerScent of(Player player) {
        return ((Holder) player).betweenlands$scent();
    }

    public static boolean smelly(LivingEntity entity) {
        return entity instanceof Player player && of(player).smellsAt(player.level().getGameTime());
    }

    public static boolean ignoresInfestation(LivingEntity entity) {
        return entity instanceof Player player && of(player).infestationUntil > player.level().getGameTime();
    }

    private boolean smellsAt(long now) {
        return smellUntil > now && immuneUntil <= now;
    }

    public void expose(long now) {
        if (!smellsAt(now)) smellUntil = Math.max(smellUntil, now + 24000);
    }

    public boolean fumigate(long now) {
        if (!smellsAt(now)) return false;
        smellUntil = -1;
        immuneUntil = Math.max(immuneUntil, now + 600);
        return true;
    }

    public void drinkPheromones(long now) {
        if (infestationUntil <= now) infestationUntil = now + 2400;
    }

    public void save(CompoundTag player) {
        CompoundTag tag = new CompoundTag();
        tag.putLong("smellyTime", smellUntil);
        tag.putLong("immunityTime", immuneUntil);
        tag.putLong("infestationImmunityTime", infestationUntil);
        player.put("thebetweenlands:player_scent", tag);
    }

    public void load(CompoundTag player) {
        CompoundTag tag = player.getCompound("thebetweenlands:player_scent");
        smellUntil = tag.getLong("smellyTime");
        immuneUntil = tag.getLong("immunityTime");
        infestationUntil = tag.getLong("infestationImmunityTime");
    }
}
