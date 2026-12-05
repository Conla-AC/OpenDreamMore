package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTBase;
import net.minecraft.nbt.NBTBase;
import org.jetbrains.annotations.NotNull;

public final class NBTBaseImplKt {
    @NotNull
    public static final NBTBase unwrap(@NotNull INBTBase $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((NBTBaseImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final INBTBase wrap(@NotNull NBTBase $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new NBTBaseImpl<NBTBase>($this$wrap);
    }
}
