package thebetweenlands.common.inventory.slot;

import java.util.function.Predicate;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.ItemRegistry;

public class SlotDruidAltar extends Slot {
    private final Predicate<ItemStack> ingredient;

    public SlotDruidAltar(Container inventory, int slot, int x, int y, Predicate<ItemStack> ingredient) {
        super(inventory, slot, x, y);
        this.ingredient = ingredient;
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return getContainerSlot() >= 1 && getContainerSlot() <= 4
                && ((stack.is(ItemRegistry.SWAMP_TALISMAN.get()) && LegacyItem.metadata(stack) >= 1
                && LegacyItem.metadata(stack) <= 4) || ingredient.test(stack));
    }
}
