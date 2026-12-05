package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketEntity;
import net.minecraft.network.play.server.SPacketEntity;
import org.jetbrains.annotations.NotNull;

public final class SPacketEntityImplKt {
    @NotNull
    public static final SPacketEntity unwrap(@NotNull ISPacketEntity $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (SPacketEntity) ((SPacketEntityImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ISPacketEntity wrap(@NotNull SPacketEntity $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new SPacketEntityImpl<SPacketEntity>($this$wrap);
    }
}
