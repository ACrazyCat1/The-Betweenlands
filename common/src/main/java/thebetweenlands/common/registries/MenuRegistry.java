package thebetweenlands.common.registries;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.flag.FeatureFlags;
import thebetweenlands.common.inventory.InventoryAmphibiousArmor;
import thebetweenlands.common.inventory.InventorySilkBundle;
import thebetweenlands.common.inventory.container.ContainerAmphibiousArmor;
import thebetweenlands.common.inventory.container.ContainerSilkBundle;

// Vanilla opening packets carry the type but no hand. Keep the offhand unambiguous
// when both hands contain inventories of the same kind.
public enum MenuRegistry {
    SILK_BUNDLE(InteractionHand.MAIN_HAND, false),
    SILK_BUNDLE_OFFHAND(InteractionHand.OFF_HAND, false),
    AMPHIBIOUS_ARMOR(InteractionHand.MAIN_HAND, true),
    AMPHIBIOUS_ARMOR_OFFHAND(InteractionHand.OFF_HAND, true);

    public final boolean armor;
    private final InteractionHand hand;
    private MenuType<AbstractContainerMenu> type;

    MenuRegistry(InteractionHand hand, boolean armor) {
        this.hand = hand;
        this.armor = armor;
    }

    public String path() {
        return name().toLowerCase(java.util.Locale.ROOT);
    }

    static void register(WorldgenRegistry.Registrar<MenuType<?>> registrar) {
        for (var menu : values()) {
            registrar.register(menu.path(), () -> menu.type = new MenuType<>(menu::create, FeatureFlags.DEFAULT_FLAGS));
        }
    }

    public MenuType<AbstractContainerMenu> type() {
        return type;
    }

    public AbstractContainerMenu create(int id, Inventory inventory) {
        var stack = inventory.player.getItemInHand(hand);
        if (armor) return new ContainerAmphibiousArmor(type, id, inventory,
                new InventoryAmphibiousArmor(stack, inventory.player.registryAccess()));
        return new ContainerSilkBundle(type, id, inventory, new InventorySilkBundle(stack));
    }

    public static void open(Player player, InteractionHand hand, boolean armor) {
        for (var menu : values()) {
            if (menu.hand == hand && menu.armor == armor) {
                player.openMenu(new SimpleMenuProvider((id, inventory, owner) -> menu.create(id, inventory),
                        player.getItemInHand(hand).getHoverName()));
                return;
            }
        }
    }
}
