package thebetweenlands.common.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import thebetweenlands.common.capability.equipment.EquipmentInventory;

public final class ItemAmuletSlot extends Item {
    public ItemAmuletSlot() {
        super(new Properties().durability(30));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        apply(player, player, hand);
        return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide);
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (!player.isCreative() && !EquipmentItem.acceptsAmulet(player, target)) return InteractionResult.PASS;
        apply(player, target, hand);
        return InteractionResult.sidedSuccess(player.level().isClientSide);
    }

    private void apply(Player player, LivingEntity target, InteractionHand hand) {
        if (player.level().isClientSide) return;
        boolean remove = player.isCreative() && player.isShiftKeyDown();
        if (EquipmentInventory.of(target).changeAmuletSlots(player, remove) && !player.isCreative()) {
            player.getItemInHand(hand).hurtAndBreak(player == target ? 5 : 2, player, LivingEntity.getSlotForHand(hand));
        }
    }
}
