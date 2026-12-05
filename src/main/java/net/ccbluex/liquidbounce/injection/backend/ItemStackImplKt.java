package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public final class ItemStackImplKt {
    @NotNull
    public static final ItemStack unwrap(@NotNull IItemStack $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ItemStackImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IItemStack wrap(@NotNull ItemStack $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ItemStackImpl($this$wrap);
    }
}
