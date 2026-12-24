package thebetweenlands.util;

import java.util.Optional;
import org.jetbrains.annotations.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class StatePropertyHelper {
    public static <T extends Comparable<T>> Optional<T> getPropertyOptional(@Nullable BlockState state, Property<T> property) {
        return state == null ? Optional.empty() : state.getOptionalValue(property);
    }

    public static <T extends Comparable<T>> T getStatePropertySafely(@Nullable BlockEntity entity,
            Class<? extends Block> block, Property<T> property, T fallback) {
        if (entity == null || entity.getLevel() == null) return fallback;
        BlockState state = entity.getLevel().getBlockState(entity.getBlockPos());
        return block.isInstance(state.getBlock()) ? getPropertyOptional(state, property).orElse(fallback) : fallback;
    }

    public static <T extends BlockEntity> T getTileEntityThreadSafe(BlockGetter world, BlockPos pos, Class<T> type) {
        BlockEntity entity = world instanceof net.minecraft.world.level.chunk.LevelChunk chunk
                ? chunk.getBlockEntity(pos, net.minecraft.world.level.chunk.LevelChunk.EntityCreationType.CHECK)
                : world.getBlockEntity(pos);
        return type.isInstance(entity) ? type.cast(entity) : null;
    }
}
