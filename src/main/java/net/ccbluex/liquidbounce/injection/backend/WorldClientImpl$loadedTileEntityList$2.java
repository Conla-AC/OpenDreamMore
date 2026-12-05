package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.tileentity.ITileEntity;
import net.minecraft.tileentity.TileEntity;
import org.jetbrains.annotations.NotNull;

final class WorldClientImpl$loadedTileEntityList$2 extends FunctionReference implements Function1 {
    public static final WorldClientImpl$loadedTileEntityList$2 INSTANCE = new WorldClientImpl$loadedTileEntityList$2();

    @Override
    public Object invoke(Object value) {
        return this.invoke((TileEntity) value);
    }

    @NotNull
    public final ITileEntity invoke(@NotNull TileEntity tileEntity) {
        Intrinsics.checkParameterIsNotNull(tileEntity, "");

        return new TileEntityImpl(tileEntity);
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(TileEntityImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "wrap";
    }

    @Override
    public final String getSignature() {
        return "wrap(Lnet/minecraft/tileentity/TileEntity;)Lnet/ccbluex/liquidbounce/api/minecraft/tileentity/ITileEntity;";
    }

    WorldClientImpl$loadedTileEntityList$2() {
        super(1);
    }
}
