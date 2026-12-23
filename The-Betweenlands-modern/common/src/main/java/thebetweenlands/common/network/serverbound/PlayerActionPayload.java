package thebetweenlands.common.network.serverbound;

import java.util.function.Consumer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import thebetweenlands.common.capability.equipment.EnumEquipmentInventory;
import thebetweenlands.common.capability.equipment.EquipmentInventory;
import thebetweenlands.common.capability.recruitment.Puppeteer;
import thebetweenlands.common.entity.mobs.EntityChiromawTame;
import thebetweenlands.common.registries.BlockRegistry;

public record PlayerActionPayload(Action action, int index, int category) implements CustomPacketPayload {
    public enum Action { DOUBLE_JUMP, USE_RING, USE_SECONDARY_RING, EQUIP, UNEQUIP, CANCEL_RECRUITMENT }

    public static final Type<PlayerActionPayload> TYPE = new Type<>(BlockRegistry.id("player_action"));
    public static final StreamCodec<FriendlyByteBuf, PlayerActionPayload> CODEC =
            StreamCodec.ofMember(PlayerActionPayload::write, PlayerActionPayload::read);
    private static Consumer<PlayerActionPayload> sender;

    public PlayerActionPayload(Action action, int index) {
        this(action, index, 0);
    }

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
                if (player.level().getEntity(index) instanceof EntityChiromawTame pet) pet.doubleJump(player);
            }
            case USE_RING -> Puppeteer.useRing(player, 0);
            case USE_SECONDARY_RING -> Puppeteer.useRing(player, 1);
            case CANCEL_RECRUITMENT -> Puppeteer.of(player).cancel();
            case EQUIP -> {
                var inventory = player.getInventory();
                if (index >= 0 && index < inventory.getContainerSize()) {
                    EquipmentInventory.of(player).equip(player, inventory.getItem(index));
                }
            }
            case UNEQUIP -> EquipmentInventory.of(player).unequip(player, EnumEquipmentInventory.fromId(category), index);
        }
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeEnum(action);
        if (action == Action.DOUBLE_JUMP || action == Action.EQUIP || action == Action.UNEQUIP) buf.writeVarInt(index);
        if (action == Action.UNEQUIP) buf.writeVarInt(category);
    }

    public static PlayerActionPayload read(FriendlyByteBuf buf) {
        Action action = buf.readEnum(Action.class);
        return switch (action) {
            case DOUBLE_JUMP, EQUIP -> new PlayerActionPayload(action, buf.readVarInt());
            case UNEQUIP -> new PlayerActionPayload(action, buf.readVarInt(), buf.readVarInt());
            default -> new PlayerActionPayload(action, -1);
        };
    }

    @Override
    public Type<PlayerActionPayload> type() {
        return TYPE;
    }
}
