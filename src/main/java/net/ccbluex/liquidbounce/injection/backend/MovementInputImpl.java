package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IMovementInput;
import net.minecraft.util.MovementInput;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MovementInputImpl implements IMovementInput {
    @NotNull private final MovementInput wrapped;

    @Override
    public float getMoveForward() {
        return this.wrapped.field_192832_b;
    }

    @Override
    public float getMoveStrafe() {
        return this.wrapped.field_78902_a;
    }

    @Override
    public boolean getJump() {
        return this.wrapped.field_78901_c;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof MovementInputImpl && Intrinsics.areEqual(((MovementInputImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final MovementInput getWrapped() {
        return this.wrapped;
    }

    public MovementInputImpl(@NotNull MovementInput wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
