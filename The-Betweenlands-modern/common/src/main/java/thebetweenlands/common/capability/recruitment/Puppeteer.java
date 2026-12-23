package thebetweenlands.common.capability.recruitment;

import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundSource;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.entity.mobs.EntityFortressBossBlockade;
import thebetweenlands.common.item.ItemRingOfRecruitment;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public final class Puppeteer {
    public interface Holder {
        Puppeteer betweenlands$puppeteer();
    }

    private ItemStack equipped = ItemStack.EMPTY;
    private Mob activating;
    private UUID ringId;
    private int ticks;
    private final RecruitmentShield shield = new RecruitmentShield();

    public RecruitmentShield shield() {
        return shield;
    }

    public static void useRing(ServerPlayer player) {
        var ring = ItemRingOfRecruitment.active(player);
        if (ring.isEmpty() || player.getCooldowns().isOnCooldown(ring.getItem())) return;
        var level = player.serverLevel();
        var spawned = new HashSet<EntityFortressBossBlockade>();
        for (Mob target : puppets(player)) {
            if (!target.onGround() || !Puppet.of(target).canSummon(player)) continue;
            var blockade = (EntityFortressBossBlockade) BuiltInRegistries.ENTITY_TYPE
                    .get(BlockRegistry.id("fortress_boss_blockade")).create(level);
            if (blockade == null) continue;
            for (var old : level.getEntitiesOfClass(EntityFortressBossBlockade.class, target.getBoundingBox().inflate(0.5))) {
                if (!spawned.contains(old)) old.discard();
            }
            blockade.setOwner(player);
            blockade.moveTo(target.getX(), target.getY() - 0.15F, target.getZ(), level.random.nextFloat() * 360, 0);
            blockade.setMaxDespawnTicks(30 + level.random.nextInt(20));
            blockade.setTriangleSize(0.75F + target.getBbWidth() * 0.5F);
            if (level.addFreshEntity(blockade)) spawned.add(blockade);
        }
        if (!spawned.isEmpty()) {
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundRegistry.FORTRESS_BOSS_SUMMON_PROJECTILES,
                    SoundSource.HOSTILE, 0.8F, 0.9F + level.random.nextFloat() * 0.15F);
            player.getCooldowns().addCooldown(ring.getItem(), 40);
        }
    }

    public void sync(ServerPlayer player) {
        var data = RecruitmentData.of(player);
        int target = activating == null ? -1 : activating.getId();
        var previous = data.betweenlands$recruitment();
        if (previous.getInt("target") == target + 1 && previous.getInt("faces") == shield.faces()
                && (shield.faces() == 0 || player.tickCount % 5 != 0)) return;
        var tag = new CompoundTag();
        if (target >= 0) tag.putInt("target", target + 1);
        if (shield.faces() != 0) {
            tag.putInt("faces", shield.faces());
            tag.putInt("rotation", shield.rotation());
            tag.putLong("time", player.level().getGameTime());
        }
        data.betweenlands$recruitment(tag);
    }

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
        shield.tick(!ItemRingOfRecruitment.active(player).isEmpty());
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
