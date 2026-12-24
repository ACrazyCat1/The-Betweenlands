package thebetweenlands.common.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.List;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.ResourceLocationArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import thebetweenlands.common.world.event.BLEnvironmentEventRegistry;

final class CommandBLEvent {
    static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        var root = Commands.literal("blevent").requires(source -> source.hasPermission(2));
        for (String action : List.of("toggle", "on", "off")) {
            var branch = Commands.literal(action);
            if (action.equals("off")) {
                branch.executes(context -> {
                    var source = context.getSource();
                    registry(source).stopAll(source.getLevel());
                    return success(source, "alloff");
                });
            }
            root.then(branch.then(Commands.argument("event", ResourceLocationArgument.id())
                    .suggests((context, builder) -> {
                        var events = registry(context.getSource()).events();
                        return SharedSuggestionProvider.suggestResource(events.entrySet().stream()
                                .filter(entry -> action.equals("toggle") || entry.getValue().isActive() == action.equals("off"))
                                .map(entry -> entry.getKey()), builder);
                    })
                    .executes(context -> change(context.getSource(), action,
                            ResourceLocationArgument.getId(context, "event")))));
        }
        root.then(Commands.literal("enable").executes(context -> disable(context.getSource(), false)));
        root.then(Commands.literal("disable").executes(context -> disable(context.getSource(), true)));
        root.then(Commands.literal("list").executes(context -> {
            var source = context.getSource();
            // Despite its name, the legacy list helper includes inactive events too.
            var names = registry(source).events().keySet().stream().map(Object::toString).toList();
            String list = String.join(", ", names.subList(0, names.size() - 1)) + ", and " + names.getLast();
            source.sendSuccess(() -> Component.literal(list), false);
            return 1;
        }));
        dispatcher.register(root);
    }

    private static BLEnvironmentEventRegistry registry(CommandSourceStack source) throws CommandSyntaxException {
        if (!BLEnvironmentEventRegistry.isBetweenlands(source.getLevel())) {
            throw BetweenlandsCommands.error("command.blevent.failure.wrongdimension");
        }
        return BLEnvironmentEventRegistry.get(source.getLevel());
    }

    private static int disable(CommandSourceStack source, boolean disabled) throws CommandSyntaxException {
        var registry = registry(source);
        String action = disabled ? "disable" : "enable";
        if (registry.isDisabled() == disabled) {
            throw BetweenlandsCommands.error("command.blevent.failure.already" + action + "d");
        }
        registry.setDisabled(disabled);
        if (disabled) registry.stopAll(source.getLevel());
        return success(source, action);
    }

    private static int change(CommandSourceStack source, String action, ResourceLocation id) throws CommandSyntaxException {
        var registry = registry(source);
        var event = registry.events().get(id);
        if (event == null) throw BetweenlandsCommands.error("command.blevent.failure.unknown", id);
        boolean active = action.equals("toggle") ? !event.isActive() : action.equals("on");
        String state = active ? "on" : "off";
        if (event.isActive() == active) throw BetweenlandsCommands.error("command.blevent.failure.already" + state, id);
        event.setActive(active, source.getLevel().random);
        if (event.isActive() != active) throw BetweenlandsCommands.error("command.blevent.failure." + state, id);
        registry.setDirty();
        return success(source, state, id);
    }

    private static int success(CommandSourceStack source, String action, Object... args) {
        source.sendSuccess(() -> Component.translatable("command.blevent.success." + action, args), true);
        return 1;
    }
}
