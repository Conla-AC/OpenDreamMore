package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity;
import net.minecraft.tileentity.TileEntity;
import org.jetbrains.annotations.NotNull;

public final class TileEntityImplKt {
    @NotNull
    public static final TileEntity unwrap(@NotNull ITileEntity $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((TileEntityImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ITileEntity wrap(@NotNull TileEntity $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new TileEntityImpl($this$wrap);
    }
}
