package thebetweenlands.common.world.event;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import thebetweenlands.common.registries.BlockRegistry;

public final class EventAuroras extends TimedEnvironmentEvent {
    public static final ResourceLocation ID = BlockRegistry.id("auroras");
    private final EnvironmentEvent[] conflicts;
    private int auroraType;

    EventAuroras(EnvironmentEvent... conflicts) {
        this.conflicts = conflicts;
    }

    @Override
    protected int getOffTime(RandomSource random) {
        return 28000 + random.nextInt(8000);
    }

    @Override
    protected int getOnTime(RandomSource random) {
        return 8000 + random.nextInt(5000);
    }

    @Override
    protected void onActivate(RandomSource random) {
        auroraType = random.nextInt(3);
    }

    public int getAuroraType() {
        return auroraType;
    }

    @Override
    protected boolean canActivate() {
        for (var event : conflicts) {
            if (event.isActive()) return false;
        }
        return true;
    }

    @Override
    public void tick(RandomSource random) {
        boolean blocked = !canActivate();
        if (isActive() || !blocked) super.tick(random);
        // The original caps both the active countdown and the paused wait before activation.
        if (blocked) limitRemainingTicks(500);
    }

    @Override
    void load(CompoundTag tag) {
        super.load(tag);
        auroraType = Math.clamp(tag.getShort("auroraType"), 0, 2);
    }

    @Override
    CompoundTag save() {
        var tag = super.save();
        tag.putShort("auroraType", (short) auroraType);
        return tag;
    }
}
