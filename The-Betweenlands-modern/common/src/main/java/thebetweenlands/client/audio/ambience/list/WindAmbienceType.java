package thebetweenlands.client.audio.ambience.list;

import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.Level;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.audio.ambience.AmbienceLayer;
import thebetweenlands.client.audio.ambience.AmbienceType;
import thebetweenlands.client.audio.ambience.AmbienceRegistry;
import thebetweenlands.common.registries.SoundRegistry;

public class WindAmbienceType extends AmbienceType {
    @Override
    public boolean isActive() {
        Entity ridingEntity = this.getPlayer().getVehicle();
        return AmbienceEnvironment.isEntity(ridingEntity, "grapping_hook_node") || AmbienceEnvironment.isFlyingMount(ridingEntity);
    }

    @Override
    public AmbienceLayer getAmbienceLayer() {
        return AmbienceRegistry.DETAIL_LAYER;
    }

    @Override
    public int getFadeTime() {
        return 10;
    }

    private double getVelocity(Entity entity) {
        double dx = entity.getX() - entity.xo;
        double dy = entity.getY() - entity.yo;
        double dz = entity.getZ() - entity.zo;
        return Math.sqrt(dx*dx + dy*dy + dz*dz);
    }

    private double getSoundVariation(Entity entity) {
        return (Math.sin(entity.tickCount * 0.1D) + 1) / 2.0D * (Math.cos(entity.tickCount * 0.2D) + 1) / 2.0D * (Math.sin(entity.tickCount * 0.3D) + 1) / 2.0D * (Math.cos(entity.tickCount * 0.4D) + 1) / 2.0D;
    }

    @Override
    public float getVolume() {
        Entity ridingEntity = this.getPlayer().getVehicle();
        if (ridingEntity != null) {
            return (1.0F - (float) Math.pow(1.0F - Math.min((float) this.getVelocity(ridingEntity) * 1.5F, 2.0F) / 2.0F, 1 / 2.0F)) * 1.25F * (float) (1 - this.getSoundVariation(this.getPlayer()) * 0.5D);
        }
        return 0.0F;
    }

    @Override
    public float getPitch() {
        Entity ridingEntity = this.getPlayer().getVehicle();
        if (ridingEntity != null) {
            return 0.9F + (1.0F - (float) Math.pow(1.0F - Math.min((float) this.getVelocity(ridingEntity) * 1.5F, 4.0F) / 4.0F, 1 / 2.0F)) * 1.8F * (float) (1 - this.getSoundVariation(this.getPlayer()) * 0.5D);
        }
        return 1.0F;
    }

    @Override
    public SoundEvent getSound() {
        return SoundRegistry.ROPE_SWING;
    }

    @Override
    public float getLowerPriorityVolume() {
        return 1;
    }

    @Override
    public boolean isActiveInWorld(Level world) {
        return true;
    }
}
