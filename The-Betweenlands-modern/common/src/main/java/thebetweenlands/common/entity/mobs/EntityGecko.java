package thebetweenlands.common.entity.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEventPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.ai.EntityAISeekRainShelter;
import thebetweenlands.common.entity.ai.gecko.EntityAIAvoidEntityGecko;
import thebetweenlands.common.entity.ai.gecko.EntityAIGeckoHideFromRain;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.WorldgenRegistry;

public class EntityGecko extends PathfinderMob {
    public static final int BUSH_RUSTLE_EVENT = 1;

    private static final EntityDataAccessor<Boolean> HIDING =
            SynchedEntityData.defineId(EntityGecko.class, EntityDataSerializers.BOOLEAN);
    private static final SoundEvent HIDE_SOUND = SoundEvent.createVariableRangeEvent(BlockRegistry.id("gecko_hide"));
    private static final SoundEvent LIVING_SOUND = SoundEvent.createVariableRangeEvent(BlockRegistry.id("gecko_living"));
    private static final SoundEvent HURT_SOUND = SoundEvent.createVariableRangeEvent(BlockRegistry.id("gecko_hurt"));
    private static final SoundEvent DEATH_SOUND = SoundEvent.createVariableRangeEvent(BlockRegistry.id("gecko_death"));
    private static final ResourceLocation SAP_SPIT = BlockRegistry.id("sap_spit");
    private static final ResourceKey<LootTable> LOOT_TABLE =
            ResourceKey.create(Registries.LOOT_TABLE, BlockRegistry.id("entities/gecko"));
    private static final int MIN_HIDE_TIME = 20 * 60 * 2;
    private static final float UNHIDE_CHANCE = 0.1F;
    private static final int PLAYER_MIN_DISTANCE = 7;

    private BlockPos hidingBush;
    private int timeHiding;

    public EntityGecko(EntityType<? extends EntityGecko> type, Level level) {
        super(type, level);
        setPathfindingMalus(PathType.WATER, 0.0F);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return createMobAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.5D)
                .add(Attributes.MAX_HEALTH, 12.0D);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new PanicGoal(this, 1.0D));
        goalSelector.addGoal(2, new TemptGoal(this, 0.5D, EntityGecko::isSapSpit, true));
        goalSelector.addGoal(3, new EntityAIAvoidEntityGecko(this, PLAYER_MIN_DISTANCE, 1.0D));
        goalSelector.addGoal(4, new EntityAIGeckoHideFromRain(this, 0.65D));
        goalSelector.addGoal(5, new EntityAISeekRainShelter(this, 0.65D));
        goalSelector.addGoal(6, new RandomStrollGoal(this, 0.6D));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
    }

    @Override
    public float getWalkTargetValue(BlockPos pos, LevelReader level) {
        return this.level().isRainingAt(pos) ? -1.0F : 0.0F;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(HIDING, false);
    }

    public void setHidingBush(BlockPos pos) {
        hidingBush = pos.immutable();
    }

    @Override
    public boolean isInvisible() {
        return isHiding() || super.isInvisible();
    }

    public boolean isHiding() {
        return entityData.get(HIDING);
    }

    public void startHiding() {
        entityData.set(HIDING, true);
        playSound(resolveSound(HIDE_SOUND), 0.5F, random.nextFloat() * 0.3F + 0.9F);
        sendRustleEffect(1.0F);
        setPos(hidingBush.getX() + 0.5D, hidingBush.getY(), hidingBush.getZ() + 0.5D);
        timeHiding = 0;
    }

    public void stopHiding() {
        entityData.set(HIDING, false);
        playSound(resolveSound(HIDE_SOUND), 0.25F, random.nextFloat() * 0.3F + 0.9F);
        timeHiding = 0;
        float x = random.nextFloat() * 2 - 1;
        float y = random.nextFloat() * 0.5F;
        float z = random.nextFloat() * 2 - 1;
        float length = Mth.sqrt(x * x + y * y + z * z);
        if (length > 0) {
            setDeltaMovement(getDeltaMovement().add(x / length * 0.6F, y / length * 0.6F, z / length * 0.6F));
        }
    }

    private boolean hasValidHiding() {
        return hidingBush != null && level().getBlockState(hidingBush).is(WorldgenRegistry.block("weedwood_bush"));
    }

    private void sendRustleEffect(float strength) {
        if (level() instanceof ServerLevel serverLevel && hasValidHiding()) {
            int leaves = (int) (47 * strength) + 1;
            var packet = new ClientboundBlockEventPacket(hidingBush, WorldgenRegistry.block("weedwood_bush"),
                    BUSH_RUSTLE_EVENT, leaves);
            for (var player : serverLevel.players()) {
                if (distanceToSqr(player) <= 16 * 16) {
                    player.connection.send(packet);
                }
            }
        }
    }

    @Override
    public void move(MoverType moverType, Vec3 movement) {
        if (!isHiding()) {
            super.move(moverType, movement);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isHiding()) {
            return;
        }
        if (!hasValidHiding()) {
            stopHiding();
            return;
        }
        timeHiding++;
        if (random.nextFloat() < 0.01F) {
            playSound(resolveSound(HIDE_SOUND), random.nextFloat() * 0.05F + 0.02F,
                    random.nextFloat() * 0.2F + 0.8F);
            if (random.nextFloat() < 0.3F) {
                sendRustleEffect((random.nextFloat() + 0.2F) * 0.06F);
            }
        }
        if (timeHiding > MIN_HIDE_TIME
                && level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(PLAYER_MIN_DISTANCE)).isEmpty()
                && random.nextFloat() < UNHIDE_CHANCE) {
            stopHiding();
        }
    }

    private static boolean isSapSpit(ItemStack stack) {
        return !stack.isEmpty() && SAP_SPIT.equals(BuiltInRegistries.ITEM.getKey(stack.getItem()));
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!isSapSpit(player.getItemInHand(hand)) || getHealth() >= getMaxHealth()) {
            return InteractionResult.PASS;
        }
        if (level().isClientSide) {
            for (int i = 0; i < 7; i++) {
                double xSpeed = random.nextGaussian() * 0.02D;
                double ySpeed = random.nextGaussian() * 0.02D;
                double zSpeed = random.nextGaussian() * 0.02D;
                level().addParticle(ParticleTypes.HEART,
                        getX() + random.nextFloat() * getBbWidth() * 2 - getBbWidth(),
                        getY() + 0.5D + random.nextFloat() * getBbHeight(),
                        getZ() + random.nextFloat() * getBbWidth() * 2 - getBbWidth(),
                        xSpeed, ySpeed, zSpeed);
            }
        } else {
            heal(getMaxHealth());
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    private static SoundEvent resolveSound(SoundEvent sound) {
        return BuiltInRegistries.SOUND_EVENT.getOptional(sound.getLocation()).orElse(sound);
    }

    @Override
    protected float getSoundVolume() {
        return isHiding() ? super.getSoundVolume() * 0.1F : super.getSoundVolume();
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return resolveSound(LIVING_SOUND);
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return resolveSound(HURT_SOUND);
    }

    @Override
    protected SoundEvent getDeathSound() {
        return resolveSound(DEATH_SOUND);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("isHiding", isHiding());
        if (isHiding()) {
            tag.putInt("hidingBushX", hidingBush.getX());
            tag.putInt("hidingBushY", hidingBush.getY());
            tag.putInt("hidingBushZ", hidingBush.getZ());
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.getBoolean("isHiding")) {
            setHidingBush(new BlockPos(tag.getInt("hidingBushX"), tag.getInt("hidingBushY"), tag.getInt("hidingBushZ")));
            entityData.set(HIDING, true);
        } else {
            entityData.set(HIDING, false);
        }
        timeHiding = 0;
    }

    @Override
    public boolean removeWhenFarAway(double distance) {
        return false;
    }

    @Override
    public boolean isPickable() {
        return !isHiding() && super.isPickable();
    }

    @Override
    protected ResourceKey<LootTable> getDefaultLootTable() {
        return LOOT_TABLE;
    }

    @Override
    protected int getBaseExperienceReward() {
        return 1 + random.nextInt(3);
    }
}
