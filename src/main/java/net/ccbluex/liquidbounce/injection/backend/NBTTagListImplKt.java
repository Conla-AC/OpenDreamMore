package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagList;
import net.minecraft.nbt.NBTTagList;
import org.jetbrains.annotations.NotNull;

public final class NBTTagListImplKt {
    @NotNull
    public static final NBTTagList unwrap(@NotNull INBTTagList $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (NBTTagList) ((NBTTagListImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final INBTTagList wrap(@NotNull NBTTagList $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new NBTTagListImpl($this$wrap);
    }
}
