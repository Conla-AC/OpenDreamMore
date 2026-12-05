package net.ccbluex.liquidbounce.injection.backend;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemPotion;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.api.util.WrappedCollection;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionUtils;
import org.jetbrains.annotations.NotNull;

public final class ItemPotionImpl extends ItemImpl<ItemPotion> implements IItemPotion {
    @Override
    @NotNull
    public Collection<IPotionEffect> getEffects(@NotNull IItemStack stack) {
        Intrinsics.checkParameterIsNotNull(stack, "");

        ItemStack itemStack = ((ItemStackImpl) stack).getWrapped();
        Function1 function1 = ItemPotionImpl$getEffects$2.INSTANCE;
        Function1 function12 = ItemPotionImpl$getEffects$1.INSTANCE;
        Collection collection = PotionUtils.func_185189_a(itemStack);
        return new WrappedCollection(collection, function12, function1);
    }

    public ItemPotionImpl(@NotNull ItemPotion wrapped) {
        super(wrapped);
    }
}
