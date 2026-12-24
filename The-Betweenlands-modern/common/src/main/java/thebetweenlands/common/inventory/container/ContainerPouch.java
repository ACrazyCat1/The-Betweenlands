package thebetweenlands.common.inventory.container;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.ItemRegistry;

// The vanilla chest screen matches GuiPouch's texture, rows and player slot positions.
public final class ContainerPouch extends ChestMenu {
    private final ItemStack pouch;

    public static void open(Player player, ItemStack pouch) {
        var title = pouch.getOrDefault(DataComponents.CUSTOM_NAME, Component.translatable("container.bl.lurker_skin_pouch"));
        int rows = Math.clamp(pouch.getDamageValue(), 0, 3) + 1;
        var contents = new SimpleContainer(rows * 9);
        pouch.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY).copyInto(contents.getItems());
        contents.addListener(changed -> pouch.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(contents.getItems())));
        player.openMenu(new SimpleMenuProvider((id, inventory, owner) ->
                new ContainerPouch(id, inventory, pouch, contents, rows), title));
    }

    private ContainerPouch(int id, Inventory inventory, ItemStack pouch, SimpleContainer contents, int rows) {
        super(switch (rows) {
            case 1 -> MenuType.GENERIC_9x1;
            case 2 -> MenuType.GENERIC_9x2;
            case 3 -> MenuType.GENERIC_9x3;
            default -> MenuType.GENERIC_9x4;
        }, id, inventory, contents, rows);
        this.pouch = pouch;
    }

    @Override
    protected Slot addSlot(Slot slot) {
        return super.addSlot(new Slot(slot.container, slot.getContainerSlot(), slot.x, slot.y) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                if (container instanceof Inventory) return getItem() != pouch;
                return stack.getItem().canFitInsideContainerItems() && !stack.is(ItemRegistry.LURKER_SKIN_POUCH.get())
                        && !BuiltInRegistries.ITEM.getKey(stack.getItem()).equals(BlockRegistry.id("fishing_tackle_box"));
            }

            @Override
            public boolean mayPickup(Player player) {
                return getItem() != pouch;
            }
        });
    }

    @Override
    public boolean stillValid(Player player) {
        return !pouch.isEmpty() && (player.getMainHandItem() == pouch || player.getOffhandItem() == pouch);
    }

    @Override
    public void clicked(int slot, int button, ClickType type, Player player) {
        if (type == ClickType.SWAP && player.getInventory().getItem(button) == pouch) return;
        super.clicked(slot, button, type, player);
    }
}
