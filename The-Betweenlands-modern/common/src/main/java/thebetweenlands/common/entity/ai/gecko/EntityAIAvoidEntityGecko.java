package thebetweenlands.common.entity.ai.gecko;

import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.mobs.EntityGecko;

public final class EntityAIAvoidEntityGecko extends EntityAIGeckoHide {
    private final float distance;

    public EntityAIAvoidEntityGecko(EntityGecko gecko, float distance, double speed) {
        super(gecko, speed);
        this.distance = distance;
    }

    @Override
    protected boolean shouldFlee() {
        return gecko.level().getNearestPlayer(gecko.getX(), gecko.getY(), gecko.getZ(), distance, true) != null;
    }

    @Override
    protected Vec3 getFleeingCausePosition() {
        // The legacy goal samples fallback paths relative to the gecko itself.
        return gecko.position();
    }
}
