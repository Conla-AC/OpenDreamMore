package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTBase;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagCompound;
import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import org.jetbrains.annotations.NotNull;

public final class NBTTagListImpl extends NBTBaseImpl<NBTTagList> implements INBTTagList {
    @Override
    public boolean hasNoTags() {
        return ((NBTTagList) this.getWrapped()).func_82582_d();
    }

    @Override
    public int tagCount() {
        return ((NBTTagList) this.getWrapped()).func_74745_c();
    }

    @Override
    @NotNull
    public INBTTagCompound getCompoundTagAt(int index) {
        NBTTagCompound nBTTagCompound = ((NBTTagList) this.getWrapped()).func_150305_b(index);
        Intrinsics.checkExpressionValueIsNotNull(nBTTagCompound, "");

        return new NBTTagCompoundImpl(nBTTagCompound);
    }

    @Override
    public void appendTag(@NotNull INBTBase createNBTTagString) {
        Intrinsics.checkParameterIsNotNull(createNBTTagString, "");

        this.getWrapped().func_74742_a(((NBTBaseImpl) createNBTTagString).getWrapped());
    }

    public NBTTagListImpl(@NotNull NBTTagList wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
