package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IPlayerControllerMP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import org.jetbrains.annotations.NotNull;

public final class PlayerControllerMPImplKt {
    @NotNull
    public static final PlayerControllerMP unwrap(@NotNull IPlayerControllerMP $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((PlayerControllerMPImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IPlayerControllerMP wrap(@NotNull PlayerControllerMP $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new PlayerControllerMPImpl($this$wrap);
    }
}
