package thebetweenlands.common.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.logging.LogUtils;
import java.util.concurrent.CompletableFuture;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundUpdateRecipesPacket;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.util.profiling.InactiveProfiler;

final class CommandReloadRecipes {
    static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("blReloadRecipes").requires(source -> source.hasPermission(2))
                .executes(context -> reload(context.getSource())));
    }

    private static int reload(CommandSourceStack source) {
        var server = source.getServer();
        var recipes = server.getRecipeManager();
        // Only the recipe listener participates, so no other preparation stages need to finish.
        var barrier = new PreparableReloadListener.PreparationBarrier() {
            @Override
            public <T> CompletableFuture<T> wait(T prepared) {
                return CompletableFuture.completedFuture(prepared);
            }
        };
        try {
            recipes.reload(barrier, server.getResourceManager(), InactiveProfiler.INSTANCE,
                    InactiveProfiler.INSTANCE, Runnable::run, Runnable::run).join();
            server.getPlayerList().broadcastAll(new ClientboundUpdateRecipesPacket(recipes.getRecipes()));
            source.sendSuccess(() -> Component.translatable("command.blreloadrecipes.success"), true);
            return 1;
        } catch (RuntimeException failure) {
            LogUtils.getLogger().error("Failed to reload recipes", failure);
            source.sendFailure(Component.translatable("command.blreloadrecipes.failed"));
            return 0;
        }
    }
}
