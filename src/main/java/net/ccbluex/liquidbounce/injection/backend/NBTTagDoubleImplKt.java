package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagDouble;
import net.minecraft.nbt.NBTTagDouble;
import org.jetbrains.annotations.NotNull;

public final class NBTTagDoubleImplKt {
    @NotNull
    public static final NBTTagDouble unwrap(@NotNull INBTTagDouble $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (NBTTagDouble) ((NBTTagDoubleImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final INBTTagDouble wrap(@NotNull NBTTagDouble $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new NBTTagDoubleImpl<NBTTagDouble>($this$wrap);
    }
}
