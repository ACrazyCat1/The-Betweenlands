package thebetweenlands.common.entity.draeton;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.EntityModelObject;
import thebetweenlands.common.inventory.container.DraetonInventory;
import thebetweenlands.common.inventory.container.StationMenu;

public final class EntityDraeton extends EntityModelObject {
    private final DraetonInventory storage = new DraetonInventory(this);

    public EntityDraeton(EntityType<? extends EntityModelObject> type, Level level) {
        super(type, level, "draeton");
    }

    @Override
    public InteractionResult interactAt(Player player, Vec3 hit, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;
        if (level().isClientSide) return InteractionResult.SUCCESS;
        if (player.isSpectator() || !storage.inReach(player)) return InteractionResult.PASS;
        // The model currently has a single hit box. Resolve the four carriage corners in local space.
        Vec3 local = hit.yRot(getYRot() * ((float) Math.PI / 180));
        if (player.isShiftKeyDown()) {
            storage.open(player, StationMenu.DRAETON_UPGRADES);
        } else if (local.y > 1) {
            storage.open(player, StationMenu.DRAETON_BURNER);
        } else {
            int index = (local.x < 0 ? 1 : 0) + (local.z < 0 ? 2 : 0);
            if (Math.abs(local.x) < 0.375 || !storage.openUpgrade(player, index)) {
                storage.open(player, StationMenu.DRAETON_UPGRADES);
            }
        }
        return InteractionResult.CONSUME;
    }

    @Override
    public void tick() {
        super.tick();
        if (level() instanceof ServerLevel server) storage.tick(server);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (!isAlive() || isInvulnerableTo(source)) return false;
        if (!level().isClientSide) storage.dropAll();
        return super.hurt(source, amount);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        storage.load(tag);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        storage.save(tag);
    }
}
