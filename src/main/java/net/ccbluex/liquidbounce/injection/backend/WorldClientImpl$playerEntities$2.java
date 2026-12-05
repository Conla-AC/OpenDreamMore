package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

final class WorldClientImpl$playerEntities$2 extends FunctionReference implements Function1 {
    public static final WorldClientImpl$playerEntities$2 INSTANCE = new WorldClientImpl$playerEntities$2();

    @Override
    public Object invoke(Object value) {
        return this.invoke((EntityPlayer) value);
    }

    @NotNull
    public final IEntityPlayer invoke(@NotNull EntityPlayer entityPlayer) {
        Intrinsics.checkParameterIsNotNull(entityPlayer, "");

        return new EntityPlayerImpl<EntityPlayer>(entityPlayer);
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(EntityPlayerImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "wrap";
    }

    @Override
    public final String getSignature() {
        return "wrap(Lnet/minecraft/entity/player/EntityPlayer;)Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/player/IEntityPlayer;";
    }

    WorldClientImpl$playerEntities$2() {
        super(1);
    }
}
