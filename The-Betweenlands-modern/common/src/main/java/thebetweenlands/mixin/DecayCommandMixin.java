package thebetweenlands.mixin;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.capability.decay.DecayStats;

@Mixin(Commands.class)
abstract class DecayCommandMixin {
    @Inject(method = "<init>", at = @At("TAIL"))
    private void betweenlands$registerDecay(CallbackInfo ci) {
        ((Commands) (Object) this).getDispatcher().register(Commands.literal("setDecay")
                .requires(source -> source.hasPermission(2))
                .then(Commands.argument("player", EntityArgument.player())
                        .then(Commands.argument("decay", IntegerArgumentType.integer(0, 20))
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
