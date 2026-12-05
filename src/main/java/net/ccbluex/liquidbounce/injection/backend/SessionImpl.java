package net.ccbluex.liquidbounce.injection.backend;

import com.mojang.authlib.GameProfile;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.ISession;
import net.minecraft.util.Session;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SessionImpl implements ISession {
    @NotNull private final Session wrapped;

    @Override
    @NotNull
    public GameProfile getProfile() {
        GameProfile gameProfile = this.wrapped.func_148256_e();
        Intrinsics.checkExpressionValueIsNotNull(gameProfile, "");
        return gameProfile;
    }

    @Override
    @NotNull
    public String getUsername() {
        String text = this.wrapped.func_111285_a();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    @NotNull
    public String getPlayerId() {
        String text = this.wrapped.func_148255_b();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    @NotNull
    public String getSessionType() {
        return this.wrapped.field_152429_d.name();
    }

    @Override
    @NotNull
    public String getToken() {
        String text = this.wrapped.func_148254_d();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof SessionImpl && Intrinsics.areEqual(((SessionImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final Session getWrapped() {
        return this.wrapped;
    }

    public SessionImpl(@NotNull Session wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
