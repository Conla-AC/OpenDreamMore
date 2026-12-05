package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;

final class WorldClientImpl$loadedEntityList$2 extends FunctionReference implements Function1 {
    public static final WorldClientImpl$loadedEntityList$2 INSTANCE = new WorldClientImpl$loadedEntityList$2();

    @Override
    public Object invoke(Object value) {
        return this.invoke((Entity) value);
    }

    @NotNull
    public final IEntity invoke(@NotNull Entity entity) {
        Intrinsics.checkParameterIsNotNull(entity, "");

        return new EntityImpl<Entity>(entity);
    }

    @Override
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinPackage(EntityImplKt.class, "in");
    }

    @Override
    public final String getName() {
        return "wrap";
    }

    @Override
    public final String getSignature() {
        return "wrap(Lnet/minecraft/entity/Entity;)Lnet/ccbluex/liquidbounce/api/minecraft/client/entity/IEntity;";
    }

    WorldClientImpl$loadedEntityList$2() {
        super(1);
    }
}
