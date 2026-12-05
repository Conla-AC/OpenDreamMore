package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

public final class EntityPlayerImplKt {
    @NotNull
    public static final EntityPlayer unwrap(@NotNull IEntityPlayer $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (EntityPlayer) ((EntityPlayerImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IEntityPlayer wrap(@NotNull EntityPlayer $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new EntityPlayerImpl<EntityPlayer>($this$wrap);
    }
}
