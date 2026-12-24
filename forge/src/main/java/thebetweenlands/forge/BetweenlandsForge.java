package thebetweenlands.forge;

import net.minecraft.world.level.GameRules;
import thebetweenlands.common.capability.decay.DecayStats;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.PacketDistributor;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.network.MobEffectHandler;
import thebetweenlands.common.network.clientbound.MobEffectPayload;
import thebetweenlands.common.network.serverbound.PlayerActionPayload;
import thebetweenlands.common.world.storage.location.AmbienceSnapshot;
import com.mojang.serialization.MapCodec;
import java.util.function.Consumer;
import net.minecraft.core.Registry;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.common.SoundActions;

import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import thebetweenlands.common.fluid.BetweenlandsLiquid;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.EntityRegistry;
import thebetweenlands.common.registries.FluidRegistry;
import thebetweenlands.common.registries.Registries;
import thebetweenlands.common.registries.WorldgenRegistry;

@Mod(BlockRegistry.MOD_ID)
public final class BetweenlandsForge {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, BlockRegistry.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, BlockRegistry.MOD_ID);
    private static final DeferredRegister<MapCodec<? extends ChunkGenerator>> CHUNK_GENERATORS =
            DeferredRegister.create(net.minecraft.core.registries.Registries.CHUNK_GENERATOR, BlockRegistry.MOD_ID);

    private static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, BlockRegistry.MOD_ID);
    private static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(net.minecraft.core.registries.Registries.FLUID, BlockRegistry.MOD_ID);

    public BetweenlandsForge(FMLJavaModLoadingContext context) {
        DecayStats.decayRule = GameRules.register(
                "blDecay", GameRules.Category.PLAYER, GameRules.BooleanValue.create(true));
        var ambienceChannel = ChannelBuilder.named(AmbienceSnapshot.TYPE.id()).networkProtocolVersion(5).simpleChannel()
                .messageBuilder(AmbienceSnapshot.class, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(AmbienceSnapshot::write)
                .decoder(AmbienceSnapshot::read)
                .consumerMainThread((snapshot, payloadContext) -> AmbienceEnvironment.receive(snapshot))
                .add()
                .build();
        var actions = ChannelBuilder.named(PlayerActionPayload.TYPE.id()).networkProtocolVersion(1).simpleChannel()
                .messageBuilder(PlayerActionPayload.class, NetworkDirection.PLAY_TO_SERVER)
                .encoder(PlayerActionPayload::write)
                .decoder(PlayerActionPayload::read)
                .consumerMainThread((payload, packet) -> payload.handle(packet.getSender()))
                .add()
                .build();
        PlayerActionPayload.registerSender(payload -> actions.send(payload, PacketDistributor.SERVER.noArg()));
        var effectChannel = ChannelBuilder.named(MobEffectPayload.TYPE.id()).networkProtocolVersion(1).simpleChannel()
                .messageBuilder(MobEffectPayload.class, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(MobEffectPayload::write)
                .decoder(MobEffectPayload::read)
                .consumerMainThread((payload, payloadContext) -> MobEffectHandler.receive(payload))
                .add()
                .build();
        MobEffectPayload.registerSender((player, payload) -> effectChannel.send(payload, PacketDistributor.PLAYER.with(player)));
        AmbienceSnapshot.registerSender((player, snapshot) -> ambienceChannel.send(snapshot, PacketDistributor.PLAYER.with(player)));
        Registries.Side side = FMLEnvironment.dist == Dist.CLIENT ? Registries.Side.CLIENT : Registries.Side.SERVER;
        var liquidFactories = FluidRegistry.<FluidType>withFluidTypes(FLUID_TYPES::register,
                BetweenlandsForge::createFluidType, (liquid, type) -> new FluidRegistry.Factories(
                        () -> new BetweenlandsFluidType.Source(liquid, type),
                        () -> new BetweenlandsFluidType.Flowing(liquid, type)));
        Registries.INSTANCE.preInit(side, liquidFactories, FLUIDS::register, BLOCKS::register,
                ITEMS::register, BucketItem::new, CHUNK_GENERATORS::register);

        IEventBus bus = context.getModEventBus();
        bus.addListener((EntityAttributeCreationEvent event) -> {
            EntityRegistry.registerAttributes((type, attributes) -> event.put(type, attributes.build()));
        });
        FLUID_TYPES.register(bus);
        FLUIDS.register(bus);
        BLOCKS.register(bus);
        ITEMS.register(bus);
        CHUNK_GENERATORS.register(bus);
        Registries.INSTANCE.init(new WorldgenRegistry.RegistryRegistrar() {
            @Override
            public <T> void register(Registry<T> registry, Consumer<WorldgenRegistry.Registrar<T>> entries) {
                DeferredRegister<T> register = DeferredRegister.create(registry.key(), BlockRegistry.MOD_ID);
                entries.accept((name, factory) -> register.register(name, factory));
                register.register(bus);
            }
        });
    }

    private static FluidType createFluidType(BetweenlandsLiquid liquid) {
        return new BetweenlandsFluidType(liquid, FluidType.Properties.create()
                .descriptionId("block.thebetweenlands." + liquid.path())
                .density(liquid.density()).viscosity(liquid.viscosity()).temperature(liquid.temperature())
                .canPushEntity(liquid.isWater()).canSwim(liquid.isWater()).canDrown(liquid.isWater())
                .fallDistanceModifier(liquid.isWater() ? 0 : 1).canExtinguish(liquid.isWater())
                .canHydrate(liquid.isWater()).supportsBoating(liquid.isWater())
                .canConvertToSource(liquid == BetweenlandsLiquid.SWAMP_WATER)
                .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY));
    }
}
