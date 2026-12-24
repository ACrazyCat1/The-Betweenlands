package thebetweenlands.common.world.storage.location;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import thebetweenlands.common.registries.BlockRegistry;

public record AmbienceSnapshot(ResourceLocation dimension, List<AmbienceLocations.Location> locations, int weather, float snowTarget)
        implements CustomPacketPayload {
    public static final Type<AmbienceSnapshot> TYPE = new Type<>(BlockRegistry.id("ambience_locations"));
    public static final StreamCodec<FriendlyByteBuf, AmbienceSnapshot> CODEC =
            StreamCodec.ofMember(AmbienceSnapshot::write, AmbienceSnapshot::read);

    @FunctionalInterface
    public interface Sender {
        void send(ServerPlayer player, AmbienceSnapshot snapshot);
    }

    private static Sender sender;

    public AmbienceSnapshot {
        locations = List.copyOf(locations);
    }

    public static void registerSender(Sender send) {
        sender = send;
    }

    public void sendTo(ServerPlayer player) {
        sender.send(player, this);
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeResourceLocation(dimension);
        buf.writeVarInt(weather);
        buf.writeFloat(snowTarget);
        buf.writeVarInt(locations.size());
        for (var location : locations) {
            buf.writeNbt(location.save());
        }
    }

    public static AmbienceSnapshot read(FriendlyByteBuf buf) {
        var dimension = buf.readResourceLocation();
        int weather = buf.readVarInt();
        float snowTarget = buf.readFloat();
        int count = buf.readVarInt();
        var locations = new ArrayList<AmbienceLocations.Location>();
        for (int i = 0; i < count; i++) {
            locations.add(AmbienceLocations.Location.load(buf.readNbt()));
        }
        return new AmbienceSnapshot(dimension, locations, weather, snowTarget);
    }

    @Override
    public Type<AmbienceSnapshot> type() {
        return TYPE;
    }
}
