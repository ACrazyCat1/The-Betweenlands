package thebetweenlands.common.item;

import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import thebetweenlands.common.capability.PlayerScent;
import thebetweenlands.common.capability.mud_walker.MudWalkerCapability;
import thebetweenlands.common.entity.mobs.EntityTinySludgeWormHelper;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.ItemRegistry;

public final class ItemDrinkableBrew extends LegacyItem {
    private static final int PHEROMONE_EXTRACT = 2;
    private static final int SHELL_STOCK = 8;
    private static final int WORM_BREW = 10;

    private static boolean isDrinkable(ItemStack stack) {
        return metadata(stack) == SHELL_STOCK || metadata(stack) == PHEROMONE_EXTRACT || metadata(stack) == WORM_BREW;
    }

    public ItemDrinkableBrew(Properties properties, List<Variant> variants) {
        super(properties, variants.getFirst().translation(), variants, false);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!isDrinkable(player.getItemInHand(hand))) return super.use(level, player, hand);
        return ItemUtils.startUsingInstantly(level, player, hand);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return isDrinkable(stack) ? 32 : super.getUseDuration(stack, entity);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return isDrinkable(stack) ? UseAnim.DRINK : super.getUseAnimation(stack);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!isDrinkable(stack) || !(entity instanceof Player player)) {
            return super.finishUsingItem(stack, level, entity);
        }
        if (!level.isClientSide && metadata(stack) == WORM_BREW) {
            for (int i = 0; i < 4; i++) {
                var helper = (EntityTinySludgeWormHelper) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("tiny_sludge_worm_helper")).create(level);
                if (helper == null) continue;
                helper.moveTo(player.getX(), player.getY() + 1, player.getZ(), player.getYRot(), player.getXRot());
                helper.setOwnerId(player.getUUID());
                level.addFreshEntity(helper);
            }
        } else if (!level.isClientSide && metadata(stack) == SHELL_STOCK) {
            var mudWalker = MudWalkerCapability.of(player);
            if (!mudWalker.isActive()) mudWalker.setActive(400);
        } else if (!level.isClientSide) PlayerScent.of(player).drinkPheromones(level.getGameTime());
        var bowl = setMetadata(new ItemStack(ItemRegistry.ITEMS_MISC.get()), 22);
        return ItemUtils.createFilledResult(stack, player, bowl);
    }
}
