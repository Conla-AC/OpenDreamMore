package net.ccbluex.liquidbounce.utils.item;

import java.util.Objects;
import java.util.regex.Pattern;
import net.ccbluex.liquidbounce.api.minecraft.enchantments.IEnchantment;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagCompound;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.Contract;

public final class ItemStackUtils extends MinecraftInstance {
    public static IItemStack the(String text) {
        try {
            text = text.replace('&', (char) 167);
            IItem item = MinecraftInstance.classProvider.createItem();
            String[] arguments = null;
            for (int offset = 0; offset <= Math.min(12, text.length() - 2); offset++) {
                arguments = text.substring(offset).split(Pattern.quote(" "));
                IResourceLocation location = MinecraftInstance.classProvider.createResourceLocation(arguments[0]);
                item = MinecraftInstance.functions.getObjectFromItemRegistry(location);
                if (item != null) {
                    break;
                }
            }
            if (item == null) {
                return null;
            }
            int count = 1;
            int metadata = 0;
            if (Objects.requireNonNull(arguments).length >= 2 && arguments[1].matches("\\d+")) {
                count = Integer.parseInt(arguments[1]);
            }
            if (arguments.length >= 3 && arguments[2].matches("\\d+")) {
                metadata = Integer.parseInt(arguments[2]);
            }
            IItemStack stack = MinecraftInstance.classProvider.createItemStack(item, count, metadata);
            if (arguments.length >= 4) {
                StringBuilder tag = new StringBuilder();
                for (int index = 3; index < arguments.length; index++) {
                    tag.append(" ").append(arguments[index]);
                }
                stack.setTagCompound(MinecraftInstance.classProvider.getJsonToNBTInstance().getTagFromJson(tag.toString()));
            }
            return stack;
        } catch (Exception failure) {
            failure.printStackTrace();
            return null;
        }
    }

    public static int the(IItemStack iItemStack, IEnchantment iEnchantment) {
        if (iItemStack == null) return 0;
        if (iItemStack.getEnchantmentTagList() == null
                || iItemStack.getEnchantmentTagList().hasNoTags()) {
            return 0;
        }
        int intValue = 0;
        for (; (intValue < iItemStack.getEnchantmentTagList().tagCount()); ++intValue) {
            INBTTagCompound iNBTTagCompound = iItemStack.getEnchantmentTagList().getCompoundTagAt(intValue);

            if (iNBTTagCompound.hasKey("ench")
                    && iNBTTagCompound.getShort("ench") == iEnchantment.getEffectId())
                return iNBTTagCompound.getShort("lvl");

            if (iNBTTagCompound.hasKey("id")
                    && iNBTTagCompound.getShort("id") == iEnchantment.getEffectId()) {
                return iNBTTagCompound.getShort("lvl");
            }
        }
        return 0;
    }

    public static int the(IItemStack iItemStack) {
        if (iItemStack == null) return 0;
        if (iItemStack.getEnchantmentTagList() == null
                || iItemStack.getEnchantmentTagList().hasNoTags()) {
            return 0;
        }
        int intValue = 0;
        int intValue2 = 0;
        for (; (intValue2 < iItemStack.getEnchantmentTagList().tagCount()); ++intValue2) {
            INBTTagCompound iNBTTagCompound = iItemStack.getEnchantmentTagList().getCompoundTagAt(intValue2);
            if (iNBTTagCompound.hasKey("ench") || iNBTTagCompound.hasKey("id")) {
                intValue++;
            }
        }
        return intValue;
    }

    @Contract(value = "null -> true")
    public static boolean be(IItemStack iItemStack) {
        if (iItemStack == null) return true;
        return MinecraftInstance.classProvider.isItemAir(iItemStack.getItem());
    }
}
