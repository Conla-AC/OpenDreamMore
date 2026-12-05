package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

final class ExtractedFunctionsImpl$getBlockRegistryKeys$2 extends FunctionReference
        implements Function1 {
    public static final ExtractedFunctionsImpl$getBlockRegistryKeys$2 INSTANCE = new ExtractedFunctionsImpl$getBlockRegistryKeys$2();

    @Override
    public Object invoke(Object value) {
        return this.invoke((ResourceLocation) value);
    }

    @NotNull
    public final IResourceLocation invoke(@NotNull ResourceLocation resourceLocation) {
        Intrinsics.checkParameterIsNotNull(resourceLocation, "");

        return new ResourceLocationImpl(resourceLocation);
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(ResourceLocationImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "wrap";
    }

    @Override
    public final String getSignature() {
        return "wrap(Lnet/minecraft/util/ResourceLocation;)Lnet/ccbluex/liquidbounce/api/minecraft/util/IResourceLocation;";
    }

    ExtractedFunctionsImpl$getBlockRegistryKeys$2() {
        super(1);
    }
}
