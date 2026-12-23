package thebetweenlands.common.item.tools;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.mobs.EntityAnadia;
import thebetweenlands.common.entity.projectiles.EntityBLFishHook;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class ItemBLFishingRod extends Item {
    public ItemBLFishingRod() {
        super(new Properties().durability(256));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide) return InteractionResultHolder.success(stack);
        var hooks = level.getEntitiesOfClass(EntityBLFishHook.class, player.getBoundingBox().inflate(33),
                hook -> hook.getAngler() == player);
        if (stack.getDamageValue() >= stack.getMaxDamage()) {
            hooks.forEach(EntityBLFishHook::discard);
            return InteractionResultHolder.fail(stack);
        }
        var data = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        if (hooks.isEmpty()) {
            var hook = (EntityBLFishHook) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("betweenlands_fish_hook")).create(level);
            if (hook == null) return InteractionResultHolder.fail(stack);
            hook.shoot(player);
            hook.setBaited(data.getBoolean("baited"));
            level.addFreshEntity(hook);
            level.playSound(null, player.blockPosition(), SoundRegistry.BL_FISHING_CAST, SoundSource.NEUTRAL, 0.2F, 1);
        } else {
            var hook = hooks.getFirst();
            int cost = hook.handleHookRetraction();
            level.playSound(null, player.blockPosition(), SoundRegistry.BL_FISHING_REEL, SoundSource.NEUTRAL, 1, 1);
            if (hook.getVehicle() instanceof EntityAnadia fish) {
                data.putBoolean("baited", false);
                stack.set(DataComponents.CUSTOM_DATA, CustomData.of(data));
                if (fish.getStaminaTicks() != 0 && fish.getStaminaTicks() % 20 == 0) {
                    level.playSound(null, player.blockPosition(), SoundRegistry.BL_FISHING_ROD_CREAK, SoundSource.NEUTRAL, 1, 1);
                } else cost = 0;
            } else if (hook.distanceTo(player) < 1) {
                hook.discard();
                cost = 0;
            }
            if (!player.isCreative()) stack.setDamageValue(Math.min(stack.getMaxDamage(), stack.getDamageValue() + cost));
        }
        return InteractionResultHolder.consume(stack);
    }
}
