package thebetweenlands.common.entity.mobs;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import thebetweenlands.common.entity.EntityAnimalBL;
import thebetweenlands.common.network.clientbound.MobEffectPayload.Effect;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.ItemRegistry;

public class EntityMireSnailEgg extends EntityAnimalBL {
    private int hatchTicks;
    private float pulsePhase;
    private float pulseSpeed = 1;

    public EntityMireSnailEgg(EntityType<? extends EntityMireSnailEgg> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0);
    }

    @Override
    public void tick() {
        super.tick();
        pulseSpeed = Math.max(0.3F, pulseSpeed) * 0.8F;
        pulsePhase += pulseSpeed * 0.5F;
        if (level().isClientSide) return;
        if (getAge() != 0) setAge(0);
        if (hatchTicks < 12000) hatchTicks++;
        if (hatchTicks >= 12000 && level().getBlockState(blockPosition().below()).isFaceSturdy(level(), blockPosition().below(), Direction.UP)) {
            var snail = (EntityMireSnail) BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id("mire_snail")).create(level());
            snail.copyPosition(this);
            if (level().noCollision(this, snail.getBoundingBox()) && level().addFreshEntity(snail)) {
                Effect.SNAIL_HATCH.send(this);
                discard();
            }
        }
    }

    public float eggPulse() {
        return (Mth.sin(pulsePhase) + 0.5F) * 0.3F * 0.2F;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!level().isClientSide && isAlive()) {
            var egg = new ItemStack(ItemRegistry.MIRE_SNAIL_EGG.get());
            if (!player.addItem(egg)) player.drop(egg, false);
            discard();
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    @Override
    public boolean isFood(ItemStack food) {
        return false;
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob mate) {
        return null;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("hatchTicks", hatchTicks);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("hatchTicks")) hatchTicks = tag.getInt("hatchTicks");
    }
}
