package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.Nullable;

final class InventoryPlayerImpl$offHandInventory$2 extends Lambda<IItemStack>
        implements Function1<ItemStack, IItemStack> {
    public static final InventoryPlayerImpl$offHandInventory$2 INSTANCE = new InventoryPlayerImpl$offHandInventory$2();

    @Override
    @Nullable
    public final IItemStack invoke(ItemStack itemStack) {
        IItemStack iItemStack;

        if (itemStack != null) {
            iItemStack = new ItemStackImpl(itemStack);
        } else {
            iItemStack = null;
        }
        return iItemStack;
    }

    InventoryPlayerImpl$offHandInventory$2() {
        super(1);
    }
}
