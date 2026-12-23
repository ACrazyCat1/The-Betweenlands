package thebetweenlands.common.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import thebetweenlands.common.entity.mobs.EntityChiromawTame;
import thebetweenlands.common.registries.BlockRegistry;

public final class ItemChiromawTame extends Item {
    private final boolean lightning;

    public ItemChiromawTame(boolean lightning) {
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
            var pet = (EntityChiromawTame) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("chiromaw_tame")).create(level);
            pet.setLightning(lightning);
            var data = stack.get(DataComponents.CUSTOM_DATA);
            if (data != null) {
                var stored = data.copyTag().getCompound("Entity");
                if (stored.contains("Health")) pet.setHealth(stored.getFloat("Health"));
                if (stored.contains("Variant")) pet.setLightning(stored.getInt("Variant") == 1);
            }
            if (stack.has(DataComponents.CUSTOM_NAME)) pet.setCustomName(stack.getHoverName());
            pet.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, player.getYRot(), 0);
            if (!level.noCollision(pet)) return InteractionResult.FAIL;
            pet.tame(player);
            if (!level.addFreshEntity(pet)) return InteractionResult.FAIL;
            stack.consume(1, player);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
