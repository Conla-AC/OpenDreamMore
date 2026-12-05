package net.ccbluex.liquidbounce.utils.block;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.IClassProvider;
import org.jetbrains.annotations.Nullable;

public final class BlockLiquidFunctionReference01 extends FunctionReference implements Function1 {
    public Object invoke(Object value) {
        return this.the(value);
    }

    public final boolean the(@Nullable Object value) {
        return ((IClassProvider) this.receiver).isBlockLiquid(value);
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinClass(IClassProvider.class);
    }

    @Override
    public final String getName() {
        return "isBlockLiquid";
    }

    @Override
    public final String getSignature() {
        return "isBlockLiquid(Ljava/lang/Object;)Z";
    }

    public BlockLiquidFunctionReference01(IClassProvider iClassProvider) {
        super(1, iClassProvider);
    }
}
