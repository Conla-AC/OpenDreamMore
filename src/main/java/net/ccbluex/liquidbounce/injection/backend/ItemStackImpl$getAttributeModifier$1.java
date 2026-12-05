package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.entity.ai.attributes.IAttributeModifier;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import org.jetbrains.annotations.NotNull;

final class ItemStackImpl$getAttributeModifier$1 extends FunctionReference implements Function1 {
    public static final ItemStackImpl$getAttributeModifier$1 INSTANCE = new ItemStackImpl$getAttributeModifier$1();

    @Override
    public Object invoke(Object value) {
        return this.invoke((IAttributeModifier) value);
    }

    @NotNull
    public final AttributeModifier invoke(@NotNull IAttributeModifier iAttributeModifier) {
        Intrinsics.checkParameterIsNotNull(iAttributeModifier, "");

        return ((AttributeModifierImpl) iAttributeModifier).getWrapped();
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(AttributeModifierImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "unwrap";
    }

    @Override
    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/entity/ai/attributes/IAttributeModifier;)Lnet/minecraft/entity/ai/attributes/AttributeModifier;";
    }

    ItemStackImpl$getAttributeModifier$1() {
        super(1);
    }
}
