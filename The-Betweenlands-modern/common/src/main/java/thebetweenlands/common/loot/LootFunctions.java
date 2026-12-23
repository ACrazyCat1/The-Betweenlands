package thebetweenlands.common.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.entity.mobs.EntityModelMob;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.registries.WorldgenRegistry.Registrar;

public final class LootFunctions {
    private LootFunctions() {
    }

    public static void register(Registrar<LootItemFunctionType<?>> registrar) {
        registrar.register("set_meta_from_array", () -> Meta.TYPE);
        registrar.register("set_count_from_anadia", () -> Count.TYPE);
        registrar.register("set_anadia_properties", () -> Fish.TYPE);
    }

    private record Meta(List<Integer> data) implements LootItemFunction {
        static final LootItemFunctionType<Meta> TYPE = new LootItemFunctionType<>(
                Codec.INT.listOf().fieldOf("data").xmap(Meta::new, Meta::data));

        public LootItemFunctionType<Meta> getType() { return TYPE; }

        public ItemStack apply(ItemStack stack, LootContext context) {
            if (data.isEmpty()) return stack;
            return LegacyItem.setMetadata(stack, data.get(context.getRandom().nextInt(data.size())));
        }
    }

    private record Count(float start, float end, int min, int max) implements LootItemFunction {
        static final LootItemFunctionType<Count> TYPE = new LootItemFunctionType<>(RecordCodecBuilder.mapCodec(b -> b.group(
                Codec.FLOAT.fieldOf("size_start").forGetter(Count::start),
                Codec.FLOAT.fieldOf("size_end").forGetter(Count::end),
                Codec.INT.fieldOf("min_count").forGetter(Count::min),
                Codec.INT.fieldOf("max_count").forGetter(Count::max)).apply(b, Count::new)));

        public LootItemFunctionType<Count> getType() { return TYPE; }

        public ItemStack apply(ItemStack stack, LootContext context) {
            if (context.getParamOrNull(LootContextParams.THIS_ENTITY) instanceof EntityModelMob fish && end > start) {
                float size = fish.lootState().getFloat("fishSize");
                int count = min + Mth.floor((Mth.clamp(size, start, end) - start) / (end - start) * (max - min));
                if (count <= stack.getMaxStackSize()) stack.setCount(count);
            }
            return stack;
        }
    }

    private record Fish(boolean randomize, boolean lootFish, boolean rotten) implements LootItemFunction {
        static final LootItemFunctionType<Fish> TYPE = new LootItemFunctionType<>(RecordCodecBuilder.mapCodec(b -> b.group(
                Codec.BOOL.fieldOf("randomize").forGetter(Fish::randomize),
                Codec.BOOL.fieldOf("loot_fish").forGetter(Fish::lootFish),
                Codec.BOOL.optionalFieldOf("rotten", false).forGetter(Fish::rotten)).apply(b, Fish::new)));

        public LootItemFunctionType<Fish> getType() { return TYPE; }

        public ItemStack apply(ItemStack stack, LootContext context) {
            if (!stack.is(ItemRegistry.ANADIA.get())) return stack;
            var level = context.getLevel();
            var id = BlockRegistry.id("anadia");
            if (!(BuiltInRegistries.ENTITY_TYPE.get(id).create(level) instanceof EntityModelMob fish)) return stack;
            Vec3 origin = context.getParamOrNull(LootContextParams.ORIGIN);
            fish.setPos(origin == null ? Vec3.ZERO : origin);
            var params = new LootParams.Builder(level).withParameter(LootContextParams.THIS_ENTITY, fish)
                    .withParameter(LootContextParams.ORIGIN, fish.position()).create(LootContextParamSets.CHEST);
            CompoundTag data = fish.lootState();
            data.putString("id", id.toString());
            if (randomize) {
                var random = context.getRandom();
                int head = random.nextInt(3);
                int body = random.nextInt(3);
                int tail = random.nextInt(3);
                float size = Math.round(Math.max(0.125F, random.nextFloat()) * 16F) / 16F;
                data.putByte("headType", (byte) head);
                data.putByte("bodyType", (byte) body);
                data.putByte("tailType", (byte) tail);
                data.putFloat("fishSize", size);
                var biome = level.getBiome(fish.blockPosition());
                int color = biome.is(BlockRegistry.id("deep_waters")) ? 3 : biome.is(BlockRegistry.id("patchy_islands")) ? 5
                        : biome.is(BlockRegistry.id("coarse_islands")) || biome.is(BlockRegistry.id("raised_isles")) ? 4 : 2;
                data.putByte("fishColour", (byte) color);
                float stamina = Math.max(Math.round(size * (head + 1) + body + 1 + (tail + 1) * 2F) / 2F, 3.5F);
                data.putBoolean("isTreasureFish", color == 3 ? stamina >= 4.5F && size >= 0.5F : stamina >= 5 && size >= 0.875F);
                rollPart(context, params, data, "head", "head");
                rollPart(context, params, data, "body", "body");
                rollPart(context, params, data, "tail", "tail");
            }
            rollPart(context, params, data, "body", lootFish ? "treasure" : "body");
            data.putBoolean("isTreasureUnlocked", lootFish);
            data.putLong("rottingTime", level.getGameTime() + (rotten ? 0 : 24000));
            CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.put("Entity", data.copy()));
            return stack;
        }

        private static void rollPart(LootContext context, LootParams params, CompoundTag data, String part, String table) {
            var level = context.getLevel();
            var key = ResourceKey.create(Registries.LOOT_TABLE, BlockRegistry.id("entities/anadia_" + table));
            var drops = level.getServer().reloadableRegistries().getLootTable(key).getRandomItems(params, context.getRandom());
            data.put(part + "Item", drops.isEmpty() ? new CompoundTag() : drops.getFirst().save(level.registryAccess()));
        }
    }
}
