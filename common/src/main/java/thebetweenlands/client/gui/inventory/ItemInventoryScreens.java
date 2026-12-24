package thebetweenlands.client.gui.inventory;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.inventory.container.ContainerAmphibiousArmor;

public final class ItemInventoryScreens {
    public static GuiAmphibiousArmor<AbstractContainerMenu> armor(AbstractContainerMenu menu, Inventory inventory, Component title) {
        var armor = ((ContainerAmphibiousArmor) menu).armor;
        return new GuiAmphibiousArmor<>(menu, inventory, title, new GuiAmphibiousArmor.View() {
            public int upgradeSlots() {
                return armor.getContainerSize();
            }

            public float damageFraction(int index) {
                return armor.damageFraction(index);
            }

            public ItemStack filter(int index) {
                return armor.filter(index);
            }
        });
    }
}
