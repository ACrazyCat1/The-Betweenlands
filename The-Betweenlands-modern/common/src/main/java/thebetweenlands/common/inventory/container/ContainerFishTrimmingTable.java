package thebetweenlands.common.inventory.container;

import java.util.List;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.inventory.slot.SlotOutput;
import thebetweenlands.common.inventory.slot.SlotRestrictionListNoMeta;
import thebetweenlands.common.inventory.slot.SlotRestrictionNoMeta;
import thebetweenlands.common.registries.SoundRegistry;

public final class ContainerFishTrimmingTable extends BetweenlandsMenu {
    private static final String[] PARTS = {"headItem", "bodyItem", "tailItem"};

    private final Inventory inventory;

    public ContainerFishTrimmingTable(MenuType<?> type, int id, Inventory inventory, Container contents) {
        super(type, id, contents, 6);
        this.inventory = inventory;
        var inputs = List.of(new ItemStack(ItemRegistry.ANADIA.get()), new ItemStack(ItemRegistry.SILT_CRAB.get()),
                new ItemStack(ItemRegistry.BUBBLER_CRAB.get()));
        addSlot(new SlotRestrictionListNoMeta(contents, 0, 80, 27, inputs, 1));
        for (int i = 1; i <= 4; i++) {
            addSlot(new SlotOutput(contents, i, i == 4 ? 8 : 8 + i * 36, i == 4 ? 113 : 77) {
                @Override
                public void onTake(Player player, ItemStack stack) {
                    if (getContainerSlot() == 4) {
                        for (int part = 1; part <= 3; part++) contents.setItem(part, ItemStack.EMPTY);
                    } else {
                        // All viewers share these outputs. Recompute the alternative from the remaining parts.
                        int remaining = 0;
                        for (int part = 1; part <= 3; part++) remaining += contents.getItem(part).getCount();
                        int excess = contents.getItem(4).getCount() - remaining;
                        if (excess > 0) contents.removeItem(4, excess);
                    }
                    super.onTake(player, stack);
                }
            });
        }
        addSlot(new SlotRestrictionNoMeta(contents, 5, 152, 113, new ItemStack(ItemRegistry.BONE_AXE.get()), 1));
        playerSlots(inventory, 8, 145);
    }

    @Override
    protected boolean toMenu(ItemStack stack, int index) {
        if (slots.get(0).mayPlace(stack) && stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY)
                .copyTag().contains("Entity")) return moveItemStackTo(stack, 0, 1, false);
        return moveItemStackTo(stack, 5, 6, false);
    }

    private static ItemStack remains(int count) {
        return LegacyItem.setMetadata(new ItemStack(ItemRegistry.ITEMS_MISC.get(), count), 56);
    }

    public ItemStack preview(int output) {
        var input = contents.getItem(0);
        var entity = input.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getCompound("Entity");
        if (entity.isEmpty()) return ItemStack.EMPTY;
        boolean fish = input.is(ItemRegistry.ANADIA.get());
        if (fish && entity.contains("rottingTime") && entity.getByte("fishColour") != 0
                && entity.getLong("rottingTime") <= inventory.player.level().getGameTime()) return remains(1);
        String key = fish ? PARTS[output - 1] : "item" + output;
        return ItemStack.parseOptional(inventory.player.registryAccess(), entity.getCompound(key));
    }

    @Override
    public boolean clickMenuButton(Player player, int button) {
        if (button != 0 || !(player instanceof ServerPlayer server) || !stillValid(player)
                || !getSlot(0).mayPlace(contents.getItem(0)) || !contents.getItem(5).is(ItemRegistry.BONE_AXE.get())) return false;
        for (int i = 1; i <= 4; i++) if (!contents.getItem(i).isEmpty()) return false;
        int count = 0;
        for (int part = 1; part <= 3; part++) {
            var result = preview(part);
            getSlot(part).set(result);
            count += result.getCount();
        }
        if (count == 0) return false;
        if (contents.getItem(0).is(ItemRegistry.ANADIA.get())) contents.setItem(4, remains(count));
        contents.getItem(5).hurtAndBreak(1, server.serverLevel(), server, item -> {});
        contents.setItem(0, ItemStack.EMPTY);
        player.level().playSound(null, player.blockPosition(), SoundRegistry.FISH_CHOP, SoundSource.BLOCKS, 1, 1);
        broadcastChanges();
        return true;
    }
}
