package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IServerData;
import net.minecraft.client.multiplayer.ServerData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ServerDataImpl implements IServerData {
    @NotNull private final ServerData wrapped;

    @Override
    public long getPingToServer() {
        return this.wrapped.field_78844_e;
    }

    @Override
    public int getVersion() {
        return this.wrapped.field_82821_f;
    }

    @Override
    @NotNull
    public String getGameVersion() {
        String field_82822_g = this.wrapped.field_82822_g;
        Intrinsics.checkExpressionValueIsNotNull(field_82822_g, "");
        return field_82822_g;
    }

    @Override
    @NotNull
    public String getServerMOTD() {
        String field_78843_d = this.wrapped.field_78843_d;
        Intrinsics.checkExpressionValueIsNotNull(field_78843_d, "");
        return field_78843_d;
    }

    @Override
    @NotNull
    public String getPopulationInfo() {
        String field_78846_c = this.wrapped.field_78846_c;
        Intrinsics.checkExpressionValueIsNotNull(field_78846_c, "");
        return field_78846_c;
    }

    @Override
    @NotNull
    public String getServerName() {
        String field_78847_a = this.wrapped.field_78847_a;
        Intrinsics.checkExpressionValueIsNotNull(field_78847_a, "");
        return field_78847_a;
    }

    @Override
    @NotNull
    public String getServerIP() {
        String field_78845_b = this.wrapped.field_78845_b;
        Intrinsics.checkExpressionValueIsNotNull(field_78845_b, "");
        return field_78845_b;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof ServerDataImpl && Intrinsics.areEqual(((ServerDataImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final ServerData getWrapped() {
        return this.wrapped;
    }

    public ServerDataImpl(@NotNull ServerData wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
