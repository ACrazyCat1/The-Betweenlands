package thebetweenlands.common.network.serverbound;

import java.util.function.Consumer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import thebetweenlands.common.capability.recruitment.Puppeteer;
import thebetweenlands.common.entity.mobs.EntityChiromawTame;
import thebetweenlands.common.registries.BlockRegistry;

public record PlayerActionPayload(Action action, int passengerId) implements CustomPacketPayload {
    public enum Action { DOUBLE_JUMP, USE_RING }

    public static final Type<PlayerActionPayload> TYPE = new Type<>(BlockRegistry.id("player_action"));
    public static final StreamCodec<FriendlyByteBuf, PlayerActionPayload> CODEC =
            StreamCodec.ofMember(PlayerActionPayload::write, PlayerActionPayload::read);
    private static Consumer<PlayerActionPayload> sender;

    public static void registerSender(Consumer<PlayerActionPayload> send) {
        sender = send;
    }

    public void send() {
        sender.accept(this);
    }

    public void handle(ServerPlayer player) {
        if (player == null || !player.isAlive() || player.isSpectator()) return;
        switch (action) {
            case DOUBLE_JUMP -> {
                if (player.level().getEntity(passengerId) instanceof EntityChiromawTame pet) {
                    pet.doubleJump(player);
                }
            }
            case USE_RING -> Puppeteer.useRing(player);
        }
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeEnum(action);
        if (action == Action.DOUBLE_JUMP) buf.writeVarInt(passengerId);
    }

    public static PlayerActionPayload read(FriendlyByteBuf buf) {
        Action action = buf.readEnum(Action.class);
        return new PlayerActionPayload(action, action == Action.DOUBLE_JUMP ? buf.readVarInt() : -1);
    }

    @Override
    public Type<PlayerActionPayload> type() {
        return TYPE;
    }
}
