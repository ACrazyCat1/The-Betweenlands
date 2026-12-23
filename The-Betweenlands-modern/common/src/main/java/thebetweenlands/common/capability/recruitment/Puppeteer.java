package thebetweenlands.common.capability.recruitment;

import java.util.List;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.item.ItemRingOfRecruitment;

public final class Puppeteer {
    public interface Holder {
        Puppeteer betweenlands$puppeteer();
    }

    private ItemStack equipped = ItemStack.EMPTY;
    private Mob activating;
    private UUID ringId;
    private int ticks;

    public static Puppeteer of(ServerPlayer player) {
        return ((Holder) player).betweenlands$puppeteer();
    }

    private static List<Mob> puppets(Player player) {
        return player.level().getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(24),
                mob -> Puppet.of(mob).belongsTo(player));
    }

    public static void order(Player player, BlockPos destination) {
        for (var mob : puppets(player)) Puppet.of(mob).moveTo(destination);
    }

    public static void attack(Player player, LivingEntity victim) {
        if (victim == player || victim instanceof Mob mob && Puppet.of(mob).belongsTo(player)) return;
        for (var mob : puppets(player)) mob.setTarget(victim);
    }

    public void interact(ServerPlayer player, Mob mob) {
        var state = Puppet.of(mob);
        if (state.bound()) {
            if (state.belongsTo(player)) {
                if (player.isShiftKeyDown()) state.release();
                else state.cycle(player);
                player.swing(InteractionHand.MAIN_HAND, true);
            }
            return;
        }
        var ring = ItemRingOfRecruitment.active(player);
        if (ring.isEmpty() || activating != null) return;
        if (ring.getDamageValue() + ItemRingOfRecruitment.recruitmentCost(mob) > ring.getMaxDamage()) {
            player.displayClientMessage(Component.translatable("chat.ring_of_recruitment.not_enough_power"), true);
            return;
        }
        activating = mob;
        ticks = 0;
        ringId = ItemRingOfRecruitment.identity(ring);
        player.startUsingItem(InteractionHand.OFF_HAND);
    }

    public void tick(ServerPlayer player) {
        var offhand = player.getOffhandItem();
        if (equipped != offhand) {
            if (!equipped.isEmpty() && !ItemStack.isSameItemSameComponents(equipped, offhand)) {
                ItemRingOfRecruitment.unequip(equipped);
            }
            equipped = offhand.getItem() instanceof ItemRingOfRecruitment ? offhand : ItemStack.EMPTY;
        }
        if (!equipped.isEmpty()) {
            ItemRingOfRecruitment.identity(equipped);
            boolean active = !puppets(player).isEmpty();
            if (active != equipped.getOrDefault(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, false)) {
                equipped.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, active);
            }
        }
        if (activating == null) return;
        var ring = ItemRingOfRecruitment.active(player);
        if (ring.isEmpty() || !ringId.equals(ItemRingOfRecruitment.identity(ring))
                || !player.getMainHandItem().isEmpty() || !player.isUsingItem()
                || player.getUsedItemHand() != InteractionHand.OFF_HAND || !activating.isAlive()
                || activating.level() != player.level() || activating.distanceToSqr(player) > 25
                || Puppet.of(activating).bound()) {
            cancel(player);
            return;
        }
        player.setDeltaMovement(player.getDeltaMovement().multiply(0.05, 1, 0.05));
        ItemRingOfRecruitment.pay(player, 2);
        var direction = activating.getEyePosition().subtract(player.getEyePosition());
        player.serverLevel().sendParticles(ParticleTypes.HAPPY_VILLAGER, player.getX(), player.getEyeY(), player.getZ(),
                0, direction.x, direction.y, direction.z, 1.0 / 15);
        if (++ticks > activating.getMaxHealth()) {
            int cost = ItemRingOfRecruitment.recruitmentCost(activating);
            if (!ItemRingOfRecruitment.active(player).isEmpty() && ring.getDamageValue() + cost <= ring.getMaxDamage()) {
                ring.setDamageValue(ring.getDamageValue() + cost);
                Puppet.of(activating).bind(player, ringId, cost);
            }
            cancel(player);
        }
    }

    private void cancel(ServerPlayer player) {
        activating = null;
        if (player.isUsingItem() && player.getUseItem().getItem() instanceof ItemRingOfRecruitment) {
            player.stopUsingItem();
        }
    }
}
