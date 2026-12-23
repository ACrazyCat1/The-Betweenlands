package thebetweenlands.common.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.concurrent.TimeUnit;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;
import thebetweenlands.common.registries.ItemRegistry;
import thebetweenlands.common.registries.WorldgenRegistry.Registrar;

public final class LootConditions {
    private LootConditions() {
    }

    public static void register(Registrar<LootItemConditionType> registrar) {
        registrar.register("has_talisman_piece", () -> Talisman.TYPE);
        registrar.register("entity_property", () -> Property.TYPE);
        registrar.register("loot_modifier", () -> Modifier.TYPE);
        registrar.register("event_active", () -> Event.TYPE);
        registrar.register("shared_pool", () -> Shared.POOL);
        registrar.register("from_shared_pool", () -> Shared.ENTRY);
    }

    private record Talisman(int piece, boolean present) implements LootItemCondition {
        static final LootItemConditionType TYPE = new LootItemConditionType(RecordCodecBuilder.<Talisman>mapCodec(b -> b.group(
                Codec.intRange(1, 4).fieldOf("piece").forGetter(Talisman::piece),
                Codec.BOOL.fieldOf("present").forGetter(Talisman::present)).apply(b, Talisman::new)));

        public LootItemConditionType getType() { return TYPE; }

        private boolean matches(ItemStack stack) {
            return stack.is(ItemRegistry.SWAMP_TALISMAN.get()) && LegacyItem.metadata(stack) == piece;
        }

        public boolean test(LootContext context) {
            if (!(context.getParamOrNull(LootContextParams.ATTACKING_ENTITY) instanceof LivingEntity killer)) return false;
            boolean found = matches(killer.getMainHandItem()) || matches(killer.getOffhandItem())
                    || killer instanceof Player player && player.getInventory().items.stream().anyMatch(this::matches);
            return found == present;
        }
    }

    private record Property(String property, int value) implements LootItemCondition {
        static final LootItemConditionType TYPE = new LootItemConditionType(RecordCodecBuilder.<Property>mapCodec(b -> b.group(
                Codec.STRING.fieldOf("property").forGetter(Property::property),
                Codec.INT.fieldOf("value").forGetter(Property::value)).apply(b, Property::new)));

        public LootItemConditionType getType() { return TYPE; }

        public boolean test(LootContext context) {
            if (!(context.getParamOrNull(LootContextParams.THIS_ENTITY) instanceof EntityModelMob mob)) return false;
            CompoundTag state = mob.lootState();
            return switch (property) {
                case "frog_type" -> mob.variant() == value;
                case "anadia_head_type" -> state.getByte("headType") == value;
                case "anadia_body_type" -> state.getByte("bodyType") == value;
                case "anadia_tail_type" -> state.getByte("tailType") == value;
                case "rock_snot_placed" -> state.getBoolean("placed_by_player") == (value != 0);
                case "is_boss_mummy" -> state.getBoolean("bossMummy") == (value != 0);
                case "has_shimmerstone" -> mob.saveWithoutId(new CompoundTag()).getBoolean("carryShimmerstone") == (value != 0);
                case "pyrad_charging" -> state.getBoolean("charging") == (value != 0);
                case "sludge_worm_squashed" -> state.getBoolean("squashed") == (value != 0);
                default -> false;
            };
        }
    }

    private record Modifier(String key, float min) implements LootItemCondition {
        static final LootItemConditionType TYPE = new LootItemConditionType(RecordCodecBuilder.<Modifier>mapCodec(b -> b.group(
                Codec.STRING.fieldOf("key").forGetter(Modifier::key),
                Codec.FLOAT.fieldOf("min").forGetter(Modifier::min)).apply(b, Modifier::new)));

        public LootItemConditionType getType() { return TYPE; }

        public boolean test(LootContext context) {
            return context.getParamOrNull(LootContextParams.THIS_ENTITY) instanceof EntityModelMob mob
                    && mob.lootState().contains(key) && mob.lootState().getFloat(key) >= min;
        }
    }

    private record Event(String event) implements LootItemCondition {
        static final LootItemConditionType TYPE = new LootItemConditionType(
                Codec.STRING.fieldOf("event").xmap(Event::new, Event::event));

        public LootItemConditionType getType() { return TYPE; }

        public boolean test(LootContext context) {
            if (!context.getLevel().dimension().location().equals(BlockRegistry.id("betweenlands"))) return false;
            if (event.equals("thebetweenlands:winter")) return BLEnvironmentEventRegistry.isWinter(context.getLevel());
            if (!event.equals("thebetweenlands:spook")) return false;
            Calendar now = Calendar.getInstance();
            Calendar start = new GregorianCalendar(now.get(Calendar.YEAR),
                    Calendar.OCTOBER, 23);
            long days = TimeUnit.MILLISECONDS.toDays(now.getTimeInMillis() - start.getTimeInMillis());
            return days >= 0 && days <= 8;
        }
    }

    // Like the original markers, exclude reserved drops from ordinary single-container rolls.
    public record Shared(boolean entry, int guaranteedAfter, float guaranteedPercentage) implements LootItemCondition {
        static final LootItemConditionType POOL = type(false);
        static final LootItemConditionType ENTRY = type(true);

        private static LootItemConditionType type(boolean entry) {
            return new LootItemConditionType(RecordCodecBuilder.<Shared>mapCodec(b -> b.group(
                    Codec.INT.optionalFieldOf("guaranteed_after", -1).forGetter(Shared::guaranteedAfter),
                    Codec.FLOAT.optionalFieldOf("guaranteed_after_percentage", -1F).forGetter(Shared::guaranteedPercentage)
            ).apply(b, (after, percentage) -> new Shared(entry, after, percentage))));
        }

        public boolean isGuaranteed(float percentage, int counter) {
            return guaranteedPercentage >= 0 && percentage >= guaranteedPercentage
                    || guaranteedAfter >= 0 && counter >= guaranteedAfter;
        }

        public LootItemConditionType getType() { return entry ? ENTRY : POOL; }
        public boolean test(LootContext context) { return false; }
    }
}
