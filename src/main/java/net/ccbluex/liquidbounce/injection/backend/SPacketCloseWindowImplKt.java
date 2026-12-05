package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ISPacketCloseWindow;
import net.minecraft.network.play.server.SPacketCloseWindow;
import org.jetbrains.annotations.NotNull;

public final class SPacketCloseWindowImplKt {
    @NotNull
    public static final SPacketCloseWindow unwrap(@NotNull ISPacketCloseWindow $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (SPacketCloseWindow) ((SPacketCloseWindowImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ISPacketCloseWindow wrap(@NotNull SPacketCloseWindow $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new SPacketCloseWindowImpl<SPacketCloseWindow>($this$wrap);
    }
}
