package thebetweenlands.common.entity.mobs;

import java.util.UUID;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.item.ItemCritter;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public final class EntityChiromawHatchling extends EntityModelMob {
    private static final ResourceKey<LootTable> FOOD = ResourceKey.create(Registries.LOOT_TABLE,
            BlockRegistry.id("entities/chiromaw_hatchling"));
    private static final EntityDataAccessor<ItemStack> CRAVING =
            SynchedEntityData.defineId(EntityChiromawHatchling.class, EntityDataSerializers.ITEM_STACK);
    private int blinkTicks;
    private int armTicks;
    private UUID owner;
    private boolean electric, wild, hatched, hungry, rising, transforming;
    private int heat, rise, eaten, cooldown, transformTicks;

    public EntityChiromawHatchling(EntityType<? extends EntityChiromawHatchling> type, Level level) {
        super(type, level);
        entityData.set(VARIANT, 1);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(CRAVING, ItemStack.EMPTY);
    }

    public void place(Player player, boolean lightning, int progress) {
        owner = player.getUUID();
        electric = lightning;
        heat = progress;
        setPersistenceRequired();
        chooseFood((ServerLevel) level());
        syncPose();
    }

    public boolean isElectric() {
        return electric;
    }

    public ItemStack craving() {
        return entityData.get(CRAVING);
    }

    private void chooseFood(ServerLevel level) {
        var params = new LootParams.Builder(level).withParameter(LootContextParams.THIS_ENTITY, this)
                .withParameter(LootContextParams.ORIGIN, position())
                .withParameter(LootContextParams.DAMAGE_SOURCE, damageSources().generic()).create(LootContextParamSets.ENTITY);
        var options = level.getServer().reloadableRegistries().getLootTable(FOOD).getRandomItems(params);
        entityData.set(CRAVING, options.isEmpty() ? new ItemStack(ItemRegistry.SNAIL_FLESH_RAW.get())
                : options.get(random.nextInt(options.size())).copyWithCount(1));
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (!animation().getBoolean("Hungry") || transforming || stack.isEmpty()) return InteractionResult.PASS;
        var food = craving();
        if (!ItemStack.isSameItem(stack, food) || LegacyItem.metadata(stack) != LegacyItem.metadata(food)
                || stack.getItem() instanceof ItemCritter && ItemCritter.species(stack) != ItemCritter.species(food)) {
            if (!level().isClientSide) playSound(SoundRegistry.CHIROMAW_HATCHLING_NO);
            return InteractionResult.PASS;
        }
        if (!level().isClientSide) {
            stack.consume(1, player);
            eaten++;
            cooldown = 3000;
            hungry = false;
            playSound(SoundRegistry.CHIROMAW_HATCHLING_EAT);
            syncPose();
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    @Override
    public void tick() {
        super.tick();
        tickHatchling();
        if (!(level() instanceof ServerLevel level) || !isAlive() || isNoAi()) return;
        if (wild) {
            hatched = true;
            eaten = 8;
            cooldown = 0;
        }
        if (!hatched) {
            if (tickCount % 200 == 0 && level.getBlockState(blockPosition().below())
                    .is(BuiltInRegistries.BLOCK.get(BlockRegistry.id("octine_block")))) heat++;
            if (heat < 60) {
                if (tickCount % 200 == 0) syncPose();
                return;
            }
            hatched = hungry = true;
            if (craving().isEmpty()) chooseFood(level);
            playSound(SoundRegistry.CHIROMAW_HATCH);
        }
        rise = Mth.clamp(rise + (rising ? 4 : -4), 0, 40);
        if (!transforming) {
            rising = !level.getEntitiesOfClass(Player.class, new AABB(blockPosition()).inflate(5, 1, 5),
                    player -> !player.isShiftKeyDown() && hasLineOfSight(player)).isEmpty();
        }
        if (!hungry && cooldown > 0) cooldown--;
        if (!hungry && cooldown <= 0 && eaten < 8) {
            hungry = true;
            chooseFood(level);
        }
        if (transforming && ++transformTicks == 2) playSound(SoundRegistry.CHIROMAW_HATCHLING_TRANSFORM);
        if (rise == 40) {
            if (hungry && tickCount % 20 == 0) playSound(SoundRegistry.CHIROMAW_HATCHLING_HUNGRY_LONG);
            if (eaten >= 8 && cooldown <= 0) {
                transforming = rising = true;
                if (transformTicks >= 60) mature(level);
            }
        }
        syncPose();
    }

    private void mature(ServerLevel level) {
        var adult = BuiltInRegistries.ENTITY_TYPE.get(BlockRegistry.id(wild ? "chiromaw" : "chiromaw_tame")).create(level);
        if (adult instanceof EntityChiromawTame pet) {
            pet.setOwnerUUID(owner);
            pet.setTame(owner != null, true);
            pet.setLightning(electric);
            pet.setCustomName(getCustomName());
        }
        adult.moveTo(getX(), getY() + 1, getZ(), getYRot(), 0);
        if (level.addFreshEntity(adult)) {
            playSound(SoundRegistry.CHIROMAW_MATRIARCH_BARB_FIRE);
            discard();
        }
    }

    private void syncPose() {
        entityData.set(VARIANT, !hatched ? 1 : electric ? 2 : 0);
        var pose = new CompoundTag();
        pose.putInt("HatchTick", heat);
        pose.putInt("Rise", rise);
        pose.putBoolean("Hungry", hungry);
        pose.putBoolean("Chewing", cooldown >= 2940);
        pose.putBoolean("Transforming", transforming);
        pose.putInt("TransformTicks", transformTicks);
        if (!craving().isEmpty()) pose.putString("Food", BuiltInRegistries.ITEM.getKey(craving().getItem()).toString());
        entityData.set(ANIMATION, pose);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (owner != null) tag.putString("OwnerUUID", owner.toString());
        tag.putBoolean("Hatched", hatched);
        tag.putInt("HatchTick", heat);
        tag.putBoolean("Rising", rising);
        tag.putInt("RisingCount", rise);
        tag.putBoolean("Hungry", hungry);
        tag.putInt("FoodEaten", eaten);
        tag.putInt("EatingCooldown", cooldown);
        tag.putBoolean("Transforming", transforming);
        tag.putInt("TransformCount", transformTicks);
        tag.putBoolean("Electric", electric);
        tag.putBoolean("Wild", wild);
        tag.put("Items", craving().saveOptional(registryAccess()));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        String id = tag.getString("OwnerUUID");
        owner = id.isEmpty() ? null : UUID.fromString(id);
        hatched = tag.getBoolean("Hatched");
        heat = tag.getInt("HatchTick");
        rising = tag.getBoolean("Rising");
        rise = tag.getInt("RisingCount");
        hungry = tag.getBoolean("Hungry");
        eaten = tag.getInt("FoodEaten");
        cooldown = tag.getInt("EatingCooldown");
        transforming = tag.getBoolean("Transforming");
        transformTicks = tag.getInt("TransformCount");
        electric = tag.getBoolean("Electric");
        wild = tag.getBoolean("Wild");
        entityData.set(CRAVING, ItemStack.parseOptional(registryAccess(), tag.getCompound("Items")));
        syncPose();
    }

    private void tickHatchling() {
        if (!level().isClientSide || variant() == 1) return;
        CompoundTag pose = animation();
        if (!pose.getBoolean("Hungry") && !pose.getBoolean("Chewing")
                && (!pose.contains("Rise", 99) || pose.getFloat("Rise") >= 40)) {
            if (armTicks <= 0 && random.nextInt(200) == 0) armTicks = 30;
            if (blinkTicks <= 0 && random.nextInt(200) == 0) blinkTicks = random.nextBoolean() ? 10 : 5;
        }
        if (armTicks > 0) armTicks--;
        if (blinkTicks > 0) blinkTicks--;
    }

    public int armTicks() {
        return armTicks;
    }

    public int hatchlingSkin() {
        int skin = variant();
        if (skin != 0 && skin != 2) return skin;
        return switch (blinkTicks) {
            case 10, 9, 4, 3 -> skin + 3;
            case 8, 7, 2, 1 -> skin + 4;
            default -> skin;
        };
    }
}
