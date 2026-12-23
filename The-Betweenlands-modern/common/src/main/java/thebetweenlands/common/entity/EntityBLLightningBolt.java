package thebetweenlands.common.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.registries.EntityRegistry;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public final class EntityBLLightningBolt extends LightningBolt {
    private static final byte STRIKE = 80;
    private BlockPos start;
    private int delay = 60;
    private boolean floating;

    public EntityBLLightningBolt(EntityType<? extends LightningBolt> type, Level level) {
        super(type, level);
    }

    public static void spawn(ServerLevel level, BlockPos target, boolean floating) {
        var bolt = new EntityBLLightningBolt(EntityRegistry.LIGHTNING.type().get(), level);
        bolt.moveTo(Vec3.atBottomCenterOf(target));
        bolt.delay = floating ? 50 : 400;
        bolt.floating = floating;
        bolt.start = target.offset(level.random.nextInt(40) - 20, 80, level.random.nextInt(40) - 20);
        level.addFreshEntity(bolt);
    }

    // Send the remaining delay at tracking time, including for players entering range mid-warning.
    @Override
    public ClientboundAddEntityPacket getAddEntityPacket(ServerEntity tracker) {
        int dx = start().getX() - getBlockX() + 20;
        int dz = start().getZ() - getBlockZ() + 20;
        int data = (delay << 13) | (floating ? 4096 : 0) | (dz << 6) | dx;
        return new ClientboundAddEntityPacket(this, tracker, data);
    }

    @Override
    public void recreateFromPacket(ClientboundAddEntityPacket packet) {
        super.recreateFromPacket(packet);
        int data = packet.getData();
        delay = data >>> 13;
        floating = (data & 4096) != 0;
        start = blockPosition().offset((data & 63) - 20, 80, ((data >> 6) & 63) - 20);
    }

    public BlockPos start() {
        if (start == null) start = blockPosition().above(80);
        return start;
    }

    public boolean floating() {
        return floating;
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event == STRIKE) {
            delay = 6;
            EntityVisuals.tick("lightning_strike", this);
        } else {
            super.handleEntityEvent(event);
        }
    }

    @Override
    public void tick() {
        // LightningBolt.tick would add immediate vanilla flashes, fire and damage.
        baseTick();
        delay = Math.max(0, delay - 1);
        if (!(level() instanceof ServerLevel level)) {
            if (delay > 0 && delay <= 4) level().setSkyFlashTime(2);
            if (delay < 30 || tickCount % (delay / 20 + 1) == 0) EntityVisuals.tick("lightning", this);
            return;
        }
        if (delay == 6) {
            level.playSound(null, getX(), getY(), getZ(), SoundRegistry.THUNDER, SoundSource.WEATHER,
                    10000, 0.8F + random.nextFloat() * 0.2F);
            level.playSound(null, getX(), getY(), getZ(), SoundRegistry.LIGHTNING, SoundSource.WEATHER,
                    2, 0.5F + random.nextFloat() * 0.2F);
            level.broadcastEntityEvent(this, STRIKE);
        } else if (delay == 0) {
            discard();
        } else if (delay <= 4) {
            if (delay == 4) ignite(level);
            strike(level);
        }
    }

    private void ignite(ServerLevel level) {
        BlockPos pos = blockPosition();
        if (!level.getGameRules().getBoolean(GameRules.RULE_DOFIRETICK)
                || (level.getDifficulty() != Difficulty.NORMAL && level.getDifficulty() != Difficulty.HARD)
                || !level.hasChunksAt(pos.offset(-10, -10, -10), pos.offset(10, 10, 10))) return;
        for (int i = 0; i < 5; i++) {
            BlockPos candidate = i == 0 ? pos : pos.offset(random.nextInt(3) - 1, random.nextInt(3) - 1,
                    random.nextInt(3) - 1);
            var fire = Blocks.FIRE.defaultBlockState();
            if (level.isEmptyBlock(candidate) && fire.canSurvive(level, candidate)) {
                level.setBlockAndUpdate(candidate, fire);
            }
        }
    }

    private void strike(ServerLevel level) {
        // Legacy hit testing uses the north edge of the start block, unlike the visible arc.
        var origin = new Vec3(start().getX() + 0.5, start.getY(), start.getZ());
        Vec3 delta = position().subtract(origin);
        Vec3 direction = delta.normalize();
        int steps = Mth.ceil(delta.length() / 10);
        for (int i = 1; i <= steps; i++) {
            Vec3 center = origin.add(delta.scale(1F / steps * i));
            for (var entity : level.getEntities(this, AABB.ofSize(center, 10, 10, 10))) {
                if (entity instanceof LightningBolt) continue;
                Vec3 offset = entity.position().subtract(origin);
                if (offset.subtract(direction.scale(direction.dot(offset))).lengthSqr() >= 25) continue;
                if (entity instanceof ItemEntity item) {
                    convert(level, item);
                } else {
                    entity.thunderHit(level, this);
                }
            }
        }
    }

    private static void convert(ServerLevel level, ItemEntity item) {
        ItemStack stack = item.getItem();
        if (stack.is(ItemRegistry.CHIROBARB_ERUPTER.get())) {
            item.setItem(new ItemStack(ItemRegistry.CHIROBARB_SHOCK_ERUPTER.get(), stack.getCount()));
        } else if ((stack.is(ItemRegistry.ANGLER_TOOTH_ARROW.get()) || stack.is(ItemRegistry.BASILISK_ARROW.get())
                || stack.is(ItemRegistry.OCTINE_ARROW.get()) || stack.is(ItemRegistry.POISONED_ANGLER_TOOTH_ARROW.get())
                || stack.is(ItemRegistry.SLUDGE_WORM_ARROW.get())) && level.random.nextInt(5) == 0) {
            int converted = 1 + level.random.nextInt(Math.min(5, stack.getCount()));
            if (converted == stack.getCount()) item.discard();
            else item.setItem(stack.copyWithCount(stack.getCount() - converted));
            level.addFreshEntity(new ItemEntity(level, item.getX(), item.getY(), item.getZ(),
                    new ItemStack(ItemRegistry.SHOCK_ARROW.get(), converted)));
        }
    }
}
