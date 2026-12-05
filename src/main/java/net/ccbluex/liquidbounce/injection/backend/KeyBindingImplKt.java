package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.settings.IKeyBinding;
import net.minecraft.client.settings.KeyBinding;
import org.jetbrains.annotations.NotNull;

public final class KeyBindingImplKt {
    @NotNull
    public static final KeyBinding unwrap(@NotNull IKeyBinding $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((KeyBindingImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IKeyBinding wrap(@NotNull KeyBinding $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new KeyBindingImpl($this$wrap);
    }
}
