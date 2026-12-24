package thebetweenlands.common.item;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import thebetweenlands.common.registries.BlockRegistry;

public final class ItemDraeton extends Item {
    public ItemDraeton() {
        super(new Properties().stacksTo(1));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        var player = context.getPlayer();
        if (player == null || context.getClickedFace() != Direction.UP) return InteractionResult.PASS;
        var level = context.getLevel();
        if (level.isClientSide) return InteractionResult.SUCCESS;
        var entity = BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("draeton")).create(level);
        if (entity == null) return InteractionResult.FAIL;
        var hit = context.getClickLocation();
        entity.moveTo(hit.x, hit.y, hit.z, player.getYRot(), 0);
        if (!level.noCollision(entity, entity.getBoundingBox().inflate(1, 0, 1).expandTowards(0, 3, 0))
                || !level.addFreshEntity(entity)) return InteractionResult.FAIL;
        context.getItemInHand().shrink(1);
        player.awardStat(Stats.ITEM_USED.get(this));
        return InteractionResult.CONSUME;
    }
}
