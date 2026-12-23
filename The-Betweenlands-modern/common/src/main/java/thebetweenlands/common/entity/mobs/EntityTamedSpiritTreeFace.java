package thebetweenlands.common.entity.mobs;

import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.ItemRegistry;

public class EntityTamedSpiritTreeFace extends EntitySpiritTreeFaceSmallBase {
    public EntityTamedSpiritTreeFace(EntityType<? extends EntityTamedSpiritTreeFace> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 2)
                .add(Attributes.ATTACK_DAMAGE, 5)
                .add(Attributes.FOLLOW_RANGE, 16);
    }

    @Override
    protected void registerGoals() {
        targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, LivingEntity.class, 10, false, false, target -> target.getType().getCategory() == MobCategory.MONSTER));
        goalSelector.addGoal(0, new AITrackTarget(16));
        goalSelector.addGoal(1, new AIAttackMelee());
        goalSelector.addGoal(2, new AISpit(5, 30, 70));
        goalSelector.addGoal(3, new AIWanterTamedSpiritTreeFace());
        goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8));
        goalSelector.addGoal(5, new RandomLookAroundGoal(this));
    }

    @Override
    public boolean hurt(DamageSource source, float damage) {
        return source.getDirectEntity() instanceof Player && super.hurt(source, damage);
    }

    @Override
    protected void onAnchorInvalid() {
        discard();
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (!stack.is(ItemRegistry.ITEMS_MISC.get()) || LegacyItem.metadata(stack) != 2) return super.mobInteract(player, hand);
        if (!level().isClientSide) {
            if (getHealth() < getMaxHealth()) heal(4);
            else if (random.nextBoolean()) spawnAtLocation(new ItemStack(ItemRegistry.SAP_SPIT.get(), 1 + random.nextInt(3)));
            stack.consume(1, player);
            level().broadcastEntityEvent(this, (byte) 18);
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    private class AIWanterTamedSpiritTreeFace extends Goal {
        @Override
        public boolean canUse() {
            return anchor != null && getTarget() == null && random.nextInt(200) == 0;
        }

        @Override
        public void start() {
            for (int i = 0; i < 8; i++) {
                if (moveToAnchor(anchor.relative(Direction.getRandom(random)), facing)) break;
            }
        }
    }
}
