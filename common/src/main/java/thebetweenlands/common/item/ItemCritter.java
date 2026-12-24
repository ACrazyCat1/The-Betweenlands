package thebetweenlands.common.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.EntityRegistry;

public final class ItemCritter extends Item {
    public ItemCritter() {
        super(new Properties().stacksTo(1));
    }

    static boolean canCapture(LivingEntity entity) {
        var id = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
        return entity.getType() == EntityRegistry.gecko() || id.equals(BlockRegistry.id("dragonfly"))
                || id.equals(BlockRegistry.id("firefly"));
    }

    public static ItemStack capture(LivingEntity critter) {
        var stack = new ItemStack(BuiltInRegistries.ITEM.get(BlockRegistry.id("critter")));
        var data = new CompoundTag();
        var entity = new CompoundTag();
        entity.putString("id", BuiltInRegistries.ENTITY_TYPE.getKey(critter.getType()).toString());
        data.put("Entity", entity);
        data.putFloat("Health", critter.getHealth());
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(data));
        if (critter.hasCustomName()) stack.set(DataComponents.CUSTOM_NAME, critter.getCustomName());
        return stack;
    }

    public static float health(ItemStack stack) {
        var tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        return tag.contains("Health") ? tag.getFloat("Health") : 12;
    }

    // Net-caught geckos predate the Entity compound used by the legacy loot tables.
    public static EntityType<?> species(ItemStack stack) {
        var tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        return switch (tag.getCompound("Entity").getString("id")) {
            case "thebetweenlands:firefly" -> BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("firefly"));
            case "thebetweenlands:dragonfly" -> BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("dragonfly"));
            default -> EntityRegistry.gecko();
        };
    }

    public static boolean isGecko(ItemStack stack) {
        return stack.getItem() instanceof ItemCritter && species(stack) == EntityRegistry.gecko();
    }

    @Override
    public Component getName(ItemStack stack) {
        return species(stack).getDescription();
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        var level = context.getLevel();
        var stack = context.getItemInHand();
        var pos = context.getClickedPos().relative(context.getClickedFace());
        var critter = species(stack).create(level);
        if (critter == null) return InteractionResult.FAIL;
        critter.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0, 0);
        if (!level.noCollision(critter)) return InteractionResult.FAIL;
        if (!level.isClientSide) {
            if (critter instanceof LivingEntity mob && stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY)
                    .copyTag().contains("Health")) mob.setHealth(health(stack));
            critter.setCustomName(stack.get(DataComponents.CUSTOM_NAME));
            if (!level.addFreshEntity(critter)) return InteractionResult.FAIL;
            stack.consume(1, context.getPlayer());
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
