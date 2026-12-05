package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IServerData;
import net.minecraft.client.multiplayer.ServerData;
import org.jetbrains.annotations.NotNull;

public final class ServerDataImplKt {
    @NotNull
    public static final ServerData unwrap(@NotNull IServerData $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ServerDataImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IServerData wrap(@NotNull ServerData $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ServerDataImpl($this$wrap);
    }
}
