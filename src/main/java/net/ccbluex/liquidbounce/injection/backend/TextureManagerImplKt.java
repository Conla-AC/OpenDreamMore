package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.render.texture.ITextureManager;
import net.minecraft.client.renderer.texture.TextureManager;
import org.jetbrains.annotations.NotNull;

public final class TextureManagerImplKt {
    @NotNull
    public static final TextureManager unwrap(@NotNull ITextureManager $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((TextureManagerImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ITextureManager wrap(@NotNull TextureManager $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new TextureManagerImpl($this$wrap);
    }
}
