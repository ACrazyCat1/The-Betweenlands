package thebetweenlands.common.item;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import thebetweenlands.common.capability.PlayerScent;

public final class ItemFumigant extends Item {
    public ItemFumigant() {
        super(new Properties());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (level.isClientSide) {
            for (int i = 0; i < 6; i++) {
                level.addParticle(ParticleTypes.BUBBLE_POP, player.getX() + level.random.nextDouble() - 0.5,
                        player.getY() + 1 + level.random.nextDouble(), player.getZ() + level.random.nextDouble() - 0.5,
                        0, 0, 0);
            }
        } else if (PlayerScent.of(player).fumigate(level.getGameTime())) {
            stack.consume(1, player);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
