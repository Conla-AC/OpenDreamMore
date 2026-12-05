package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.entity.player.IPlayerCapabilities;
import net.minecraft.entity.player.PlayerCapabilities;
import org.jetbrains.annotations.NotNull;

public final class PlayerCapabilitiesImplKt {
    @NotNull
    public static final PlayerCapabilities unwrap(@NotNull IPlayerCapabilities $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((PlayerCapabilitiesImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IPlayerCapabilities wrap(@NotNull PlayerCapabilities $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new PlayerCapabilitiesImpl($this$wrap);
    }
}
