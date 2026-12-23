package thebetweenlands.common.item;

import java.util.UUID;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;

public final class ItemRingOfRecruitment extends Item {
    private static final String UUID_KEY = "ring_of_recruitment.uuid";

    public ItemRingOfRecruitment() {
        super(new Properties().durability(100));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (hand == InteractionHand.OFF_HAND) return InteractionResultHolder.pass(player.getOffhandItem());
        var previous = player.getOffhandItem();
        if (!level.isClientSide) {
            player.setItemSlot(EquipmentSlot.OFFHAND, player.getMainHandItem());
            player.setItemSlot(EquipmentSlot.MAINHAND, previous);
        }
        return InteractionResultHolder.sidedSuccess(previous, level.isClientSide);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return Integer.MAX_VALUE;
    }

    public static UUID identity(ItemStack stack) {
        var tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        if (tag.hasUUID(UUID_KEY)) return tag.getUUID(UUID_KEY);
        UUID id = UUID.randomUUID();
        CustomData.update(DataComponents.CUSTOM_DATA, stack, data -> data.putUUID(UUID_KEY, id));
        return id;
    }

    public static void unequip(ItemStack stack) {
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
        ItemStack stack = player.getOffhandItem();
        return stack.getItem() instanceof ItemRingOfRecruitment ? stack : ItemStack.EMPTY;
    }

    public static int pay(Player player, int amount) {
        int available = player.experienceLevel > 0 ? amount
                : Math.min(amount, Math.round(player.experienceProgress * player.getXpNeededForNextLevel()));
        player.giveExperiencePoints(-amount);
        return available;
    }
}
