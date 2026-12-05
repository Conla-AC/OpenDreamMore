package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.audio.ISoundHandler;
import net.minecraft.client.audio.SoundHandler;
import org.jetbrains.annotations.NotNull;

public final class SoundHandlerImplKt {
    @NotNull
    public static final SoundHandler unwrap(@NotNull ISoundHandler $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((SoundHandlerImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ISoundHandler wrap(@NotNull SoundHandler $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new SoundHandlerImpl($this$wrap);
    }
}
