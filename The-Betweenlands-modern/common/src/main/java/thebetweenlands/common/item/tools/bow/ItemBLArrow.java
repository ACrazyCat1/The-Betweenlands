package thebetweenlands.common.item.tools.bow;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.projectiles.EntityBLArrow;
import thebetweenlands.common.registries.BlockRegistry;

public class ItemBLArrow extends ArrowItem {
    public ItemBLArrow() {
        super(new Properties());
    }

    @Override
    public EntityBLArrow createArrow(Level level, ItemStack ammunition, LivingEntity shooter, ItemStack weapon) {
        var arrow = (EntityBLArrow) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("bl_arrow")).create(level);
        arrow.setOwner(shooter);
        arrow.setPos(shooter.getX(), shooter.getEyeY() - 0.1, shooter.getZ());
        arrow.setWormArrow();
        return arrow;
    }
}
