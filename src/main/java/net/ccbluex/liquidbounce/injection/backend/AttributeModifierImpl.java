package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.entity.ai.attributes.IAttributeModifier;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import org.jetbrains.annotations.NotNull;

public final class AttributeModifierImpl implements IAttributeModifier {
    @NotNull private final AttributeModifier wrapped;

    @Override
    public double getAmount() {
        return this.wrapped.func_111164_d();
    }

    @NotNull
    public final AttributeModifier getWrapped() {
        return this.wrapped;
    }

    public AttributeModifierImpl(@NotNull AttributeModifier wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
