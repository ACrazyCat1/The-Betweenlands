package thebetweenlands.common.entity.ai.gecko;

import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.mobs.EntityGecko;

public final class EntityAIGeckoHideFromRain extends EntityAIGeckoHide {
    public EntityAIGeckoHideFromRain(EntityGecko gecko, double speed) {
        super(gecko, speed);
    }

    @Override
    protected boolean shouldFlee() {
        return gecko.level().isRainingAt(gecko.blockPosition());
    }

    @Override
    protected Vec3 getFleeingCausePosition() {
        return null;
    }
}
