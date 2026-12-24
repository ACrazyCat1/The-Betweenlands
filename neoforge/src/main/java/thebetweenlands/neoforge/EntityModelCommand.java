package thebetweenlands.neoforge;

import net.minecraft.commands.Commands;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import thebetweenlands.client.render.entity.EntityModelScreen;
import thebetweenlands.common.registries.BlockRegistry;

@EventBusSubscriber(modid = BlockRegistry.MOD_ID, value = Dist.CLIENT)
public final class EntityModelCommand {
    private EntityModelCommand() {
    }

    @SubscribeEvent
    public static void register(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("blmodels").executes(context -> EntityModelScreen.open()));
    }
}
