package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.IEnumConnectionState;
import net.minecraft.network.EnumConnectionState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EnumConnectionStateImpl implements IEnumConnectionState {
    @NotNull private final EnumConnectionState wrapped;

    @Override
    public boolean isHandshake() {
        return this.wrapped == EnumConnectionState.HANDSHAKING;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof EnumConnectionStateImpl && ((EnumConnectionStateImpl) other).wrapped == this.wrapped;
    }

    @NotNull
    public final EnumConnectionState getWrapped() {
        return this.wrapped;
    }

    public EnumConnectionStateImpl(@NotNull EnumConnectionState wrapped) {
        Intrinsics.checkParameterIsNotNull((Object) wrapped, "");
        this.wrapped = wrapped;
    }
}
