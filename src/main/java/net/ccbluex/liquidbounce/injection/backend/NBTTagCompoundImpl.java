package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTBase;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagCompound;
import net.minecraft.nbt.NBTTagCompound;
import org.jetbrains.annotations.NotNull;

public final class NBTTagCompoundImpl extends NBTBaseImpl<NBTTagCompound>
        implements INBTTagCompound {
    @Override
    public boolean hasKey(@NotNull String name) {
        Intrinsics.checkParameterIsNotNull(name, "");
        return ((NBTTagCompound) this.getWrapped()).func_74764_b(name);
    }

    @Override
    public short getShort(@NotNull String name) {
        Intrinsics.checkParameterIsNotNull(name, "");
        return ((NBTTagCompound) this.getWrapped()).func_74765_d(name);
    }

    @Override
    public void setString(@NotNull String key, @NotNull String value2) {
        Intrinsics.checkParameterIsNotNull(key, "");
        Intrinsics.checkParameterIsNotNull(value2, "");
        ((NBTTagCompound) this.getWrapped()).func_74778_a(key, value2);
    }

    @Override
    public void setTag(@NotNull String key, @NotNull INBTBase tag) {
        Intrinsics.checkParameterIsNotNull(key, "");
        Intrinsics.checkParameterIsNotNull(tag, "");

        this.getWrapped().func_74782_a(key, ((NBTBaseImpl) tag).getWrapped());
    }

    @Override
    public void setInteger(@NotNull String key, int value2) {
        Intrinsics.checkParameterIsNotNull(key, "");
        ((NBTTagCompound) this.getWrapped()).func_74768_a(key, value2);
    }

    public NBTTagCompoundImpl(@NotNull NBTTagCompound wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
