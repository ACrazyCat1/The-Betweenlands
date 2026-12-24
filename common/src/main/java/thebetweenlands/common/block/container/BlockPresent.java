package thebetweenlands.common.block.container;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.WorldgenRegistry;
import thebetweenlands.common.tile.TileEntityLootVessel;

public final class BlockPresent extends Block implements EntityBlock {
    public static final EnumProperty<DyeColor> COLOR = EnumProperty.create("color", DyeColor.class);
    private static final ResourceKey<LootTable> LOOT = ResourceKey.create(Registries.LOOT_TABLE, BlockRegistry.id("loot/present_loot"));
    private static final VoxelShape SHAPE = box(0.96, 0, 0.96, 15.04, 13.12, 15.04);

    public BlockPresent(Properties properties) {
        super(properties.noOcclusion().noLootTable());
        registerDefaultState(defaultBlockState().setValue(COLOR, DyeColor.RED));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(COLOR);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return TileEntityLootVessel.present(pos, state);
    }

    public static void place(ServerLevel level, BlockPos pos) {
        var color = DyeColor.byId(level.random.nextInt(16));
        level.setBlockAndUpdate(pos, WorldgenRegistry.block("present").defaultBlockState().setValue(COLOR, color));
        if (level.getBlockEntity(pos) instanceof TileEntityLootVessel gift) {
            gift.setLootTable(LOOT, level.random.nextLong());
            gift.setChanged();
        }
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        if (level instanceof ServerLevel server) place(server, pos);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof TileEntityLootVessel gift) {
            gift.unpackLootTable(player);
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        if (!level.isClientSide && !state.is(replacement.getBlock())
                && level.getBlockEntity(pos) instanceof TileEntityLootVessel gift) {
            Containers.dropContents(level, pos, gift);
        }
        super.onRemove(state, level, pos, replacement, moving);
    }
}
