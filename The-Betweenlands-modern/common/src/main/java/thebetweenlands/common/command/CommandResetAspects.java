package thebetweenlands.common.command;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import thebetweenlands.common.herblore.aspect.AspectManager;

final class CommandResetAspects {
    private boolean pending;

    static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        var command = new CommandResetAspects();
        dispatcher.register(Commands.literal("resetAspects").requires(source -> source.hasPermission(2))
                .executes(context -> {
                    var player = context.getSource().getPlayerOrException();
                    command.pending = true;
                    player.sendSystemMessage(Component.translatable("command.aspect.reset.confirm"));
                    return 1;
                })
                .then(Commands.literal("confirm").executes(context -> {
                    var player = context.getSource().getPlayerOrException();
                    if (!command.pending) return 0;
                    command.pending = false;
                    var level = context.getSource().getLevel();
                    AspectManager.get(level).resetStaticAspects(level.getSeed());
                    player.sendSystemMessage(Component.translatable("command.aspect.reset.success"));
                    return 1;
                })));
    }
}
