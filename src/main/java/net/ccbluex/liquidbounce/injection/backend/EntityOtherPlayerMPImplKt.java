package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityOtherPlayerMP;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import org.jetbrains.annotations.NotNull;

public final class EntityOtherPlayerMPImplKt {
    @NotNull
    public static final EntityOtherPlayerMP unwrap(@NotNull IEntityOtherPlayerMP $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (EntityOtherPlayerMP) ((EntityOtherPlayerMPImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IEntityOtherPlayerMP wrap(@NotNull EntityOtherPlayerMP $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new EntityOtherPlayerMPImpl<EntityOtherPlayerMP>($this$wrap);
    }
}
