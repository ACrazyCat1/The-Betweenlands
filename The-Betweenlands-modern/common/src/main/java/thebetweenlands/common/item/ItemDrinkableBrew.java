package thebetweenlands.common.item;

import java.util.List;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import thebetweenlands.common.capability.PlayerScent;
import thebetweenlands.common.registries.ItemRegistry;

public final class ItemDrinkableBrew extends LegacyItem {
    private static final int PHEROMONE_EXTRACT = 2;

    public ItemDrinkableBrew(Properties properties, List<Variant> variants) {
        super(properties, variants.getFirst().translation(), variants, false);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (metadata(player.getItemInHand(hand)) != PHEROMONE_EXTRACT) return super.use(level, player, hand);
        return ItemUtils.startUsingInstantly(level, player, hand);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return metadata(stack) == PHEROMONE_EXTRACT ? 32 : super.getUseDuration(stack, entity);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return metadata(stack) == PHEROMONE_EXTRACT ? UseAnim.DRINK : super.getUseAnimation(stack);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (metadata(stack) != PHEROMONE_EXTRACT || !(entity instanceof Player player)) {
            return super.finishUsingItem(stack, level, entity);
        }
        if (!level.isClientSide) PlayerScent.of(player).drinkPheromones(level.getGameTime());
        var bowl = setMetadata(new ItemStack(ItemRegistry.ITEMS_MISC.get()), 22);
        return ItemUtils.createFilledResult(stack, player, bowl);
    }
}
