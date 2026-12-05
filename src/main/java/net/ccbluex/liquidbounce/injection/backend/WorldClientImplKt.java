package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.minecraft.client.multiplayer.WorldClient;
import org.jetbrains.annotations.NotNull;

public final class WorldClientImplKt {
    @NotNull
    public static final WorldClient unwrap(@NotNull IWorldClient $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (WorldClient) ((WorldClientImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IWorldClient wrap(@NotNull WorldClient $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new WorldClientImpl($this$wrap);
    }
}
