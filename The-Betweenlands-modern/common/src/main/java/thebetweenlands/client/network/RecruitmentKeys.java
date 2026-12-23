package thebetweenlands.client.network;

import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public final class RecruitmentKeys {
    public static final KeyMapping USE_RING = new KeyMapping("key.use_ring", GLFW.GLFW_KEY_R, "key.categories.betweenlands");

    private RecruitmentKeys() {}
}
