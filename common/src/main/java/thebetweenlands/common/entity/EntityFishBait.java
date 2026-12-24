package thebetweenlands.common.entity;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import thebetweenlands.common.entity.mobs.EntityAnadia;

public class EntityFishBait extends ItemEntity {
    public EntityFishBait(EntityType<? extends EntityFishBait> type, Level level) {
        super(type, level);
        setPickUpDelay(10);
    }

    // The vanilla drop path also creates ordinary ItemEntity instances on all three loaders.
    public static void tickBait(ItemEntity bait) {
        var tag = bait.getItem().getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        int dissolve = tag.contains("dissolve_time") ? tag.getInt("dissolve_time") : 200;
        if (!bait.level().isClientSide) {
            if (bait.tickCount >= dissolve && bait.hasPickUpDelay()) {
                bait.discard();
                return;
            }
            bait.setNoGravity(bait.isInWater());
            bait.setGlowingTag(tag.getBoolean("glowing"));
        }
        if (!bait.isInWater()) return;
        int sink = tag.contains("sink_speed") ? tag.getInt("sink_speed") : 3;
        var motion = bait.getDeltaMovement();
        bait.setDeltaMovement(motion.x * 0.9, -sink * 0.02, motion.z * 0.9);
        int range = tag.contains("range") ? tag.getInt("range") : 1;
        if (!bait.level().isClientSide && range >= 1 && bait.hasPickUpDelay()) lureCloseFish(bait, range);
    }

    private static void lureCloseFish(ItemEntity bait, int range) {
        AABB bounds = AABB.ofSize(bait.position(), 0.25, 0.25, 0.25).inflate(range * 0.5);
        for (var fish : bait.level().getEntitiesOfClass(EntityAnadia.class, bounds)) {
            if (fish.isInWater() && fish.hasLineOfSight(bait)) {
                fish.lureToBait(bait);
                break;
            }
        }
    }
}
