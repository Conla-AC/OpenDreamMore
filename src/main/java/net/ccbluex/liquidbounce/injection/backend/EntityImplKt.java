package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;

public final class EntityImplKt {
    @NotNull
    public static final Entity unwrap(@NotNull IEntity $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((EntityImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IEntity wrap(@NotNull Entity $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new EntityImpl<Entity>($this$wrap);
    }
}
