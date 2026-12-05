package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.minecraft.client.network.NetworkPlayerInfo;
import org.jetbrains.annotations.NotNull;

public final class NetworkPlayerInfoImplKt {
    @NotNull
    public static final NetworkPlayerInfo unwrap(@NotNull INetworkPlayerInfo $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((NetworkPlayerInfoImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final INetworkPlayerInfo wrap(@NotNull NetworkPlayerInfo $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new NetworkPlayerInfoImpl($this$wrap);
    }
}
