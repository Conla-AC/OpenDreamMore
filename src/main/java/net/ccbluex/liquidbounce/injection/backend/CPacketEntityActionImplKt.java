package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.minecraft.network.play.client.CPacketEntityAction;
import org.jetbrains.annotations.NotNull;

public final class CPacketEntityActionImplKt {
    @NotNull
    public static final CPacketEntityAction unwrap(@NotNull ICPacketEntityAction $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (CPacketEntityAction) ((CPacketEntityActionImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketEntityAction wrap(@NotNull CPacketEntityAction $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketEntityActionImpl<CPacketEntityAction>($this$wrap);
    }
}
