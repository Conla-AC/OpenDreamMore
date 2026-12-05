package net.ccbluex.liquidbounce.script.api.global;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.utils.item.ItemStackUtils;
import org.jetbrains.annotations.NotNull;

public final class Item {
    public static final Item INSTANCE;

    @JvmStatic
    @NotNull
    public static final IItemStack create(@NotNull String itemArguments) {
        Intrinsics.checkParameterIsNotNull(itemArguments, "");
        IItemStack iItemStack = ItemStackUtils.the(itemArguments);
        Intrinsics.checkExpressionValueIsNotNull(iItemStack, "");
        return iItemStack;
    }

    private Item() {}

    static {
        Item item;
        INSTANCE = item = new Item();
    }
}
