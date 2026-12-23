package thebetweenlands.common.entity.ai;

import java.util.EnumSet;
import java.util.function.Predicate;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.player.Player;

public class EntityAITargetNonSneaking extends EntityAINearestAttackableTargetNonCreature<Player> {
    public EntityAITargetNonSneaking(PathfinderMob mob, Predicate<LivingEntity> smelly) {
        super(mob, Player.class, 10, true, false, player -> smelly.test(player) || !player.isShiftKeyDown());
        setFlags(EnumSet.noneOf(Flag.class));
    }
}
