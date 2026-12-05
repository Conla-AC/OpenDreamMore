package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

public final class MinecraftImplKt {
    @NotNull
    public static final Minecraft unwrap(@NotNull IMinecraft $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((MinecraftImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IMinecraft wrap(@NotNull Minecraft $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new MinecraftImpl($this$wrap);
    }
}
