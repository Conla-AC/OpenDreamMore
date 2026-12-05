package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

final class WorldClientImpl$playerEntities$1 extends FunctionReference implements Function1 {
    public static final WorldClientImpl$playerEntities$1 INSTANCE = new WorldClientImpl$playerEntities$1();

    @Override
    public Object invoke(Object value) {
        return this.invoke((IEntityPlayer) value);
    }

    @NotNull
    public final EntityPlayer invoke(@NotNull IEntityPlayer iEntityPlayer) {
        Intrinsics.checkParameterIsNotNull(iEntityPlayer, "");

        return (EntityPlayer) ((EntityPlayerImpl) iEntityPlayer).getWrapped();
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(EntityPlayerImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "unwrap";
    }

    @Override
    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/IEntityPlayer;)Lnet/minecraft/entity/player/EntityPlayer;";
    }

    WorldClientImpl$playerEntities$1() {
        super(1);
    }
}
