package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.entity.IEnumCreatureAttribute;
import net.minecraft.entity.EnumCreatureAttribute;
import org.jetbrains.annotations.NotNull;

public final class EnumCreatureAttributeImplKt {
    @NotNull
    public static final EnumCreatureAttribute unwrap(@NotNull IEnumCreatureAttribute $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((EnumCreatureAttributeImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IEnumCreatureAttribute wrap(@NotNull EnumCreatureAttribute $this$wrap) {
        Intrinsics.checkParameterIsNotNull((Object) $this$wrap, "");
        return new EnumCreatureAttributeImpl($this$wrap);
    }
}
