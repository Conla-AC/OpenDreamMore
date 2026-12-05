package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.minecraft.block.Block;
import org.jetbrains.annotations.NotNull;

public final class BlockImplKt {
    @NotNull
    public static final Block unwrap(@NotNull IBlock $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((BlockImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IBlock wrap(@NotNull Block $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new BlockImpl($this$wrap);
    }
}
