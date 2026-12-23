package thebetweenlands.common.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.entity.mobs.EntityGecko;

public final class ItemNet extends Item {
    public ItemNet() {
        super(new Properties().durability(32));
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (!(target instanceof EntityGecko gecko) || !gecko.isAlive()) return InteractionResult.PASS;
        var level = player.level();
        if (!level.isClientSide) {
            var captured = ItemCritter.capture(gecko);
            gecko.discard();
            level.addFreshEntity(new ItemEntity(level, player.getX(), player.getY(), player.getZ(), captured));
            stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
