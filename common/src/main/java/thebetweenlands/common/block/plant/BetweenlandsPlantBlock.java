package thebetweenlands.common.block.plant;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.registries.BlockRegistry;

public class BetweenlandsPlantBlock extends BushBlock {
    private static final MapCodec<BetweenlandsPlantBlock> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(propertiesCodec(), TagKey.codec(Registries.BLOCK).fieldOf("soil").forGetter(block -> block.soil))
                    .apply(instance, BetweenlandsPlantBlock::new));
    public static final TagKey<Block> PLANT_SOIL = TagKey.create(Registries.BLOCK, BlockRegistry.id("plant_soil"));
    public static final TagKey<Block> CAVE_PLANT_SOIL = TagKey.create(Registries.BLOCK, BlockRegistry.id("cave_plant_soil"));
    private static final VoxelShape SHAPE = box(1.6, 0, 1.6, 14.4, 12.8, 14.4);
    private final TagKey<Block> soil;

    public BetweenlandsPlantBlock(Properties properties, TagKey<Block> soil) {
        super(properties);
        this.soil = soil;
    }

    @Override
    protected MapCodec<? extends BetweenlandsPlantBlock> codec() {
        return CODEC;
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.is(soil);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return context.getLevel().isEmptyBlock(context.getClickedPos().above()) ? defaultBlockState() : null;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Vec3 offset = state.getOffset(level, pos);
        return SHAPE.move(offset.x, offset.y, offset.z);
    }
}
