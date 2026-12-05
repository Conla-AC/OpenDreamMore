package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagString;
import net.minecraft.nbt.NBTTagString;
import org.jetbrains.annotations.NotNull;

public final class NBTTagStringImplKt {
    @NotNull
    public static final NBTTagString unwrap(@NotNull INBTTagString $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (NBTTagString) ((NBTTagStringImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final INBTTagString wrap(@NotNull NBTTagString $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new NBTTagStringImpl<NBTTagString>($this$wrap);
    }
}
