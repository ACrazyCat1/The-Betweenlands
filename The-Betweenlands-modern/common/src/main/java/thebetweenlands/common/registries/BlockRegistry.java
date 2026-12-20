package thebetweenlands.common.registries;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public final class BlockRegistry {
    public static final String MOD_ID = "thebetweenlands";
    public static final ResourceLocation BETWEENSTONE = ResourceLocation.fromNamespaceAndPath(MOD_ID, "betweenstone");

    private BlockRegistry() {
    }

    public static Block createBetweenstone() {
        // Minecraft 1.12.2 multiplies setResistance(10) by 3 and divides by 5 for explosions.
        return new Block(BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(1.5F, 6.0F)
                .sound(SoundType.STONE));
    }
}
