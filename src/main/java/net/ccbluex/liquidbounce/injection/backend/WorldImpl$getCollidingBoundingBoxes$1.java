package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.minecraft.util.math.AxisAlignedBB;
import org.jetbrains.annotations.NotNull;

final class WorldImpl$getCollidingBoundingBoxes$1 extends FunctionReference implements Function1 {
    public static final WorldImpl$getCollidingBoundingBoxes$1 INSTANCE = new WorldImpl$getCollidingBoundingBoxes$1();

    @Override
    public Object invoke(Object value) {
        return this.invoke((IAxisAlignedBB) value);
    }

    @NotNull
    public final AxisAlignedBB invoke(@NotNull IAxisAlignedBB iAxisAlignedBB) {
        Intrinsics.checkParameterIsNotNull(iAxisAlignedBB, "");

        return ((AxisAlignedBBImpl) iAxisAlignedBB).getWrapped();
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(AxisAlignedBBImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "unwrap";
    }

    @Override
    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/util/IAxisAlignedBB;)Lnet/minecraft/util/math/AxisAlignedBB;";
    }

    WorldImpl$getCollidingBoundingBoxes$1() {
        super(1);
    }
}
