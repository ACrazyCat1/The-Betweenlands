package thebetweenlands.common.item;
import java.util.List;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomModelData;

/** A registered item identity for content whose gameplay has yet to be ported. */
public final class LegacyItem extends Item {
    public record Variant(int meta, String translation) {}

    private final String translation;
    private final List<Variant> variants;
    private final boolean blockForm;

    public LegacyItem(Properties properties, String translation, List<Variant> variants, boolean blockForm) {
        super(properties);
        this.translation = translation;
        this.variants = List.copyOf(variants);
        this.blockForm = blockForm;
    }

    public boolean isBlockForm() {
        return blockForm;
    }

    public List<Variant> variants() {
        return variants;
    }

    @Override
    public String getDescriptionId(ItemStack stack) {
        return descriptionId(stack, translation, variants);
    }

    static String descriptionId(ItemStack stack, String translation, List<Variant> variants) {
        int metadata = metadata(stack);
        for (var variant : variants) {
            if (variant.meta() == metadata) return variant.translation();
        }
        return translation;
    }

    public static int metadata(ItemStack stack) {
        if (stack.isDamageableItem()) return stack.getDamageValue();
        var modelData = stack.get(DataComponents.CUSTOM_MODEL_DATA);
        return modelData == null ? 0 : modelData.value();
    }

    public static ItemStack setMetadata(ItemStack stack, int data) {
        if (data == 0) {
            stack.remove(DataComponents.CUSTOM_MODEL_DATA);
        } else {
            stack.set(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(data));
        }
        return stack;
    }
}
