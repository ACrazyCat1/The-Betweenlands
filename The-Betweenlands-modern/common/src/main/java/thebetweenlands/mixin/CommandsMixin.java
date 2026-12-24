package thebetweenlands.mixin;

import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thebetweenlands.common.command.BetweenlandsCommands;

@Mixin(Commands.class)
abstract class CommandsMixin {
    @Inject(method = "<init>", at = @At("TAIL"))
    private void betweenlands$registerCommands(CallbackInfo ci) {
        BetweenlandsCommands.register(((Commands) (Object) this).getDispatcher());
    }
}
