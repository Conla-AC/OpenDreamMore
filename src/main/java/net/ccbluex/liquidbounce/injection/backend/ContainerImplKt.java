package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.inventory.IContainer;
import net.minecraft.inventory.Container;
import org.jetbrains.annotations.NotNull;

public final class ContainerImplKt {
    @NotNull
    public static final Container unwrap(@NotNull IContainer $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ContainerImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IContainer wrap(@NotNull Container $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ContainerImpl($this$wrap);
    }
}
