package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial;
import net.minecraft.block.material.Material;
import org.jetbrains.annotations.NotNull;

public final class MaterialImplKt {
    @NotNull
    public static final Material unwrap(@NotNull IMaterial $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((MaterialImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IMaterial wrap(@NotNull Material $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new MaterialImpl($this$wrap);
    }
}
