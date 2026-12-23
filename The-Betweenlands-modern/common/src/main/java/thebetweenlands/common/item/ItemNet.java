package thebetweenlands.common.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import thebetweenlands.common.entity.EntityTameableBL;
import thebetweenlands.common.entity.mobs.EntityChiromawHatchling;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.ItemRegistry;

public final class ItemNet extends Item {
    public ItemNet() {
        super(new Properties().durability(32));
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (!target.isAlive()) return InteractionResult.PASS;
        boolean chiromaw = target instanceof EntityTameableBL pet && pet.isOwnedBy(player)
                && BuiltInRegistries.ENTITY_TYPE.getKey(target.getType()).equals(BlockRegistry.id("chiromaw_tame"));
        boolean egg = target instanceof EntityChiromawHatchling baby && baby.variant() == 1;
        if (!egg && !chiromaw && !ItemCritter.canCapture(target)) return InteractionResult.PASS;
        var level = player.level();
        if (!level.isClientSide) {
            ItemStack captured;
            if (target instanceof EntityChiromawHatchling baby) {
                captured = new ItemStack(baby.isElectric() ? ItemRegistry.CHIROMAW_EGG_LIGHTNING.get() : ItemRegistry.CHIROMAW_EGG.get());
                CustomData.update(DataComponents.CUSTOM_DATA, captured, tag -> tag.put("Entity", baby.saveWithoutId(new CompoundTag())));
                if (baby.hasCustomName()) captured.set(DataComponents.CUSTOM_NAME, baby.getCustomName());
            } else if (target instanceof EntityTameableBL pet) {
                captured = new ItemStack(pet.variant() == 1 ? ItemRegistry.CHIROMAW_TAME_LIGHTNING.get()
                        : ItemRegistry.CHIROMAW_TAME.get());
                var data = pet.saveWithoutId(new CompoundTag());
                CustomData.update(DataComponents.CUSTOM_DATA, captured, tag -> tag.put("Entity", data));
                if (pet.hasCustomName()) captured.set(DataComponents.CUSTOM_NAME, pet.getCustomName());
            } else {
                captured = ItemCritter.capture(target);
            }
            target.discard();
            level.addFreshEntity(new ItemEntity(level, player.getX(), player.getY(), player.getZ(), captured));
            stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
