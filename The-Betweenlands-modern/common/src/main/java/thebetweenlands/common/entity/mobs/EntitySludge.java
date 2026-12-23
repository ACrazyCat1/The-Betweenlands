package thebetweenlands.common.entity.mobs;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityModelMob;

public class EntitySludge extends EntityModelMob {
    private boolean groundedLastTick;
    private float squish;
    private float previousSquish;
    private float squishAmount;

    public EntitySludge(EntityType<? extends EntitySludge> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health);
    }

    @Override
    public void tick() {
        super.tick();
        previousSquish = squish;
        squish += (squishAmount - squish) * 0.5F;
        if (onGround() != groundedLastTick) {
            squishAmount = onGround() ? -0.5F : 1F;
        }
        groundedLastTick = onGround();
        squishAmount *= 0.8F;
    }

    public float squish(float partial) {
        return Mth.lerp(partial, previousSquish, squish);
    }
}
