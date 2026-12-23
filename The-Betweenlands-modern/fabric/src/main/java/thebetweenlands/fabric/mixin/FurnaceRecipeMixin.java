package thebetweenlands.fabric.mixin;

import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Forge and NeoForge already account for the full output stack.
@Mixin(AbstractFurnaceBlockEntity.class)
abstract class FurnaceRecipeMixin {
    @Inject(method = "canBurn", at = @At("RETURN"), cancellable = true)
    private static void checkResultSpace(RegistryAccess access, RecipeHolder<?> recipe, NonNullList<ItemStack> slots,
                                         int limit, CallbackInfoReturnable<Boolean> callback) {
        if (!callback.getReturnValueZ() || !recipe.id().getNamespace().equals("thebetweenlands")) return;
        ItemStack result = recipe.value().getResultItem(access);
        if (slots.get(2).getCount() + result.getCount() > Math.min(limit, result.getMaxStackSize())) {
            callback.setReturnValue(false);
        }
    }

    @Redirect(method = "burn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;grow(I)V"))
    private static void addFullResult(ItemStack output, int count, RegistryAccess access, RecipeHolder<?> recipe,
                                      NonNullList<ItemStack> slots, int limit) {
        output.grow(recipe.id().getNamespace().equals("thebetweenlands") ? recipe.value().getResultItem(access).getCount() : count);
    }
}
