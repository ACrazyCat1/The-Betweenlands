package thebetweenlands.client;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.BlockAndTintGetter;
import thebetweenlands.common.registries.BlockRegistry;

public final class SwampWaterColors {
    public static final ResourceLocation STILL = BlockRegistry.id("block/swamp_water_still");
    public static final ResourceLocation FLOW = BlockRegistry.id("block/swamp_water_flowing");
    public static final int DEFAULT = 0x184220;

    private SwampWaterColors() {
    }

    public static int tint(BlockAndTintGetter world, BlockPos pos) {
        if (world == null || pos == null) {
            return DEFAULT;
        }
        int color = BiomeColors.getAverageWaterColor(world, pos);
        float surface = Mth.clamp((pos.getY() - 15) / 95.0F, 0.0F, 1.0F);
        int red = Math.round(Mth.lerp(surface, 19, (color >> 16) & 255));
        int green = Math.round(Mth.lerp(surface, 24, (color >> 8) & 255));
        int blue = Math.round(Mth.lerp(surface, 68, color & 255));
        return red << 16 | green << 8 | blue;
    }
}
