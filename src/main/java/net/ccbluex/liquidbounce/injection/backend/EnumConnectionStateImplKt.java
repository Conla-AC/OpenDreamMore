package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.IEnumConnectionState;
import net.minecraft.network.EnumConnectionState;
import org.jetbrains.annotations.NotNull;

public final class EnumConnectionStateImplKt {
    @NotNull
    public static final EnumConnectionState unwrap(@NotNull IEnumConnectionState $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((EnumConnectionStateImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IEnumConnectionState wrap(@NotNull EnumConnectionState $this$wrap) {
        Intrinsics.checkParameterIsNotNull((Object) $this$wrap, "");
        return new EnumConnectionStateImpl($this$wrap);
    }
}
