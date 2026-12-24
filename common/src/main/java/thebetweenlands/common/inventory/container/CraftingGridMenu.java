package thebetweenlands.common.inventory.container;

import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;

abstract class CraftingGridMenu extends BetweenlandsMenu {
    protected final Player player;
    protected final ResultContainer result;
    protected CraftingContainer grid;

    protected CraftingGridMenu(MenuType<?> type, int id, Inventory inventory, Container contents, int size, ResultContainer result) {
        super(type, id, contents, size);
        this.player = inventory.player;
        this.result = result;
    }

    protected void addGrid(CraftingContainer grid, int x, int y, int resultX, int resultY) {
        this.grid = grid;
        addSlot(new ResultSlot(player, grid, result, 0, resultX, resultY));
        for (int i = 0; i < grid.getContainerSize(); i++) {
            addSlot(new Slot(grid, i, x + i % grid.getWidth() * 18, y + i / grid.getWidth() * 18));
        }
    }

    @Override
    public void slotsChanged(Container changed) {
        if (changed != grid || !(player instanceof ServerPlayer server)) return;
        var level = server.serverLevel();
        var input = grid.asCraftInput();
        var match = level.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, input, level);
        var output = ItemStack.EMPTY;
        if (match.isPresent() && result.setRecipeUsed(level, server, match.get())) {
            var crafted = match.get().value().assemble(input, level.registryAccess());
            if (crafted.isItemEnabled(level.enabledFeatures())) output = crafted;
        }
        result.setItem(0, output);
        setRemoteSlot(0, output);
        server.connection.send(new ClientboundContainerSetSlotPacket(containerId, incrementStateId(), 0, output));
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack stack, Slot slot) {
        return slot.container != result && super.canTakeItemForPickAll(stack, slot);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index != 0) return super.quickMoveStack(player, index);
        var slot = slots.get(0);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        var stack = slot.getItem();
        var original = stack.copy();
        if (!toPlayer(stack, 0)) return ItemStack.EMPTY;
        slot.onQuickCraft(stack, original);
        slot.onTake(player, stack);
        if (!stack.isEmpty()) player.drop(stack, false);
        return original;
    }
}
