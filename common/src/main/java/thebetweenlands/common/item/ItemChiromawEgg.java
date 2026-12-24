package thebetweenlands.common.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import thebetweenlands.common.entity.mobs.EntityChiromawHatchling;
import thebetweenlands.common.registries.BlockRegistry;

public final class ItemChiromawEgg extends Item {
    private final boolean lightning;

    public ItemChiromawEgg(boolean lightning) {
        super(new Properties().stacksTo(1));
        this.lightning = lightning;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        var player = context.getPlayer();
        if (player == null) return InteractionResult.PASS;
        var level = context.getLevel();
        var pos = context.getClickedPos().relative(context.getClickedFace());
        if (!player.mayUseItemAt(pos, context.getClickedFace(), context.getItemInHand())) return InteractionResult.FAIL;
        if (!level.isClientSide) {
            var stack = context.getItemInHand();
            var egg = (EntityChiromawHatchling) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("chiromaw_hatchling")).create(level);
            var data = stack.get(DataComponents.CUSTOM_DATA);
            int progress = data == null ? 0 : data.copyTag().getCompound("Entity").getInt("HatchTick");
            if (stack.has(DataComponents.CUSTOM_NAME)) egg.setCustomName(stack.getHoverName());
            egg.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, player.getYRot(), 0);
            if (!level.noCollision(egg)) return InteractionResult.FAIL;
            egg.place(player, lightning, progress);
            if (!level.addFreshEntity(egg)) return InteractionResult.FAIL;
            stack.consume(1, player);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
