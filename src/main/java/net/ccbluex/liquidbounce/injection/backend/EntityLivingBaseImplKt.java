package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.minecraft.entity.EntityLivingBase;
import org.jetbrains.annotations.NotNull;

public final class EntityLivingBaseImplKt {
    @NotNull
    public static final EntityLivingBase unwrap(@NotNull IEntityLivingBase $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (EntityLivingBase) ((EntityLivingBaseImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IEntityLivingBase wrap(@NotNull EntityLivingBase $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new EntityLivingBaseImpl<EntityLivingBase>($this$wrap);
    }
}
