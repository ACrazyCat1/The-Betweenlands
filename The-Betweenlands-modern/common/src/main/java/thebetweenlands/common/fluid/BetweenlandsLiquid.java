package thebetweenlands.common.fluid;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.MapColor;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.WorldgenRegistry;

public enum BetweenlandsLiquid {
    SWAMP_WATER("swamp_water", 1000, 1000, 295),
    STAGNANT_WATER("stagnant_water", 1000, 1000, 295),
    TAR("tar", 2000, 2000, 330),
    RUBBER("rubber", 1200, 1500, 295);

    private final String name;
    private final int density;
    private final int viscosity;
    private final int temperature;

    BetweenlandsLiquid(String name, int density, int viscosity, int temperature) {
        this.name = name;
        this.density = density;
        this.viscosity = viscosity;
        this.temperature = temperature;
    }

    public String path() {
        return name;
    }

    public String flowingPath() {
        return "flowing_" + name;
    }

    public String bucketPath() {
        return name + "_bucket";
    }

    public FlowingFluid source() {
        return (FlowingFluid) BuiltInRegistries.FLUID.get(BlockRegistry.id(name));
    }

    public FlowingFluid flowing() {
        return (FlowingFluid) BuiltInRegistries.FLUID.get(BlockRegistry.id(flowingPath()));
    }

    public BlockState sourceBlock() {
        return WorldgenRegistry.block(name).defaultBlockState();
    }

    public ResourceLocation stillTexture() {
        return BlockRegistry.id("block/" + name + "_still");
    }

    public ResourceLocation flowingTexture() {
        return BlockRegistry.id("block/" + name + "_flowing");
    }

    public int density() {
        return density;
    }

    public int viscosity() {
        return viscosity;
    }

    public int temperature() {
        return temperature;
    }

    public boolean isWater() {
        return this == SWAMP_WATER || this == STAGNANT_WATER;
    }

    public BlockBehaviour.Properties blockProperties() {
        var properties = BlockBehaviour.Properties.ofFullCopy(Blocks.WATER);
        return this == TAR ? properties.mapColor(MapColor.COLOR_BLACK) : properties;
    }
}
