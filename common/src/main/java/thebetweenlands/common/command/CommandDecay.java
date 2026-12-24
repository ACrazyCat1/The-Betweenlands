package thebetweenlands.common.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import thebetweenlands.common.capability.decay.DecayStats;

final class CommandDecay {
    static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("setDecay")
                .requires(source -> source.hasPermission(2))
                .then(Commands.argument("player", EntityArgument.player())
                        .then(Commands.argument("decay", IntegerArgumentType.integer())
                                .executes(context -> {
                                    DecayStats.of(EntityArgument.getPlayer(context, "player"))
                                            .setLevel(IntegerArgumentType.getInteger(context, "decay"), -1);
                                    return 1;
                                })
                                .then(Commands.argument("saturation", IntegerArgumentType.integer())
                                        .executes(context -> {
                                            int saturation = IntegerArgumentType.getInteger(context, "saturation");
                                            DecayStats.of(EntityArgument.getPlayer(context, "player")).setLevel(
                                                    IntegerArgumentType.getInteger(context, "decay"),
                                                    saturation == -1 ? -1 : Math.max(0, saturation));
                                            return 1;
                                        })))));
    }
}
