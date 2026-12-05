package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;

final class ChunkImpl$getEntitiesWithinAABBForEntity$2 extends FunctionReference
        implements Function1 {
    public static final ChunkImpl$getEntitiesWithinAABBForEntity$2 INSTANCE = new ChunkImpl$getEntitiesWithinAABBForEntity$2();

    @Override
    public Object invoke(Object value) {
        return this.invoke((IEntity) value);
    }

    @NotNull
    public final Entity invoke(@NotNull IEntity iEntity) {
        Intrinsics.checkParameterIsNotNull(iEntity, "");

        return ((EntityImpl) iEntity).getWrapped();
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(EntityImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "unwrap";
    }

    @Override
    public final String getSignature() {
        return "unwrap(Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;)Lnet/minecraft/entity/Entity;";
    }

    ChunkImpl$getEntitiesWithinAABBForEntity$2() {
        super(1);
    }
}
