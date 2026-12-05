package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.minecraft.util.math.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

final class WorldImpl$getCollidingBoundingBoxes$2 extends FunctionReference implements Function1 {
    public static final WorldImpl$getCollidingBoundingBoxes$2 INSTANCE = new WorldImpl$getCollidingBoundingBoxes$2();

    @Override
    public Object invoke(Object value) {
        return this.invoke((AxisAlignedBB) value);
    }

    @NotNull
    public final IAxisAlignedBB invoke(@NotNull AxisAlignedBB axisAlignedBB) {
        Intrinsics.checkParameterIsNotNull(axisAlignedBB, "");

        return new AxisAlignedBBImpl(axisAlignedBB);
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(AxisAlignedBBImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "wrap";
    }

    @Override
    public final String getSignature() {
        return "wrap(Lnet/minecraft/util/math/AxisAlignedBB;)Lnet/ccbluex/liquidbounce/api/minecraft/util/IAxisAlignedBB;";
    }

    WorldImpl$getCollidingBoundingBoxes$2() {
        super(1);
    }
}
