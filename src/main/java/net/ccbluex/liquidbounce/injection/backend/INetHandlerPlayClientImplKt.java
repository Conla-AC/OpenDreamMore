package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.INetHandlerPlayClient;
import org.jetbrains.annotations.NotNull;

public final class INetHandlerPlayClientImplKt {
    @NotNull
    public static final INetHandlerPlayClient unwrap(@NotNull IINetHandlerPlayClient $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((INetHandlerPlayClientImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IINetHandlerPlayClient wrap(@NotNull NetHandlerPlayClient $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new INetHandlerPlayClientImpl($this$wrap);
    }
}
