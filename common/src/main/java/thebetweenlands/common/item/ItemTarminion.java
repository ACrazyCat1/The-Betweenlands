package thebetweenlands.common.item;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.projectiles.EntityThrownTarminion;
import thebetweenlands.common.registries.BlockRegistry;

public final class ItemTarminion extends Item {
    public ItemTarminion() {
        super(new Properties().stacksTo(16));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            var thrown = (EntityThrownTarminion) BuiltInRegistries.ENTITY_TYPE
                    .get(BlockRegistry.id("thrown_tarminion")).create(level);
            thrown.setOwner(player);
            thrown.setPos(player.getEyePosition());
            var look = player.getLookAngle();
            thrown.shoot(look.x, look.y, look.z, 0.8F, 0.1F);
            level.playSound(null, player.blockPosition(), SoundEvents.EGG_THROW, SoundSource.NEUTRAL, 1, 1);
            if (level.addFreshEntity(thrown)) stack.consume(1, player);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
