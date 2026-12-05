package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.INetworkManager;
import net.minecraft.network.NetworkManager;
import org.jetbrains.annotations.NotNull;

public final class NetworkManagerImplKt {
    @NotNull
    public static final NetworkManager unwrap(@NotNull INetworkManager $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((NetworkManagerImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final INetworkManager wrap(@NotNull NetworkManager $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new NetworkManagerImpl($this$wrap);
    }
}
