package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;

public final class BackendWrapperCtorChecks {
    private BackendWrapperCtorChecks() {}

    public static <T> T require(T value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        return value;
    }

    public static <T> T requirePair(Object first, T second) {
        Intrinsics.checkParameterIsNotNull(first, "");
        Intrinsics.checkParameterIsNotNull(second, "");
        return second;
    }

    public static Object checkedSlotMinecraft(Object wrapped, Object mc) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        Intrinsics.checkParameterIsNotNull(mc, "");
        return ((MinecraftImpl) mc).getWrapped();
    }
}
