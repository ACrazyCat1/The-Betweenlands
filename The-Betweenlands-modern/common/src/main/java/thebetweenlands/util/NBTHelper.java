package thebetweenlands.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.Stack;

import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CustomData;

public class NBTHelper {
	/** Persists edits to the item custom data component. */
    public static void updateStackNBT(ItemStack stack, java.util.function.Consumer<CompoundTag> edit) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, edit);
    }

    /** Returns a snapshot of the custom data, or an empty tag if absent. */
    public static CompoundTag getStackNBTSafe(ItemStack stack) {
		return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
	}

	/**
	 * Returns <tt>true</tt> if the two specifies item stacks' NBT
	 * compound tags are <i>equal</i> to one another.
	 *
	 * @param a one NBT compound tag to be tested for equality
	 * @param b the other NBT compound tag to be tested for equality
	 * @param exclusions a list of capabilities to be excluded in checking equality
	 * @return <tt>true</tt> if the two NBT compounds tags are equal
	 * @see #areNBTCompoundsEquals(CompoundTag, CompoundTag, Collection)
	 */
	public static boolean areItemStackTagsEqualWithoutCapabilities(ItemStack a, ItemStack b, ResourceLocation... exclusions) {
		List<String> strExclusions = new ArrayList<String>();
		for(ResourceLocation exclusion : exclusions) {
			strExclusions.add("ForgeCaps." + exclusion.toString());
		}
		return areItemStackTagsEqual(a, b, strExclusions);
	}

	/**
	 * Returns <tt>true</tt> if the two specifies item stacks' NBT
	 * compound tags are <i>equal</i> to one another.
	 *
	 * @param a one NBT compound tag to be tested for equality
	 * @param b the other NBT compound tag to be tested for equality
	 * @param exclusions a list of tags to be excluded in checking equality
	 * @return <tt>true</tt> if the two NBT compounds tags are equal
	 * @see #areNBTCompoundsEquals(CompoundTag, CompoundTag, Collection)
	 */
	public static boolean areItemStackTagsEqual(ItemStack a, ItemStack b, Collection<String> exclusions) {
		if (a == null && b == null) {
			return true;
		}
		if (a != null && b != null) {
			return areNBTCompoundsEquals(getStackNBTSafe(a), getStackNBTSafe(b), exclusions);
		}
		return false;
	}

	/**
	 * Returns <tt>true</tt> if the two specified NBT compound tags
	 * are <i>equal</i> to one another. Two NBT compound tags are
	 * considered equal if both NBT compounds tags contain all of
	 * the same keys with the same values, while ignoring tags
	 * whose keys are in the exclusions list.
	 *
	 * @param a one NBT compound tag to be tested for equality
	 * @param b the other NBT compound tag to be tested for equality
	 * @param exclusions a list of tags to be excluded in checking equality
	 * @return <tt>true</tt> if the two NBT compounds tags are equal
	 */
	public static boolean areNBTCompoundsEquals(CompoundTag a, CompoundTag b, Collection<String> exclusions) {
		Stack<String> tagOwners = new Stack<String>();
		Stack<CompoundTag> aTagCompounds = new Stack<CompoundTag>();
		Stack<CompoundTag> bTagCompounds = new Stack<CompoundTag>();
		tagOwners.push("");
		aTagCompounds.push(a);
		bTagCompounds.push(b);
		while (!aTagCompounds.isEmpty()) {
			String tagOwner = tagOwners.pop();
			CompoundTag aCurrentTagCompound = aTagCompounds.pop();
			CompoundTag bCurrentTagCompound = bTagCompounds.pop();
			Set<String> aKeys = aCurrentTagCompound.getAllKeys();
			Set<String> bKeys = bCurrentTagCompound.getAllKeys();
			for (String key : bKeys) {
				if (exclusions.contains(tagOwner.isEmpty() ? key : tagOwner + '.' + key)) {
					continue;
				}
				if (!aKeys.contains(key)) {
					return false;
				}
			}
			for (String key : aKeys) {
				String totalKey = tagOwner.isEmpty() ? key : tagOwner + '.' + key;
				if (exclusions.contains(totalKey)) {
					continue;
				}
				Tag aTag = aCurrentTagCompound.get(key);
				Tag bTag = bCurrentTagCompound.get(key);
				if (aTag instanceof CompoundTag && bTag instanceof CompoundTag) {
					tagOwners.push(totalKey);
					aTagCompounds.push((CompoundTag) aTag);
					bTagCompounds.push((CompoundTag) bTag);
				} else {
					if (!aTag.equals(bTag)) {
						return false;
					}
				}
			}
		}
		return true;
	}

	public static CompoundTag saveAllItems(CompoundTag tag, HolderLookup.Provider registries, Container inventory)
    {
        return saveAllItems(tag, registries, inventory, true);
    }

    public static CompoundTag saveAllItems(CompoundTag tag, HolderLookup.Provider registries, Container inventory, boolean saveEmpty)
    {
        ListTag nbttaglist = new ListTag();

        for (int i = 0; i < inventory.getContainerSize(); ++i)
        {
            ItemStack itemstack = inventory.getItem(i);

            if (!itemstack.isEmpty())
            {
                CompoundTag nbttagcompound = new CompoundTag();
                nbttagcompound.putByte("Slot", (byte)i);
                itemstack.save(registries, nbttagcompound);
                nbttaglist.add(nbttagcompound);
            }
        }

        if (!nbttaglist.isEmpty() || saveEmpty)
        {
            tag.put("Items", nbttaglist);
        }

        return tag;
    }

    public static void loadAllItems(CompoundTag tag, HolderLookup.Provider registries, Container inventory)
    {
        ListTag nbttaglist = tag.getList("Items", 10);

        for (int i = 0; i < nbttaglist.size(); ++i)
        {
            CompoundTag nbttagcompound = nbttaglist.getCompound(i);
            int j = nbttagcompound.getByte("Slot") & 255;

            if (j >= 0 && j < inventory.getContainerSize())
            {
                inventory.setItem(j, ItemStack.parseOptional(registries, nbttagcompound));
            }
        }
    }
}
