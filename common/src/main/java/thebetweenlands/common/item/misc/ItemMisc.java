package thebetweenlands.common.item.misc;

import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.common.entity.mobs.EntityEmberling;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.BlockRegistry;

public final class ItemMisc extends LegacyItem {
    public ItemMisc(Properties properties, List<Variant> variants) {
        super(properties, variants.getFirst().translation(), variants, false);
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (metadata(stack) != 45 || !target.isAlive()
                || !BuiltInRegistries.ENTITY_TYPE.getKey(target.getType()).equals(BlockRegistry.id("wild_emberling"))) {
            return InteractionResult.PASS;
        }
        var level = player.level();
        if (!level.isClientSide) {
            var pet = (EntityEmberling) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("emberling")).create(level);
            pet.copyPosition(target);
            pet.tame(player);
            if (!level.addFreshEntity(pet)) return InteractionResult.FAIL;
            target.discard();
            stack.consume(1, player);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
