package thebetweenlands.common.inventory.container;

import java.util.Locale;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.state.BlockState;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.registries.WorldgenRegistry;

public enum StationMenu {
    ANIMATOR(3, 9), SULFUR_FURNACE(4, 3), SULFUR_FURNACE_DUAL(8, 6), BARREL(0, 2),
    CENSER(3, 9), CRAB_POT_FILTER(3, 2), DRUID_ALTAR(5, 1), FISH_TRIMMING_TABLE(6, 0),
    FISHING_TACKLE_BOX(16, 0), MORTAR(4, 1), PURIFIER(3, 2), SMOKING_RACK(7, 7),
    DRAETON_BURNER(1, 2), DRAETON_UPGRADES(6, 1);

    public final int size, fields;
    private MenuType<AbstractContainerMenu> type;

    StationMenu(int size, int fields) {
        this.size = size;
        this.fields = fields;
    }

    public String path() {
        return name().toLowerCase(Locale.ROOT);
    }

    public MenuType<AbstractContainerMenu> type() {
        return type;
    }

    public static void register(WorldgenRegistry.Registrar<MenuType<?>> registrar) {
        for (var kind : values()) {
            registrar.register(kind.path(), () -> kind.type = new MenuType<>(kind::client, FeatureFlags.DEFAULT_FLAGS));
        }
    }

    public static StationMenu forBlock(BlockState state) {
        String name = BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath();
        return switch (name) {
            case "weedwood_barrel", "syrmorite_barrel" -> BARREL;
            case "sulfur_furnace_active" -> SULFUR_FURNACE;
            case "sulfur_furnace_dual_active" -> SULFUR_FURNACE_DUAL;
            default -> valueOf(name.toUpperCase(Locale.ROOT));
        };
    }

    public Component title(BlockState state) {
        return switch (this) {
            case SULFUR_FURNACE_DUAL -> Component.translatable("container.bl.dual_sulfur_furnace");
            case SULFUR_FURNACE, CRAB_POT_FILTER -> Component.translatable("container.bl." + path());
            default -> state.getBlock().getName();
        };
    }

    private AbstractContainerMenu client(int id, Inventory player) {
        if (this == DRAETON_BURNER || this == DRAETON_UPGRADES) {
            return new DraetonInventory(player.player).menu(this, id, player);
        }
        return create(id, player, new StationInventory(this));
    }

    public AbstractContainerMenu create(int id, Inventory player, StationInventory inventory) {
        return switch (this) {
            case ANIMATOR -> new ContainerAnimator(type, id, player, inventory);
            case SULFUR_FURNACE -> new ContainerBLFurnace(type, id, player, inventory, inventory);
            case SULFUR_FURNACE_DUAL -> new ContainerBLDualFurnace(type, id, player, inventory, inventory);
            case BARREL -> new ContainerBarrel(type, id, player, inventory);
            case CENSER -> new ContainerCenser(type, id, player, inventory);
            case CRAB_POT_FILTER -> new ContainerCrabPotFilter(type, id, player, inventory);
            case DRUID_ALTAR -> new ContainerDruidAltar(type, id, player, inventory, stack -> stack.is(ItemTags.SAPLINGS));
            case FISH_TRIMMING_TABLE -> new ContainerFishTrimmingTable(type, id, player, inventory);
            case FISHING_TACKLE_BOX -> new ContainerFishingTackleBox(type, id, player, inventory);
            case MORTAR -> new ContainerMortar(type, id, player, inventory, stack ->
                    stack.is(ItemRegistry.DENTROTHYST_VIAL.get()) || stack.is(ItemRegistry.ASPECT_VIAL.get()));
            case PURIFIER -> new ContainerPurifier(type, id, player, inventory);
            case SMOKING_RACK -> new ContainerSmokingRack(type, id, player, inventory);
            default -> throw new IllegalStateException("Draeton menus require a vehicle");
        };
    }
}
