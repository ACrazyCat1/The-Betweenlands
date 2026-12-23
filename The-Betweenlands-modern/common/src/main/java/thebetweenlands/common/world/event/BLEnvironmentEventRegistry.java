package thebetweenlands.common.world.event;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import thebetweenlands.common.registries.BlockRegistry;

public final class BLEnvironmentEventRegistry extends SavedData {
    private static final ResourceLocation DIMENSION = BlockRegistry.id("betweenlands");
    private static final Factory<BLEnvironmentEventRegistry> FACTORY = new Factory<>(
            () -> new BLEnvironmentEventRegistry(new CompoundTag()),
            (tag, registries) -> new BLEnvironmentEventRegistry(tag), null);
    private final EventDenseFog denseFog = new EventDenseFog();

    private BLEnvironmentEventRegistry(CompoundTag tag) {
        denseFog.load(tag.getCompound(EventDenseFog.ID.toString()));
    }

    private static BLEnvironmentEventRegistry get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(FACTORY, "thebetweenlands_environment_events");
    }

    public static boolean isDenseFog(ServerLevel level) {
        return DIMENSION.equals(level.dimension().location()) && get(level).denseFog.isActive();
    }

    public static void tick(ServerLevel level) {
        if (DIMENSION.equals(level.dimension().location()) && level.tickRateManager().runsNormally()) {
            var events = get(level);
            events.denseFog.tick(level.random);
            events.setDirty();
        }
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        tag.put(EventDenseFog.ID.toString(), denseFog.save());
        return tag;
    }
}
