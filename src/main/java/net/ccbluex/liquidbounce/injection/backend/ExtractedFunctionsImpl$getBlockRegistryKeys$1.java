package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

final class ExtractedFunctionsImpl$getBlockRegistryKeys$1 extends FunctionReference
        implements Function1 {
    public static final ExtractedFunctionsImpl$getBlockRegistryKeys$1 INSTANCE = new ExtractedFunctionsImpl$getBlockRegistryKeys$1();

    @Override
    public Object invoke(Object value) {
        return this.invoke((IResourceLocation) value);
    }

    @NotNull
    public final ResourceLocation invoke(@NotNull IResourceLocation iResourceLocation) {
        Intrinsics.checkParameterIsNotNull(iResourceLocation, "");

        return ((ResourceLocationImpl) iResourceLocation).getWrapped();
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(ResourceLocationImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "unwrap";
    }

    @Override
    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/util/IResourceLocation;)Lnet/minecraft/util/ResourceLocation;";
    }

    ExtractedFunctionsImpl$getBlockRegistryKeys$1() {
        super(1);
    }
}
