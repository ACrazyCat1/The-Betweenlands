package thebetweenlands.common.inventory.slot;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import thebetweenlands.common.registries.ItemRegistry;

public class SlotPestle extends Slot {
    public SlotPestle(Container inventory, int slot, int x, int y) {
        super(inventory, slot, x, y);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return stack.is(ItemRegistry.PESTLE.get());
    }

    public static void deactivate(ItemStack stack) {
        if (stack.is(ItemRegistry.PESTLE.get()) && stack.has(DataComponents.CUSTOM_DATA)) {
            CustomData.update(DataComponents.CUSTOM_DATA, stack, data -> data.putBoolean("active", false));
        }
    }

    @Override
    public void onTake(Player player, ItemStack stack) {
        deactivate(stack);
        super.onTake(player, stack);
    }
}
