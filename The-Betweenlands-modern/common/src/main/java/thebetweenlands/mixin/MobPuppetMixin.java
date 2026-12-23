package thebetweenlands.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thebetweenlands.common.capability.equipment.EnumEquipmentInventory;
import thebetweenlands.common.capability.equipment.EquipmentInventory;
import thebetweenlands.common.capability.recruitment.Puppet;
import thebetweenlands.common.capability.recruitment.Puppeteer;
import thebetweenlands.common.item.EquipmentItem;
import thebetweenlands.common.item.ItemRingOfRecruitment;

@Mixin(Mob.class)
public abstract class MobPuppetMixin implements Puppet.Holder {
    @Shadow @Final protected GoalSelector goalSelector;
    @Shadow @Final protected GoalSelector targetSelector;
    @Unique private Puppet betweenlands$puppet;

    @Override
    public Puppet betweenlands$puppet() {
        if (betweenlands$puppet == null) {
            betweenlands$puppet = new Puppet((Mob) (Object) this, goalSelector, targetSelector);
        }
        return betweenlands$puppet;
    }

    @Inject(method = "interact", at = @At("HEAD"), cancellable = true)
    private void betweenlands$interact(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> result) {
        var target = (Mob) (Object) this;
        var stack = player.getItemInHand(hand);
        if (!player.isShiftKeyDown() && stack.getItem() instanceof EquipmentItem item
                && item.category() == EnumEquipmentInventory.AMULET && EquipmentInventory.of(target).equip(player, stack)) {
            result.setReturnValue(InteractionResult.sidedSuccess(player.level().isClientSide));
            return;
        }
        if (player.isShiftKeyDown() && stack.isEmpty()) {
            var equipment = EquipmentInventory.of(target);
            for (int i = 0; i < equipment.size(EnumEquipmentInventory.AMULET); i++) {
                if (equipment.unequip(player, EnumEquipmentInventory.AMULET, i)) {
                    result.setReturnValue(InteractionResult.sidedSuccess(player.level().isClientSide));
                    return;
                }
            }
        }
        if (hand != InteractionHand.MAIN_HAND || !player.getMainHandItem().isEmpty()
                || ItemRingOfRecruitment.active(player).isEmpty()) return;
        if (player instanceof ServerPlayer serverPlayer) {
            Puppeteer.of(serverPlayer).interact(serverPlayer, target);
        }
        result.setReturnValue(InteractionResult.sidedSuccess(player.level().isClientSide));
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void betweenlands$tickPuppet(CallbackInfo callback) {
        if (betweenlands$puppet != null && !((Mob) (Object) this).level().isClientSide) betweenlands$puppet.tick();
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$savePuppet(CompoundTag tag, CallbackInfo callback) {
        if (betweenlands$puppet != null) betweenlands$puppet.save(tag);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void betweenlands$loadPuppet(CompoundTag tag, CallbackInfo callback) {
        if (tag.contains("thebetweenlands:puppet")) betweenlands$puppet().load(tag);
    }
}
