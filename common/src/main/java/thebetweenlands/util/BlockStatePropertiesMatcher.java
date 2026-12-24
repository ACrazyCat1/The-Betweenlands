package thebetweenlands.util;

import com.google.common.base.Predicate;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.predicate.BlockStatePredicate;

public class BlockStatePropertiesMatcher implements Predicate<BlockState> {
	private final BlockStatePredicate matcher;

	private BlockStatePropertiesMatcher(BlockStatePredicate matcher) {
		this.matcher = matcher;
	}

	public static BlockStatePropertiesMatcher forBlockState(BlockState state, Property<?>... properties) {
		BlockStatePredicate matcher = BlockStatePredicate.forBlock(state.getBlock());
		if(properties == null || properties.length == 0)
			properties = state.getBlock().getStateDefinition().getProperties().toArray(new Property<?>[0]);
		for(Property<?> property : properties) {
			Object value = state.getValue(property);
			matcher.where(property, (obj) -> (obj == null && value == null) || (obj != null && obj.equals(value)));
		}
		return new BlockStatePropertiesMatcher(matcher);
	}

	@Override
	public boolean apply(BlockState input) {
		return this.matcher.test(input);
	}
}
