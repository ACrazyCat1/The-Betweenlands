package thebetweenlands.common.herblore.aspect;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

// Legacy AspectRegistry in registration order. Each ingredient group has one tier.
final class AspectAssignments {
    private record Type(String name, String pool, int amount) {}
    private record Rule(int metadata, String pool, float multiplier, float variation, int count) {}

    private static final List<Type> TYPES = List.of(
        new Type("Byariis", "COMMON_HERB", 3000),
        new Type("Azuwynn", "COMMON_HERB", 1500),
        new Type("Celawynn", "COMMON_HERB", 1500),
        new Type("Ordaniis", "COMMON_HERB", 1500),
        new Type("Yeowynn", "COMMON_HERB", 1500),
        new Type("Armaniis", "UNCOMMON_HERB", 2000),
        new Type("Byrginaz", "UNCOMMON_HERB", 2000),
        new Type("Dayuniis", "UNCOMMON_HERB", 2000),
        new Type("Fergalaz", "UNCOMMON_HERB", 2000),
        new Type("Firnalaz", "UNCOMMON_HERB", 2000),
        new Type("Freiwynn", "UNCOMMON_HERB", 2000),
        new Type("Yunugaz", "UNCOMMON_HERB", 2000),
        new Type("Geoliirgaz", "RARE_HERB", 2500),
        new Type("Yihinren", "RARE_HERB", 2500),
        new Type("Byrginaz", "UNCOMMON_GEM_BYRGINAZ", 2000),
        new Type("Fergalaz", "UNCOMMON_GEM_FERGALAZ", 2000),
        new Type("Firnalaz", "UNCOMMON_GEM_FIRNALAZ", 2000),
        new Type("Yeowynn", "UNCOMMON_SAP_SPIT", 3000),
        new Type("Ordaniis", "UNCOMMON_SAP_SPIT", 3000),
        new Type("Wodren", "COMMON_SLUDGE_WORM_DUNGEON", 2000),
        new Type("Uduriis", "COMMON_SLUDGE_WORM_DUNGEON", 2000));

    private static final List<Rule> RULES = List.of(
        new Rule(18, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_algae
        new Rule(4, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_arrow_arum
        new Rule(20, "COMMON_HERB", 0.425F, 0.35F, 2), // ground_blackhat_mushroom
        new Rule(22, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_bog_bean
        new Rule(14, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_boneset
        new Rule(15, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_bottle_brush_grass
        new Rule(23, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_broom_sedge
        new Rule(5, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_button_bush
        new Rule(1, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_cattail
        new Rule(26, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_cave_grass
        new Rule(27, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_cave_moss
        new Rule(12, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_copper_iris
        new Rule(17, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_dried_swamp_reed
        new Rule(30, "COMMON_HERB", 0.425F, 0.35F, 2), // ground_flathead_mushroom
        new Rule(33, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_hanger
        new Rule(34, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_lichen
        new Rule(6, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_marsh_hibiscus
        new Rule(9, "COMMON_HERB", 0.425F, 0.35F, 2), // ground_marsh_mallow
        new Rule(10, "COMMON_HERB", 0.425F, 0.35F, 2), // ground_milkweed
        new Rule(38, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_moss
        new Rule(39, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_nettle
        new Rule(40, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_phragmites
        new Rule(7, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_pickerel_weed
        new Rule(3, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_shoots
        new Rule(41, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_sludgecreep
        new Rule(8, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_soft_rush
        new Rule(43, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_swamp_kelp
        new Rule(2, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_swamp_grass_tall
        new Rule(44, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_roots
        new Rule(16, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_weedwood_bark
        new Rule(47, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_water_weeds
        new Rule(49, "COMMON_HERB", 0.425F, 0.35F, 2), // ground_volarpad
        new Rule(50, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_thorns
        new Rule(51, "COMMON_HERB", 0.425F, 0.35F, 3), // ground_poison_ivy
        new Rule(0, "COMMON_HERB", 0.15F, 0.2F, 4), // ground_generic_leaf
        new Rule(52, "COMMON_HERB", 0.25F, 0.5F, 2), // ground_bladderwort_flower
        new Rule(53, "COMMON_HERB", 0.15F, 0.5F, 4), // ground_bladderwort_stalk
        new Rule(21, "UNCOMMON_HERB", 0.85F, 0.5F, 2), // ground_blood_snail_shell
        new Rule(11, "UNCOMMON_HERB", 0.85F, 0.5F, 1), // ground_blue_iris
        new Rule(13, "UNCOMMON_HERB", 0.85F, 0.45F, 1), // ground_blue_eyed_grass
        new Rule(25, "UNCOMMON_HERB", 0.85F, 0.45F, 1), // ground_cardinal_flower
        new Rule(36, "UNCOMMON_HERB", 0.85F, 0.45F, 1), // ground_mire_coral
        new Rule(35, "UNCOMMON_HERB", 0.85F, 0.45F, 1), // ground_marsh_marigold
        new Rule(31, "UNCOMMON_HERB", 0.85F, 0.45F, 1), // ground_golden_club
        new Rule(29, "UNCOMMON_HERB", 0.85F, 0.45F, 1), // ground_deep_water_coral
        new Rule(37, "UNCOMMON_HERB", 0.85F, 0.45F, 2), // ground_mire_snail_shell
        new Rule(24, "UNCOMMON_HERB", 0.85F, 0.45F, 1), // ground_bulb_capped_mushroom
        new Rule(19, "UNCOMMON_HERB", 0.85F, 0.45F, 2), // ground_angler_tooth
        new Rule(42, "RARE_HERB", 1.25F, 0.5F, 1), // ground_sundew
        new Rule(46, "RARE_HERB", 1.25F, 0.5F, 1), // ground_pitcher_plant
        new Rule(48, "RARE_HERB", 1.25F, 0.5F, 1), // ground_venus_fly_trap
        new Rule(54, "COMMON_SLUDGE_WORM_DUNGEON", 0.425F, 0.35F, 1), // ground_edge_shroom
        new Rule(54, "COMMON_HERB", 0.425F, 0.35F, 1), // ground_edge_shroom
        new Rule(55, "COMMON_SLUDGE_WORM_DUNGEON", 0.425F, 0.35F, 1), // ground_edge_moss
        new Rule(55, "COMMON_HERB", 0.425F, 0.35F, 2), // ground_edge_moss
        new Rule(56, "COMMON_SLUDGE_WORM_DUNGEON", 0.425F, 0.35F, 1), // ground_edge_leaf
        new Rule(56, "COMMON_HERB", 0.15F, 0.2F, 3), // ground_edge_leaf
        new Rule(57, "COMMON_SLUDGE_WORM_DUNGEON", 0.425F, 0.35F, 1), // ground_rotbulb
        new Rule(57, "COMMON_HERB", 0.425F, 0.35F, 2), // ground_rotbulb
        new Rule(58, "COMMON_SLUDGE_WORM_DUNGEON", 0.85F, 0.45F, 2), // ground_pale_grass
        new Rule(58, "UNCOMMON_HERB", 0.425F, 0.35F, 1), // ground_pale_grass
        new Rule(59, "COMMON_SLUDGE_WORM_DUNGEON", 0.425F, 0.35F, 1), // ground_string_roots
        new Rule(59, "COMMON_HERB", 0.425F, 0.35F, 2), // ground_string_roots
        new Rule(60, "COMMON_SLUDGE_WORM_DUNGEON", 0.425F, 0.35F, 1), // ground_cryptweed
        new Rule(60, "COMMON_HERB", 0.425F, 0.35F, 2), // ground_cryptweed
        new Rule(32, "UNCOMMON_GEM_FERGALAZ", 1.75F, 0.25F, 1), // ground_green_middle_gem
        new Rule(28, "UNCOMMON_GEM_FIRNALAZ", 1.75F, 0.25F, 1), // ground_crimson_middle_gem
        new Rule(45, "UNCOMMON_GEM_BYRGINAZ", 1.75F, 0.25F, 1), // ground_aqua_middle_gem
        new Rule(-1, "UNCOMMON_SAP_SPIT", 1.0F, 0.1F, 2)); // sap_spit

    static Map<Integer, Map<String, Integer>> generate(long seed) {
        var random = new Random(new Random(seed).nextLong());
        var result = new LinkedHashMap<Integer, Map<String, Integer>>();
        var available = new ArrayList<>(TYPES);
        for (Rule rule : RULES) {
            var amounts = result.computeIfAbsent(rule.metadata, ignored -> new TreeMap<>());
            var pool = available.stream().filter(type -> type.pool.equals(rule.pool)).toList();
            if (pool.isEmpty()) pool = TYPES.stream().filter(type -> type.pool.equals(rule.pool)).toList();
            var choices = new ArrayList<>(pool);
            for (int i = 0; i < rule.count; i++) {
                if (choices.isEmpty()) choices.addAll(pool);
                Type type = choices.remove(random.nextInt(choices.size()));
                // Legacy shuffled identical requirement entries before rolling the amount.
                for (int j = rule.count; j > 1; j--) random.nextInt(j);
                float base = type.amount * rule.multiplier;
                int amount = (int) (base + base * rule.variation * (random.nextFloat() * 2 - 1));
                amounts.merge(type.name, amount, Integer::sum);
                available.removeIf(candidate -> candidate.name.equals(type.name));
            }
        }
        return result;
    }
}
