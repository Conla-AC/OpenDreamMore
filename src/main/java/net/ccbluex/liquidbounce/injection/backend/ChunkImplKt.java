package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.world.IChunk;
import net.minecraft.world.chunk.Chunk;
import org.jetbrains.annotations.NotNull;

public final class ChunkImplKt {
    @NotNull
    public static final Chunk unwrap(@NotNull IChunk $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ChunkImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IChunk wrap(@NotNull Chunk $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ChunkImpl($this$wrap);
    }
}
