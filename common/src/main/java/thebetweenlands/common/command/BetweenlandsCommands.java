package thebetweenlands.common.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;

public final class BetweenlandsCommands {
    private BetweenlandsCommands() {}

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        CommandBLEvent.register(dispatcher);
        CommandDecay.register(dispatcher);
        CommandAspectDiscovery.register(dispatcher);
        CommandResetAspects.register(dispatcher);
        CommandReloadRecipes.register(dispatcher);
    }

    static CommandSyntaxException error(String key, Object... args) {
        return new SimpleCommandExceptionType(Component.translatable(key, args)).create();
    }
}
