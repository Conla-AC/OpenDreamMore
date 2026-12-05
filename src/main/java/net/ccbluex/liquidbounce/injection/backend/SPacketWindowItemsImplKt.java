package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketWindowItems;
import net.minecraft.network.play.server.SPacketWindowItems;
import org.jetbrains.annotations.NotNull;

public final class SPacketWindowItemsImplKt {
    @NotNull
    public static final SPacketWindowItems unwrap(@NotNull ISPacketWindowItems $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (SPacketWindowItems) ((SPacketWindowItemsImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ISPacketWindowItems wrap(@NotNull SPacketWindowItems $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new SPacketWindowItemsImpl<SPacketWindowItems>($this$wrap);
    }
}
