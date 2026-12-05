package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovementInput;
import net.minecraft.util.MovementInput;
import org.jetbrains.annotations.NotNull;

public final class MovementInputImplKt {
    @NotNull
    public static final MovementInput unwrap(@NotNull IMovementInput $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((MovementInputImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IMovementInput wrap(@NotNull MovementInput $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new MovementInputImpl($this$wrap);
    }
}
