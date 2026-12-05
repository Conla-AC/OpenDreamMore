package net.ccbluex.liquidbounce.injection.backend;

import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.Nullable;

final class InventoryPlayerImpl$offHandInventory$1 extends Lambda<ItemStack>
        implements Function1<IItemStack, ItemStack> {
    public static final InventoryPlayerImpl$offHandInventory$1 INSTANCE = new InventoryPlayerImpl$offHandInventory$1();

    @Override
    @Nullable
    public final ItemStack invoke(@Nullable IItemStack iItemStack) {
        ItemStack itemStack;

        if (iItemStack != null) {
            if (iItemStack == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.ItemStackImpl");
            }
            itemStack = ((ItemStackImpl) iItemStack).getWrapped();
        } else {
            itemStack = null;
        }
        return itemStack;
    }

    InventoryPlayerImpl$offHandInventory$1() {
        super(1);
    }
}
