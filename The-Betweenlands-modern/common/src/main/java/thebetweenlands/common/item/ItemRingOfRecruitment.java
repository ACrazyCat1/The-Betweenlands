package thebetweenlands.common.item;

import java.util.UUID;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import thebetweenlands.common.capability.equipment.EnumEquipmentInventory;
import thebetweenlands.common.capability.equipment.EquipmentInventory;

public final class ItemRingOfRecruitment extends EquipmentItem {
    private static final String UUID_KEY = "ring_of_recruitment.uuid";

    public ItemRingOfRecruitment() {
        super(EnumEquipmentInventory.RING, 100);
    }

    public static boolean hasIdentity(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().hasUUID(UUID_KEY);
    }

    @Override
    public void onEquip(ItemStack stack) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, data -> data.putUUID(UUID_KEY, UUID.randomUUID()));
    }

    public static UUID identity(ItemStack stack) {
        var tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        if (tag.hasUUID(UUID_KEY)) return tag.getUUID(UUID_KEY);
        UUID id = UUID.randomUUID();
        CustomData.update(DataComponents.CUSTOM_DATA, stack, data -> data.putUUID(UUID_KEY, id));
        return id;
    }

    @Override
    public void onUnequip(ItemStack stack) {
        if (stack.isEmpty()) return;
        stack.setDamageValue(0);
        stack.remove(DataComponents.ENCHANTMENT_GLINT_OVERRIDE);
        CustomData.update(DataComponents.CUSTOM_DATA, stack, data -> data.remove(UUID_KEY));
    }

    public static int recruitmentCost(LivingEntity target) {
        var damage = target.getAttribute(Attributes.ATTACK_DAMAGE);
        float multiplier = damage == null ? 0.5F : 1 + Math.min((float) (damage.getValue() - 2) / 10, 0.5F);
        return Mth.clamp(Mth.floor(target.getMaxHealth() / 2 * multiplier), 10, 60);
    }

    public static ItemStack active(Player player) {
        if (player == null || player.totalExperience <= 0 && player.experienceLevel <= 0 && player.experienceProgress <= 0) {
            return ItemStack.EMPTY;
        }
        return EquipmentInventory.of(player).recruitmentRing();
    }

    public static int pay(Player player, int amount) {
        int available = player.experienceLevel > 0 ? amount
                : Math.min(amount, Math.round(player.experienceProgress * player.getXpNeededForNextLevel()));
        player.giveExperiencePoints(-amount);
        return available;
    }
}
