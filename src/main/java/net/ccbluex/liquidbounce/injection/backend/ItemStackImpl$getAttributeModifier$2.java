package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.entity.ai.attributes.IAttributeModifier;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import org.jetbrains.annotations.NotNull;

final class ItemStackImpl$getAttributeModifier$2 extends FunctionReference implements Function1 {
    public static final ItemStackImpl$getAttributeModifier$2 INSTANCE = new ItemStackImpl$getAttributeModifier$2();

    @Override
    public Object invoke(Object value) {
        return this.invoke((AttributeModifier) value);
    }

    @NotNull
    public final IAttributeModifier invoke(@NotNull AttributeModifier attributeModifier) {
        Intrinsics.checkParameterIsNotNull(attributeModifier, "");

        return new AttributeModifierImpl(attributeModifier);
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(AttributeModifierImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "wrap";
    }

    @Override
    public final String getSignature() {
        return "wrap(Lnet/minecraft/entity/ai/attributes/AttributeModifier;)Lnet/ccbluex/liquidbounce/api/minecraft/entity/ai/attributes/IAttributeModifier;";
    }

    ItemStackImpl$getAttributeModifier$2() {
        super(1);
    }
}
