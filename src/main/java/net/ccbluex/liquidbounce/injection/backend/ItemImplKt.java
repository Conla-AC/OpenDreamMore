package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.minecraft.item.Item;
import org.jetbrains.annotations.NotNull;

public final class ItemImplKt {
    @NotNull
    public static final Item unwrap(@NotNull IItem $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ItemImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IItem wrap(@NotNull Item $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ItemImpl<Item>($this$wrap);
    }
}
