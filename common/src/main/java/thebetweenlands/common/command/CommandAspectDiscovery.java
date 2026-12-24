package thebetweenlands.common.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import thebetweenlands.common.herblore.aspect.AspectManager;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.registries.ItemRegistry;

final class CommandAspectDiscovery {
    static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        var target = Commands.argument("player", EntityArgument.player());
        for (String action : List.of("discover", "reset")) {
            target.then(Commands.literal(action)
                    .then(Commands.literal("held").executes(context -> execute(context, action, true)))
                    .then(Commands.literal("all").executes(context -> execute(context, action, false))));
        }
        dispatcher.register(Commands.literal("aspectDiscovery").requires(source -> source.hasPermission(2)).then(target));
    }

    private static int execute(CommandContext<CommandSourceStack> context, String action, boolean held)
            throws CommandSyntaxException {
        var sender = context.getSource().getPlayerOrException();
        var target = EntityArgument.getPlayer(context, "player");
        var inventory = target.getInventory();
        var books = new ArrayList<ItemStack>();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            var stack = inventory.getItem(i);
            if (stack.is(ItemRegistry.MANUAL_HL.get())) books.add(stack);
        }
        if (books.isEmpty()) throw BetweenlandsCommands.error("command.aspectdiscovery.book.none");
        var stack = target.getMainHandItem();
        if (held && stack.isEmpty()) throw BetweenlandsCommands.error("command.aspectdiscovery.held.null");
        var level = context.getSource().getLevel();
        var assignments = AspectManager.get(level).assignments();
        String message = "command.aspectdiscovery." + action + (held ? ".held" : ".all");
        boolean reset = action.equals("reset");
        if (!held) {
            var discoveries = new ListTag();
            if (!reset) assignments.forEach((metadata, amounts) ->
                    discoveries.add(entry(itemKey(metadata, level.registryAccess()), amounts.keySet())));
            for (var book : books) {
                CustomData.update(DataComponents.CUSTOM_DATA, book, tag -> tag.put("discoveries", discoveries.copy()));
            }
        } else {
            int metadata = metadata(stack);
            if (!reset) {
                var amounts = assignments.get(metadata);
                if (amounts == null) return 0;
                var key = itemKey(metadata, level.registryAccess());
                var unknown = undiscovered(books, key, amounts);
                if (unknown.isEmpty()) return 0;
                String type = unknown.getFirst();
                for (var book : books) update(book, key, type);
                sender.sendSystemMessage(Component.translatable(message, unknown.size() == 1 ? "LAST" : "NEW", type));
                return 1;
            }
            if (assignments.containsKey(metadata)) {
                var key = itemKey(metadata, level.registryAccess());
                for (var book : books) update(book, key, null);
            }
        }
        sender.sendSystemMessage(Component.translatable(message));
        return 1;
    }

    private static int metadata(ItemStack stack) {
        if (stack.is(ItemRegistry.SAP_SPIT.get())) return AspectManager.SAP_SPIT;
        if (stack.is(ItemRegistry.ITEMS_CRUSHED.get()) && LegacyItem.metadata(stack) >= 0) return LegacyItem.metadata(stack);
        return Integer.MIN_VALUE;
    }

    private static CompoundTag itemKey(int metadata, HolderLookup.Provider registries) {
        ItemStack item = metadata == AspectManager.SAP_SPIT ? new ItemStack(ItemRegistry.SAP_SPIT.get())
                : LegacyItem.setMetadata(new ItemStack(ItemRegistry.ITEMS_CRUSHED.get()), metadata);
        return (CompoundTag) item.save(registries);
    }

    private static List<String> undiscovered(List<ItemStack> books, CompoundTag key, Map<String, Integer> amounts) {
        var known = new HashSet<String>();
        for (var book : books) {
            var data = book.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
            for (Tag discovery : data.getList("discoveries", Tag.TAG_COMPOUND)) {
                var record = (CompoundTag) discovery;
                if (!record.getCompound("item").equals(key)) continue;
                for (Tag type : record.getList("aspects", Tag.TAG_COMPOUND)) {
                    known.add(((CompoundTag) type).getString("type"));
                }
            }
        }
        return amounts.keySet().stream().filter(type -> !known.contains(type)).toList();
    }

    private static CompoundTag entry(CompoundTag key, Set<String> types) {
        var entry = new CompoundTag();
        entry.put("item", key.copy());
        var aspects = new ListTag();
        for (String type : types) {
            var aspect = new CompoundTag();
            aspect.putString("type", type);
            aspects.add(aspect);
        }
        entry.put("aspects", aspects);
        return entry;
    }

    private static void update(ItemStack book, CompoundTag key, String type) {
        CustomData.update(DataComponents.CUSTOM_DATA, book, tag -> {
            var list = tag.getList("discoveries", Tag.TAG_COMPOUND);

            for (int i = 0; i < list.size(); i++) {
                var record = list.getCompound(i);
                if (!record.getCompound("item").equals(key)) continue;
                if (type == null) {
                    list.remove(i);
                } else {
                    var aspects = record.getList("aspects", Tag.TAG_COMPOUND);
                    var aspect = new CompoundTag();
                    aspect.putString("type", type);
                    aspects.add(aspect);
                    record.put("aspects", aspects);
                }
                return;
            }
            if (type != null) list.add(entry(key, Set.of(type)));
            tag.put("discoveries", list);
        });
    }
}
