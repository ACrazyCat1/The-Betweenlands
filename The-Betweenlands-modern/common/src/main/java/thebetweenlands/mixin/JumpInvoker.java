package thebetweenlands.mixin;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LivingEntity.class)
public interface JumpInvoker {
    @Invoker("jumpFromGround")
    void betweenlands$jump();
}
