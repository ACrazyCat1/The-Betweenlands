package thebetweenlands.common.network.clientbound;

import java.util.function.BiConsumer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.registries.BlockRegistry;

// Send positions because the egg can disappear and the mummy may not yet be tracked.
public record MobEffectPayload(Effect effect, ResourceLocation dimension, Vec3 position) implements CustomPacketPayload {
    public static final Type<MobEffectPayload> TYPE = new Type<>(BlockRegistry.id("mob_effect"));
    public static final StreamCodec<FriendlyByteBuf, MobEffectPayload> CODEC =
            StreamCodec.ofMember(MobEffectPayload::write, MobEffectPayload::read);
    private static BiConsumer<ServerPlayer, MobEffectPayload> sender;

    public enum Effect {
        DRUID_TELEPORT(64), SNAIL_HATCH(32), MUMMY_SUMMON(64), WIGHT_VOLATILE(32);

        private final int range;

        Effect(int range) {
            this.range = range;
        }

        public void send(Entity entity) {
            if (!(entity.level() instanceof ServerLevel level)) return;
            Vec3 pos = entity.position();
            Vec3 center = this == DRUID_TELEPORT ? pos.add(0.5, 1, 0.5) : pos;
            var payload = new MobEffectPayload(this, level.dimension().location(), pos);
            for (ServerPlayer player : level.players()) {
                if (player.distanceToSqr(center) < range * range) sender.accept(player, payload);
            }
        }
    }

    public static void registerSender(BiConsumer<ServerPlayer, MobEffectPayload> send) {
        sender = send;
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeEnum(effect);
        buf.writeResourceLocation(dimension);
        buf.writeVec3(position);
    }

    public static MobEffectPayload read(FriendlyByteBuf buf) {
        return new MobEffectPayload(buf.readEnum(Effect.class), buf.readResourceLocation(), buf.readVec3());
    }

    @Override
    public Type<MobEffectPayload> type() {
        return TYPE;
    }
}
