package net.ccbluex.liquidbounce.event;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import org.jetbrains.annotations.NotNull;

public final class EntityKillEvent extends Event {
    @NotNull private final IEntityLivingBase the;

    @NotNull
    public final IEntityLivingBase the() {
        return this.the;
    }

    public EntityKillEvent(@NotNull IEntityLivingBase iEntityLivingBase) {
        Intrinsics.checkParameterIsNotNull(iEntityLivingBase, "");
        this.the = iEntityLivingBase;
    }
}
