package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.settings.IKeyBinding;
import net.minecraft.client.settings.KeyBinding;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class KeyBindingImpl implements IKeyBinding {
    @NotNull private final KeyBinding wrapped;

    @Override
    public int getKeyCode() {
        return this.wrapped.func_151463_i();
    }

    @Override
    public boolean getPressed() {
        return this.wrapped.field_74513_e;
    }

    @Override
    public void setPressed(boolean value2) {
        this.wrapped.field_74513_e = value2;
    }

    @Override
    public boolean isKeyDown() {
        return this.wrapped.func_151470_d();
    }

    @Override
    public void onTick(int keyCode) {
        KeyBinding.func_74507_a(keyCode);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof KeyBindingImpl && Intrinsics.areEqual(((KeyBindingImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final KeyBinding getWrapped() {
        return this.wrapped;
    }

    public KeyBindingImpl(@NotNull KeyBinding wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
