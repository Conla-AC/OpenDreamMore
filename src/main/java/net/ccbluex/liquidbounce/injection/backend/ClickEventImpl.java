package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.event.IClickEvent;
import net.minecraft.util.text.event.ClickEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ClickEventImpl implements IClickEvent {
    @NotNull private final ClickEvent wrapped;

    public boolean equals(@Nullable Object other) {
        return other instanceof ClickEventImpl && Intrinsics.areEqual(((ClickEventImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final ClickEvent getWrapped() {
        return this.wrapped;
    }

    public ClickEventImpl(@NotNull ClickEvent wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
