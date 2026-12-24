package thebetweenlands.common.entity.mobs;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsRestrictionGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.projectiles.EntityBLFishHook;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityAnadia extends EntityModelMob {
    private AIFindBait aiFindBait;
    private int staminaTicks = 40;
    private int escapeTicks = 1024;
    private int escapeDelay = 80;
    private int nettableTicks;
    private int treasureTicks = 256;
    private final int[] obstructionTicks = {64, 128, 192, 256};
    private boolean playAnadiaWonSound = true;

    public EntityAnadia(EntityType<? extends EntityAnadia> type, Level level) {
        super(type, level);
        navigation = new WaterBoundPathNavigation(this, level);
        moveControl = new SmoothSwimmingMoveControl(this, 85, 10, 0.1F, 0.5F, false);
        setPathfindingMalus(PathType.WALKABLE, -8);
        setPathfindingMalus(PathType.BLOCKED, -8);
        setPathfindingMalus(PathType.WATER, 16);
        xpReward = 3;
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.FOLLOW_RANGE, 12);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new MeleeAttackGoal(this, 0.7, true));
        goalSelector.addGoal(1, new AvoidEntityGoal<>(this, EntityLurker.class, 8, 4, 8));
        goalSelector.addGoal(2, new MoveTowardsRestrictionGoal(this, 0.4));
        goalSelector.addGoal(3, new EntityAIAFishCalledWander());
        goalSelector.addGoal(4, new EntityAIPanicWhenUnhooked());
        goalSelector.addGoal(5, new EntityAIPanicWhenHooked());
        aiFindBait = new AIFindBait();
        goalSelector.addGoal(6, aiFindBait);
        goalSelector.addGoal(7, new AIFindHook());
        goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 6));
        goalSelector.addGoal(9, new RandomLookAroundGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        if (!lootState().contains("fishSize")) {
            randomiseAnadiaProperties(random);
            setHealth(getMaxHealth());
        }
        updateFishing();
        if (getTarget() != null && !getTarget().isInWater() && isInWater() && level().isEmptyBlock(blockPosition().above())) {
            double distance = distanceTo(getTarget());
            if (distance > 1 && distance < 6) leapAtTarget(getTarget());
        }

        if (isInWater()) {
            setAirSupply(300);
        } else if (onGround()) {
            setDeltaMovement(getDeltaMovement().add((random.nextFloat() * 2 - 1) * 0.075, 0.25,
                    (random.nextFloat() * 2 - 1) * 0.075));
            setYRot(random.nextFloat() * 360);
            setOnGround(false);
            if (level().getGameTime() % 5 == 0) playSound(SoundRegistry.FISH_FLOP, 1, 1);
            hurt(damageSources().drown(), 0.5F);
        }
    }

    @Override
    public boolean isPushedByFluid() {
        return false;
    }

    @Override
    public void travel(Vec3 input) {
        if (isEffectiveAi() && isInWater()) {
            moveRelative(0.1F, input);
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.75).add(0, getTarget() == null ? -0.003 : 0, 0));
        } else {
            super.travel(input);
        }
    }

    public void randomiseAnadiaProperties(RandomSource random) {
        var data = lootState();
        int head = random.nextInt(3);
        int body = random.nextInt(3);
        int tail = random.nextInt(3);
        float size = Math.round(Math.max(0.125F, random.nextFloat()) * 16F) / 16F;
        data.putByte("headType", (byte) head);
        data.putByte("bodyType", (byte) body);
        data.putByte("tailType", (byte) tail);
        data.putFloat("fishSize", size);
        var biome = level().getBiome(blockPosition());
        int color = biome.is(BlockRegistry.id("deep_waters")) ? 3 : biome.is(BlockRegistry.id("patchy_islands")) ? 5
                : biome.is(BlockRegistry.id("coarse_islands")) || biome.is(BlockRegistry.id("raised_isles")) ? 4 : 2;
        data.putByte("fishColour", (byte) color);
        float health = Math.round(size * (head + 1) + body + 1 + (tail + 1) * 2F) / 2F;
        float stamina = Math.max(health, 3.5F);
        data.putBoolean("isTreasureFish", color == 3 ? stamina >= 4.5F && size >= 0.5F : stamina >= 5 && size >= 0.875F);
        float speed = Math.round(size * 0.5F * (1 << head) / 8 + (1 << body) / 8F + (1 << tail) * 2F) / 16F;
        getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.2 + speed);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(5 + health);
        entityData.set(VARIANT, body * 6 + color - 2);
        setAnimationValue("Size", size);
        randomiseObstructionOrder();
    }

    public float getStaminaMods() {
        var data = lootState();
        float head = data.getByte("headType") + 1;
        float body = data.getByte("bodyType") + 1;
        float tail = data.getByte("tailType") + 1;
        return Math.max(Math.round(data.getFloat("fishSize") * head + body + tail * 2) / 2F, 3.5F);
    }

    public float getStrengthMods() {
        var data = lootState();
        return Math.round(data.getFloat("fishSize") * 0.5F * (data.getByte("headType") + 1)
                + data.getByte("bodyType") + 1 + (data.getByte("tailType") + 1) * 2) / 2F;
    }

    public void randomiseObstructionOrder() {
        for (int i = 0; i < 4; i++) {
            int index = random.nextInt(i + 1);
            obstructionTicks[i] = obstructionTicks[index];
            obstructionTicks[index] = 64 + i * 64 + random.nextInt(32) - random.nextInt(32);
        }
        obstructionTicks[3] *= 2;
        escapeTicks = (int) (124 + getStaminaMods() * 100);
    }

    public boolean isObstructed() {
        for (int i = 0; i < 4; i++) {
            int period = i == 3 ? 512 : 256;
            int position = period - obstructionTicks[i];
            int cursor = staminaTicks * period / 180;
            if (position <= cursor && position >= cursor - 16) return true;
        }
        return false;
    }

    public boolean isObstructedTreasure() {
        int cursor = staminaTicks * 1024 / 180;
        return 1024 - treasureTicks <= cursor + 8 && 1024 - treasureTicks >= cursor - 16;
    }

    public int getStaminaTicks() { return staminaTicks; }
    public void setStaminaTicks(int ticks) { staminaTicks = ticks; }
    public int getEscapeTicks() { return escapeTicks; }
    public void setEscapeTicks(int ticks) { escapeTicks = ticks; }

    private void updateFishing() {
        if (staminaTicks <= 0 && getFirstPassenger() instanceof EntityBLFishHook) nettableTicks = 20;
        else if (nettableTicks > 0) nettableTicks--;

        if (!isVehicle()) {
            playAnadiaWonSound = true;
            float stamina = getStaminaMods();
            if (escapeDelay < (int) stamina * 30) escapeDelay = (int) (stamina * 30);
            if (staminaTicks < (int) (stamina * 20)) staminaTicks++;
            for (int i = 0; i < 4; i++) obstructionTicks[i] = Math.max(obstructionTicks[i], i == 3 ? 512 : 256);
            treasureTicks = Math.max(treasureTicks, 1024);
        } else if (getFirstPassenger() instanceof EntityBLFishHook hook) {
            setAnimationValue("StaminaTicks", staminaTicks);
            setAnimationValue("EscapeTicks", escapeTicks);
            setAnimationValue("EscapeDelay", escapeDelay);
            setAnimationValue("TreasureTicks", treasureTicks);
            setAnimationFlag("TreasureFish", lootState().getBoolean("isTreasureFish"));
            setAnimationFlag("TreasureUnlocked", lootState().getBoolean("isTreasureUnlocked"));
            for (int i = 0; i < 4; i++) setAnimationValue("Obstruction" + i, obstructionTicks[i]);
            if (staminaTicks <= 0 && playAnadiaWonSound) {
                playSound(SoundRegistry.ANADIA_WON, 1, 1);
                playAnadiaWonSound = false;
            }
            if (staminaTicks > 0 && escapeDelay > 0 && --escapeDelay == 10) playSound(SoundRegistry.FISHING_CRAB, 1, 1);
            if (escapeTicks > 0 && escapeDelay <= 0) escapeTicks -= 3;
            if (escapeDelay <= 0 && escapeTicks * 256 / 1024 < staminaTicks * 256 / 180) {
                playSound(SoundRegistry.ANADIA_LOST, 1, 1);
                hook.stopRiding();
            }
            for (int i = 0; i < 4; i++) {
                obstructionTicks[i] -= i == 1 ? 2 : 1;
                if (obstructionTicks[i] <= 0) obstructionTicks[i] = i == 3 ? 512 : 256;
            }
            if (lootState().getBoolean("isTreasureFish") && --treasureTicks <= 0) {
                if (lootState().getBoolean("isTreasureUnlocked")) lootState().putBoolean("isTreasureFish", false);
                treasureTicks = 1024;
            }
        }
    }

    private void leapAtTarget(Entity target) {
        if (!animation().getBoolean("Leaping")) playSound(net.minecraft.sounds.SoundEvents.HOSTILE_SWIM, 1, 2);
        setAnimationFlag("Leaping", true);
        Vec3 direction = target.position().subtract(position()).multiply(1, 0, 1).normalize();
        Vec3 velocity = getDeltaMovement().scale(getAttributeValue(Attributes.MOVEMENT_SPEED)).add(direction.scale(0.1));
        setDeltaMovement(velocity.x, 0.3, velocity.z);
    }

    private void approach(Entity target) {
        getLookControl().setLookAt(target, 20, 8);
        getNavigation().moveTo(target, getAttributeValue(Attributes.MOVEMENT_SPEED));
        if (distanceTo(target) <= 2 && isInWater() && level().isEmptyBlock(target.blockPosition().above())
                && hasLineOfSight(target)) leapAtTarget(target);
    }

    public void lureToBait(ItemEntity bait) {
        if (aiFindBait != null && !isVehicle()) {
            aiFindBait.bait = bait;
            aiFindBait.tick();
        }
    }

    private class AIFindBait extends Goal {
        private ItemEntity bait;

        @Override
        public boolean canUse() {
            if (isVehicle()) return false;
            var choices = level().getEntitiesOfClass(ItemEntity.class, getBoundingBox().inflate(3),
                    item -> item.isInWater() && item.getItem().is(ItemRegistry.FISH_BAIT.get()) && item.hasPickUpDelay());
            if (choices.isEmpty()) return false;
            bait = choices.get(random.nextInt(choices.size()));
            return true;
        }

        @Override public boolean canContinueToUse() { return bait != null && bait.isAlive() && bait.hasPickUpDelay(); }
        @Override public void stop() { bait = null; }
        @Override public boolean requiresUpdateEveryTick() { return true; }

        @Override
        public void tick() {
            if (!canContinueToUse()) return;
            if (distanceTo(bait) > 1) {
                approach(bait);
            } else {
                bait.getItem().shrink(1);
                if (bait.getItem().isEmpty()) bait.discard();
                setAnimationFlag("Leaping", false);
                bait = null;
            }
        }
    }

    private class AIFindHook extends Goal {
        private EntityBLFishHook hook;

        @Override
        public boolean canUse() {
            if (isVehicle()) return false;
            var hooks = level().getEntitiesOfClass(EntityBLFishHook.class, getBoundingBox().inflate(3),
                    candidate -> candidate.isInWater() && !candidate.isPassenger());
            if (hooks.isEmpty()) return false;
            hook = hooks.get(random.nextInt(hooks.size()));
            return true;
        }

        @Override public boolean canContinueToUse() {
            return hook != null && hook.isAlive() && !hook.isPassenger() && !isVehicle()
                    && (hook.getBaited() || random.nextInt(50) == 0);
        }
        @Override public void stop() { hook = null; }
        @Override public boolean requiresUpdateEveryTick() { return true; }

        @Override
        public void tick() {
            if (!canContinueToUse()) return;
            if (distanceTo(hook) > 1) {
                approach(hook);
            } else if (hook.startRiding(EntityAnadia.this, true)) {
                setAnimationFlag("Leaping", false);
                randomiseObstructionOrder();
                hook.setBaited(false);
            }
        }
    }

    private class EntityAIAFishCalledWander extends RandomSwimmingGoal {
        EntityAIAFishCalledWander() { super(EntityAnadia.this, 0.5, 20); }
        @Override public boolean canUse() { return !isVehicle() && super.canUse(); }
        @Override public boolean canContinueToUse() { return !isVehicle() && super.canContinueToUse(); }
    }

    private class EntityAIPanicWhenHooked extends PanicGoal {
        EntityAIPanicWhenHooked() { super(EntityAnadia.this, 0.4); }
        @Override public boolean canUse() { return isVehicle() && staminaTicks > 0 && findRandomPosition(); }
        @Override public boolean canContinueToUse() { return isVehicle() && staminaTicks > 0 && !getNavigation().isDone(); }
    }

    private class EntityAIPanicWhenUnhooked extends PanicGoal {
        private int timeSinceUnhook;
        EntityAIPanicWhenUnhooked() { super(EntityAnadia.this, 2); }

        @Override
        public boolean canUse() {
            if (isVehicle()) timeSinceUnhook = staminaTicks > 0 ? 0 : 1;
            else if (timeSinceUnhook == 1 && !isNettable()) timeSinceUnhook = 2;
            else if (timeSinceUnhook >= 2) {
                timeSinceUnhook += 2;
                if (timeSinceUnhook >= 60) timeSinceUnhook = 0;
                else return findRandomPosition();
            }
            return false;
        }

        @Override
        public boolean canContinueToUse() {
            if (isVehicle() || ++timeSinceUnhook >= 60) timeSinceUnhook = 0;
            return timeSinceUnhook > 0 && !getNavigation().isDone();
        }
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (ANIMATION.equals(key)) refreshDimensions();
    }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pose) {
        float size = animation().getFloat("Size");
        return size > 0 ? EntityDimensions.scalable(size, size * 0.75F) : super.getDefaultDimensions(pose);
    }

    public ItemStack capture() {
        var stack = new ItemStack(ItemRegistry.ANADIA.get());
        var server = (ServerLevel) level();
        var params = new LootParams.Builder(server).withParameter(LootContextParams.THIS_ENTITY, this)
                .withParameter(LootContextParams.ORIGIN, position()).create(LootContextParamSets.CHEST);
        var data = lootState().copy();
        data.putString("id", BlockRegistry.id("anadia").toString());
        for (String part : new String[]{"head", "body", "tail"}) {
            boolean treasure = part.equals("body") && data.getBoolean("isTreasureUnlocked");
            if (data.contains(part + "Item") && !treasure) continue;
            var key = ResourceKey.create(Registries.LOOT_TABLE, BlockRegistry.id("entities/anadia_" + (treasure ? "treasure" : part)));
            var drops = server.getServer().reloadableRegistries().getLootTable(key).getRandomItems(params, random);
            data.put(part + "Item", drops.isEmpty() ? new CompoundTag() : drops.getFirst().save(server.registryAccess()));
        }
        data.putLong("rottingTime", level().getGameTime() + 24000);
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.put("Entity", data));
        if (hasCustomName()) stack.set(DataComponents.CUSTOM_NAME, getCustomName());
        return stack;
    }

    public boolean isNettable() {
        return nettableTicks > 0;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putIntArray("obstructionTicks", obstructionTicks);
        tag.putInt("escapeDelay", escapeDelay);
        tag.putInt("treasureTicks", treasureTicks);
        tag.putInt("staminaTicks", staminaTicks);
        tag.putInt("escapeTicks", escapeTicks);
        tag.putInt("nettableTicks", nettableTicks);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        int[] saved = tag.getIntArray("obstructionTicks");
        if (saved.length == 4) System.arraycopy(saved, 0, obstructionTicks, 0, 4);
        if (tag.contains("escapeDelay")) escapeDelay = tag.getInt("escapeDelay");
        if (tag.contains("treasureTicks")) treasureTicks = tag.getInt("treasureTicks");
        if (tag.contains("staminaTicks")) staminaTicks = tag.getInt("staminaTicks");
        if (tag.contains("escapeTicks")) escapeTicks = tag.getInt("escapeTicks");
        if (tag.contains("nettableTicks")) nettableTicks = tag.getInt("nettableTicks");
    }
}
