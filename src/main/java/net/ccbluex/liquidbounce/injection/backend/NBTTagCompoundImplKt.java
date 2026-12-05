package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagCompound;
import net.minecraft.nbt.NBTTagCompound;
import org.jetbrains.annotations.NotNull;

public final class NBTTagCompoundImplKt {
    @NotNull
    public static final NBTTagCompound unwrap(@NotNull INBTTagCompound $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (NBTTagCompound) ((NBTTagCompoundImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final INBTTagCompound wrap(@NotNull NBTTagCompound $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new NBTTagCompoundImpl($this$wrap);
    }
}
