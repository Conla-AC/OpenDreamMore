package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.minecraft.client.entity.EntityPlayerSP;
import org.jetbrains.annotations.NotNull;

public final class EntityPlayerSPImplKt {
    @NotNull
    public static final EntityPlayerSP unwrap(@NotNull IEntityPlayerSP $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (EntityPlayerSP) ((EntityPlayerSPImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IEntityPlayerSP wrap(@NotNull EntityPlayerSP $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new EntityPlayerSPImpl<EntityPlayerSP>($this$wrap);
    }
}
