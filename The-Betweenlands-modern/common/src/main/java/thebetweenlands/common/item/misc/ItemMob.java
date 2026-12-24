package thebetweenlands.common.item.misc;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.mobs.EntityTinySludgeWormHelper;
import thebetweenlands.common.registries.BlockRegistry;

public class ItemMob extends Item {
    private final String species;

    public ItemMob(String species) {
        super(new Properties().stacksTo(1));
        this.species = species;
    }

    public ItemStack capture(LivingEntity entity) {
        ItemStack stack = new ItemStack(this);
        CompoundTag tag = entity.saveWithoutId(new CompoundTag());
        tag.putString("id", BlockRegistry.id(species).toString());
        CustomData.update(DataComponents.CUSTOM_DATA, stack, data -> data.put("Entity", tag));
        if (entity.hasCustomName()) stack.set(DataComponents.CUSTOM_NAME, entity.getCustomName());
        return stack;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        var level = context.getLevel();
        if (level.getDifficulty() == Difficulty.PEACEFUL) return InteractionResult.FAIL;
        var stack = context.getItemInHand();
        var pos = context.getClickedPos().relative(context.getClickedFace());
        if (!level.isClientSide) {
            var entity = BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id(species)).create(level);
            if (entity == null) return InteractionResult.FAIL;
            var tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getCompound("Entity");
            if (!tag.isEmpty()) entity.load(tag);
            entity.setPos(Vec3.atBottomCenterOf(pos));
            if (entity instanceof EntityTinySludgeWormHelper helper && helper.getOwnerId() == null && context.getPlayer() != null) {
                helper.setOwnerId(context.getPlayer().getUUID());
            }
            if (!level.noCollision(entity) || !level.addFreshEntity(entity)) return InteractionResult.FAIL;
            stack.consume(1, context.getPlayer());
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
