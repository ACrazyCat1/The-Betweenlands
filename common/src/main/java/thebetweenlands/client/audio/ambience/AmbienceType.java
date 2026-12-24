package thebetweenlands.client.audio.ambience;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.Level;
import thebetweenlands.client.render.sky.BetweenlandsSkyEffects;

public abstract class AmbienceType {
    public abstract boolean isActive();

    private LocalPlayer player;

    public LocalPlayer getPlayer() {
        return this.player;
    }

    void setPlayer(LocalPlayer player) {
        this.player = player;
    }

    /**
     * Returns whether this ambience type is active in the specified world.
     * @param world
     * @return
     */
    public boolean isActiveInWorld(Level world) {
        return world.dimension().location().equals(BetweenlandsSkyEffects.ID);
    }

    /**
     * Defines the compatibility and priorities with other playing ambient tracks in the same layer
     */
    public AmbienceLayer getAmbienceLayer() {
        return AmbienceRegistry.BASE_LAYER;
    }

    /**
     * Defines the priority over other ambient tracks.
     * Higher number means higher priority.
     * @return
     */
    public int getPriority() {
        return 0;
    }

    /**
     * Returns the ambient music track.
     * @return
     */
    public abstract SoundEvent getSound();

    /**
     * Returns the sound category
     * @return
     */
    public SoundSource getCategory() {
        return SoundSource.AMBIENT;
    }

    /**
     * Returns the default volume of this ambience
     * @return
     */
    public float getVolume() {
        return 1.0F;
    }

    /**
     * Returns the pitch of this ambience
     * @return
     */
    public float getPitch() {
        return 1.0F;
    }

    /**
     * Returns whether this ambience stops music from playing
     * @return
     */
    public boolean stopsMusic() {
        return false;
    }

    /**
     * Returns the start delay in ticks
     * @return
     */
    public int getDelay() {
        return 0;
    }

    /**
     * Returns the fading time in ticks
     * @return
     */
    public int getFadeTime() {
        return 20;
    }

    /**
     * Returns the volume that lower priority ambiences should be clamped to.
     * Return <= 0 if other sounds should should stop playing completely.
     * @return
     */
    public float getLowerPriorityVolume() {
        return -1F;
    }
}
