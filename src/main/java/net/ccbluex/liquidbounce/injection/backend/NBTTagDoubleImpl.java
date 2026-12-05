package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.nbt.INBTTagDouble;
import net.minecraft.nbt.NBTTagDouble;
import org.jetbrains.annotations.NotNull;

public final class NBTTagDoubleImpl<T extends NBTTagDouble> extends NBTBaseImpl<T>
        implements INBTTagDouble {
    public NBTTagDoubleImpl(@NotNull T wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
