package thebetweenlands.common.item.food;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import thebetweenlands.common.capability.decay.DecayStats;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public final class DecayFoodItem extends Item {
    private final int heal;
    private final int nutrition;

    public static DecayFoodItem forbiddenFig() {
        return new DecayFoodItem(new Properties().rarity(Rarity.RARE), new FoodProperties.Builder()
                .nutrition(20).saturationModifier(0.6F).build(), 20);
    }

    public DecayFoodItem(int nutrition, float saturation, int heal) {
        this(new Properties(), new FoodProperties.Builder().nutrition(nutrition)
                .saturationModifier(saturation).alwaysEdible().build(), heal);
    }

    private DecayFoodItem(Properties properties, FoodProperties food, int heal) {
        super(properties.food(food));
        this.heal = heal;
        this.nutrition = food.nutrition();
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!(nutrition > 0 && player.getFoodData().needsFood())
                && !(DecayStats.isDecayEnabled(player) && DecayStats.of(player).level() > 0)) {
            return InteractionResultHolder.fail(player.getItemInHand(hand));
        }
        return super.use(level, player, hand);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (entity instanceof Player player) {
            if (!level.isClientSide) DecayStats.of(player).cure(heal, 0.2F);
            if (this == ItemRegistry.FORBIDDEN_FIG.get()) {
                if (level.isClientSide) {
                    player.displayClientMessage(Component.translatable("chat.item.forbiddenfig"), true);
                    level.playSound(player, player.blockPosition(), SoundRegistry.FIG, SoundSource.AMBIENT, 0.7F, 0.8F);
                } else {
                    player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 1200, 1));
                    player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 1200, 1));
                }
            }
        }
        return super.finishUsingItem(stack, level, entity);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        lines.add(Component.translatable(this == ItemRegistry.FORBIDDEN_FIG.get() ? "tooltip.bl.fig" : "tooltip.bl.decay_food"));
    }
}
