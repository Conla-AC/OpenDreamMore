package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagString;
import net.minecraft.nbt.NBTTagString;
import org.jetbrains.annotations.NotNull;

public final class NBTTagStringImpl<T extends NBTTagString> extends NBTBaseImpl<T>
        implements INBTTagString {
    public NBTTagStringImpl(@NotNull T wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
