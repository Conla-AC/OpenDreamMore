package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketCloseWindow;
import net.minecraft.network.play.client.CPacketCloseWindow;
import org.jetbrains.annotations.NotNull;

public final class CPacketCloseWindowImplKt {
    @NotNull
    public static final CPacketCloseWindow unwrap(@NotNull ICPacketCloseWindow $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (CPacketCloseWindow) ((CPacketCloseWindowImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketCloseWindow wrap(@NotNull CPacketCloseWindow $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketCloseWindowImpl<CPacketCloseWindow>($this$wrap);
    }
}
