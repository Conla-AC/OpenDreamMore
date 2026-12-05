package net.ccbluex.liquidbounce.api.util;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.ItemType;
import net.ccbluex.liquidbounce.api.minecraft.creativetabs.ICreativeTabs;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import org.jetbrains.annotations.NotNull;

public abstract class WrappedCreativeTabs {
    @NotNull public ICreativeTabs representedType;
    @NotNull private final String name;

    @NotNull
    public final ICreativeTabs getRepresentedType() {
        ICreativeTabs iCreativeTabs = this.representedType;
        if (iCreativeTabs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        return iCreativeTabs;
    }

    public final void setRepresentedType(@NotNull ICreativeTabs iCreativeTabs) {
        Intrinsics.checkParameterIsNotNull(iCreativeTabs, "");
        this.representedType = iCreativeTabs;
    }

    public void displayAllReleventItems(@NotNull List<IItemStack> items) {
        Intrinsics.checkParameterIsNotNull(items, "");
    }

    @NotNull
    public String getTranslatedTabLabel() {
        return "asdf";
    }

    @NotNull
    public IItem getTabIconItem() {
        return WrapperImpl.INSTANCE.getClassProvider().getItemEnum(ItemType.WRITABLE_BOOK);
    }

    public boolean hasSearchBar() {
        return true;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public WrappedCreativeTabs(@NotNull String name) {
        Intrinsics.checkParameterIsNotNull(name, "");
        this.name = name;
        LiquidBounce.INSTANCE.getWrapper().getClassProvider().wrapCreativeTab(this.name, this);
    }
}
