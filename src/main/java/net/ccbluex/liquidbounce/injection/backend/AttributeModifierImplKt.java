package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.entity.ai.attributes.IAttributeModifier;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import org.jetbrains.annotations.NotNull;

public final class AttributeModifierImplKt {
    @NotNull
    public static final AttributeModifier unwrap(@NotNull IAttributeModifier $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((AttributeModifierImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IAttributeModifier wrap(@NotNull AttributeModifier $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new AttributeModifierImpl($this$wrap);
    }
}
