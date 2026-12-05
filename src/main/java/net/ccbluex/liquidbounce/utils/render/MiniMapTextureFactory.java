package net.ccbluex.liquidbounce.utils.render;

import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

final class MiniMapTextureFactory implements Function {
    public static final MiniMapTextureFactory the;

    public Object apply(Object value) {
        return this.the((MiniMapChunkLocation) value);
    }

    @NotNull
    public final MiniMapRegister$MiniMapTexture the(@NotNull MiniMapChunkLocation clear$the) {
        Intrinsics.checkParameterIsNotNull(clear$the, "");
        return new MiniMapRegister$MiniMapTexture();
    }

    MiniMapTextureFactory() {}

    static {
        the = new MiniMapTextureFactory();
    }
}
