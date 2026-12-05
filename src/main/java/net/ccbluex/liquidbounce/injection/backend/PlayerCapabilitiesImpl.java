package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.entity.player.IPlayerCapabilities;
import net.minecraft.entity.player.PlayerCapabilities;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlayerCapabilitiesImpl implements IPlayerCapabilities {
    @NotNull private final PlayerCapabilities wrapped;

    @Override
    public boolean getAllowFlying() {
        return this.wrapped.field_75101_c;
    }

    @Override
    public boolean isFlying() {
        return this.wrapped.field_75100_b;
    }

    @Override
    public void setFlying(boolean value2) {
        this.wrapped.field_75100_b = value2;
    }

    @Override
    public boolean isCreativeMode() {
        return this.wrapped.field_75098_d;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof PlayerCapabilitiesImpl && Intrinsics.areEqual(((PlayerCapabilitiesImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final PlayerCapabilities getWrapped() {
        return this.wrapped;
    }

    public PlayerCapabilitiesImpl(@NotNull PlayerCapabilities wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
