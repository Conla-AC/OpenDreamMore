package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity;
import net.minecraft.tileentity.TileEntity;
import org.jetbrains.annotations.NotNull;

final class WorldClientImpl$loadedTileEntityList$1 extends FunctionReference implements Function1 {
    public static final WorldClientImpl$loadedTileEntityList$1 INSTANCE = new WorldClientImpl$loadedTileEntityList$1();

    @Override
    public Object invoke(Object value) {
        return this.invoke((ITileEntity) value);
    }

    @NotNull
    public final TileEntity invoke(@NotNull ITileEntity iTileEntity) {
        Intrinsics.checkParameterIsNotNull(iTileEntity, "");

        return ((TileEntityImpl) iTileEntity).getWrapped();
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(TileEntityImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "unwrap";
    }

    @Override
    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/tileentity/ITileEntity;)Lnet/minecraft/tileentity/TileEntity;";
    }

    WorldClientImpl$loadedTileEntityList$1() {
        super(1);
    }
}
