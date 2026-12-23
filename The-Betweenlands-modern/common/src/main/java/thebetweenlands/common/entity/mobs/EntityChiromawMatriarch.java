package thebetweenlands.common.entity.mobs;

import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.projectiles.EntityChiromawDroppings;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class EntityChiromawMatriarch extends EntityModelMob {
    public EntityChiromawMatriarch(EntityType<? extends EntityChiromawMatriarch> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes(double health) {
        return createMobAttributes().add(Attributes.MAX_HEALTH, health);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(5, new AIPoop());
    }

    public class AIPoop extends Goal {
        @Override public boolean canUse() {
            return EntityChiromawMatriarch.this.animation().getFloat("Nesting") == 0 && EntityChiromawMatriarch.this.getRandom().nextInt(10) == 0;
        }

        @Override public boolean canContinueToUse() { return false; }

        @Override
        public void tick() {
            Level level = EntityChiromawMatriarch.this.level();
            BlockPos pos = EntityChiromawMatriarch.this.blockPosition();
            int height = pos.getY() - level.getHeight(Heightmap.Types.MOTION_BLOCKING, pos.getX(), pos.getZ());
            if (height < 16) return;
            var below = EntityChiromawMatriarch.this.getBoundingBox().inflate(0.625, height, 0.625).move(0, -height / 2.0, 0);
            var players = level.getEntitiesOfClass(Player.class, below, Player::isAlive);
            if (players.isEmpty()) return;
            BlockPos center = players.getFirst().blockPosition();
            var sites = new ArrayList<BlockPos>();
            for (var site : BlockPos.betweenClosed(center.offset(-1, 0, -1), center.offset(1, 2, 1))) {
                if (level.isEmptyBlock(site) && level.canSeeSky(site)) sites.add(site.immutable());
            }
            if (sites.isEmpty()) return;
            Collections.shuffle(sites);
            var site = sites.getFirst();
            var drop = (EntityChiromawDroppings) BuiltInRegistries.ENTITY_TYPE
                    .get(BlockRegistry.id("chiromaw_droppings")).create(level);
            drop.setOwner(EntityChiromawMatriarch.this);
            drop.setPos(site.getX() + 0.5, pos.getY(), site.getZ() + 0.5);
            level.addFreshEntity(drop);
            EntityChiromawMatriarch.this.playSound(SoundRegistry.CHIROMAW_MATRIARCH_POOP, 0.5F,
                    1 + (level.random.nextFloat() - level.random.nextFloat()) * 0.8F);
        }
    }
}
