package thebetweenlands.common.item;

import java.util.Set;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import thebetweenlands.common.inventory.InventoryEquipment;
import thebetweenlands.common.capability.equipment.EnumEquipmentInventory;
import thebetweenlands.common.capability.equipment.EquipmentInventory;
import thebetweenlands.common.capability.recruitment.Puppet;
import thebetweenlands.common.capability.recruitment.RecruitmentData;
import thebetweenlands.common.entity.mobs.EntityChiromawTame;
import thebetweenlands.common.entity.mobs.EntityEmberling;
import thebetweenlands.common.entity.mobs.EntityGiantToad;
import thebetweenlands.common.entity.mobs.EntityTamedSpiritTreeFace;
import thebetweenlands.common.entity.mobs.EntityTarminion;
import thebetweenlands.common.inventory.container.ContainerPouch;
import thebetweenlands.common.registries.ItemRegistry;

public class EquipmentItem extends Item {
    private static final Set<Class<?>> AMULET_TARGETS = Set.of(EntityTarminion.class, EntityGiantToad.class,
            EntityTamedSpiritTreeFace.class, EntityEmberling.class, EntityChiromawTame.class);
    private final EnumEquipmentInventory category;

    public EquipmentItem(EnumEquipmentInventory category, int durability) {
        super(durability > 0 ? new Properties().durability(durability) : new Properties().stacksTo(1));
        this.category = category;
    }

    public EnumEquipmentInventory category() {
        return category;
    }

    public void onEquipmentTick(ItemStack stack, LivingEntity owner, InventoryEquipment inventory) {}

    public void onEquip(ItemStack stack) {}

    public void onUnequip(ItemStack stack) {}

    public static boolean acceptsAmulet(Player player, LivingEntity entity) {
        if (AMULET_TARGETS.contains(entity.getClass())) return true;
        if (!(entity instanceof Mob mob)) return false;
        if (!entity.level().isClientSide) return Puppet.of(mob).belongsTo(player);
        var data = RecruitmentData.of(entity).betweenlands$recruitment();
        return data.hasUUID("puppeteer") && player.getUUID().equals(data.getUUID("puppeteer"));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (this == ItemRegistry.LURKER_SKIN_POUCH.get()) {
            if (player.isShiftKeyDown()) return InteractionResultHolder.pass(stack);
            if (!level.isClientSide) ContainerPouch.open(player, stack);
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
        }
        if (this == ItemRegistry.RING_OF_GATHERING.get() && !player.isShiftKeyDown()
                && stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getByte("GatheringRingCountSync") > 0) {
            return InteractionResultHolder.pass(stack);
        }
        if (category == EnumEquipmentInventory.RING && stack.isDamaged() && !player.isShiftKeyDown()
                && player.totalExperience > 0 && player.experienceLevel > 0 && player.experienceProgress > 0) {
            if (!level.isClientSide) {
                int rate = this == ItemRegistry.RING_OF_DISPERSION.get() ? 2 : 5;
                int xp = Math.min(40, Mth.ceil((float) stack.getDamageValue() / rate));
                int paid = ItemRingOfRecruitment.pay(player, xp);
                stack.setDamageValue(Math.max(0, stack.getDamageValue() - paid * rate));
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
        }
        return EquipmentInventory.of(player).equip(player, stack)
                ? InteractionResultHolder.sidedSuccess(stack, level.isClientSide) : InteractionResultHolder.pass(stack);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.getPlayer() == null) return InteractionResult.PASS;
        return use(context.getLevel(), context.getPlayer(), context.getHand()).getResult();
    }
}
