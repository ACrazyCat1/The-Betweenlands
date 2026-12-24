package thebetweenlands.common.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import thebetweenlands.common.registries.MenuRegistry;

public final class InventoryItemOpener extends Item {
    private final boolean armor;

    public InventoryItemOpener(int durability, boolean armor) {
        super(new Properties().durability(durability));
        this.armor = armor;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (armor && !player.isShiftKeyDown()) return super.use(level, player, hand);
        if (!level.isClientSide && (!player.isCreative() || player.isShiftKeyDown())) {
            MenuRegistry.open(player, hand, armor);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
