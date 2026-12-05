package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.ISession;
import net.minecraft.util.Session;
import org.jetbrains.annotations.NotNull;

public final class SessionImplKt {
    @NotNull
    public static final Session unwrap(@NotNull ISession $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((SessionImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ISession wrap(@NotNull Session $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new SessionImpl($this$wrap);
    }
}
