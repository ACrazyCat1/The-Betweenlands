package thebetweenlands.common.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;
import thebetweenlands.common.entity.mobs.EntityGecko;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.EntityRegistry;

public final class ItemCritter extends Item {
    public ItemCritter() {
        super(new Properties().stacksTo(1));
    }

    public static ItemStack capture(EntityGecko gecko) {
        var stack = new ItemStack(BuiltInRegistries.ITEM.get(BlockRegistry.id("critter")));
        var data = new CompoundTag();
        data.putFloat("Health", gecko.getHealth());
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(data));
        if (gecko.hasCustomName()) stack.set(DataComponents.CUSTOM_NAME, gecko.getCustomName());
        return stack;
    }

    public static float health(ItemStack stack) {
        var tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        return tag.contains("Health") ? tag.getFloat("Health") : 12;
    }

    @Override
    public Component getName(ItemStack stack) {
        return EntityRegistry.gecko().getDescription();
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        var level = context.getLevel();
        var stack = context.getItemInHand();
        var pos = context.getClickedPos().relative(context.getClickedFace());
        var gecko = EntityRegistry.gecko().create(level);
        if (gecko == null) return InteractionResult.FAIL;
        gecko.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0, 0);
        if (!level.noCollision(gecko)) return InteractionResult.FAIL;
        if (!level.isClientSide) {
            gecko.setHealth(health(stack));
            gecko.setCustomName(stack.get(DataComponents.CUSTOM_NAME));
            if (!level.addFreshEntity(gecko)) return InteractionResult.FAIL;
            stack.consume(1, context.getPlayer());
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
