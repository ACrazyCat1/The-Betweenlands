package thebetweenlands.common.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import thebetweenlands.common.capability.PlayerScent;

public final class ItemMobAnadia extends Item {
    public ItemMobAnadia() {
        super(new Properties().stacksTo(1));
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity carrier, int slot, boolean selected) {
        if (level.isClientSide || !(carrier instanceof Player player)) return;
        var data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return;
        var fish = data.copyTag().getCompound("Entity");
        byte color = fish.getByte("fishColour");
        if (color == 0 || !fish.contains("rottingTime") || level.getGameTime() < fish.getLong("rottingTime")) return;
        if (color != 1) {
            CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.getCompound("Entity").putByte("fishColour", (byte) 1));
        }
        PlayerScent.of(player).expose(level.getGameTime());
    }
}
