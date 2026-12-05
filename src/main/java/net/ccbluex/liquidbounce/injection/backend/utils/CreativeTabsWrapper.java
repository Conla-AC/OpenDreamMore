package net.ccbluex.liquidbounce.injection.backend.utils;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.util.WrappedCreativeTabs;
import net.ccbluex.liquidbounce.api.util.WrappedMutableList;
import net.ccbluex.liquidbounce.injection.backend.BackendWrapperCtorChecks;
import net.ccbluex.liquidbounce.injection.backend.ItemImpl;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import org.jetbrains.annotations.NotNull;

public final class CreativeTabsWrapper extends CreativeTabs {
    @NotNull private final WrappedCreativeTabs wrapped;

    @Override
    @NotNull
    public ItemStack func_78016_d() {
        Object t;

        IItem iItem = this.wrapped.getTabIconItem();
        if (iItem == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.ItemImpl<*>");
        }
        Object t2 = t = ((ItemImpl) iItem).getWrapped();
        return new ItemStack((Item) t2);
    }

    @Override
    public void func_78018_a(@NotNull NonNullList<ItemStack> items) {
        Intrinsics.checkParameterIsNotNull(items, "");
        this.wrapped.displayAllReleventItems(
                new WrappedMutableList(items, CreativeTabsWrapper$displayAllRelevantItems$1.INSTANCE, CreativeTabsWrapper$displayAllRelevantItems$2.INSTANCE));
    }

    @Override
    @NotNull
    public String func_78024_c() {
        return this.wrapped.getTranslatedTabLabel();
    }

    @Override
    public boolean hasSearchBar() {
        return this.wrapped.hasSearchBar();
    }

    @NotNull
    public final WrappedCreativeTabs getWrapped() {
        return this.wrapped;
    }

    public CreativeTabsWrapper(@NotNull WrappedCreativeTabs wrapped, @NotNull String name) {
        super(BackendWrapperCtorChecks.requirePair(wrapped, name));
        this.wrapped = wrapped;
    }
}
