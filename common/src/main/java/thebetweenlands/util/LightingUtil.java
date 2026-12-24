package thebetweenlands.util;

public class LightingUtil {
    public static final LightingUtil INSTANCE = new LightingUtil();

    private int lastLight, light;

    public int packedLight() {
        return light;
    }

    /**
     * Sets the currently used lighting (0 - 255).
     * Use {@link LightingUtil#revert()} after rendering to revert to previous lighting.
     *
     * @param lighting
     */
    public void setLighting(int lighting) {
        lastLight = light;
        int value = Math.round(238.0f / 255.0f * lighting);
        light = value | (value << 16);
    }

    /**
     * Reverts the lighting to the previous state.
     */
    public void revert() {
        light = lastLight;
    }
}
