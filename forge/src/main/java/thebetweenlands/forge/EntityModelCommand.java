package thebetweenlands.forge;

import net.minecraft.commands.Commands;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import thebetweenlands.client.render.entity.EntityModelScreen;
import thebetweenlands.common.registries.BlockRegistry;

@Mod.EventBusSubscriber(modid = BlockRegistry.MOD_ID, value = Dist.CLIENT)
public final class EntityModelCommand {
    private EntityModelCommand() {
    }

    @SubscribeEvent
    public static void register(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("blmodels").executes(context -> EntityModelScreen.open()));
    }
}
