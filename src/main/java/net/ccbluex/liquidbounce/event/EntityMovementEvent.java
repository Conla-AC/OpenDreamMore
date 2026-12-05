package net.ccbluex.liquidbounce.event;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EntityMovementEvent extends Event {
    @NotNull private final IEntity movedEntity;

    @NotNull
    public final IEntity the() {
        return this.movedEntity;
    }

    public EntityMovementEvent(@NotNull IEntity iEntity) {
        Intrinsics.checkParameterIsNotNull(iEntity, "");
        this.movedEntity = iEntity;
    }

    @NotNull
    public final IEntity be() {
        return this.movedEntity;
    }

    @NotNull
    public final EntityMovementEvent copy(@NotNull IEntity iEntity) {
        Intrinsics.checkParameterIsNotNull(iEntity, "");
        return new EntityMovementEvent(iEntity);
    }

    public static EntityMovementEvent the(
            EntityMovementEvent entityMovementEvent, IEntity iEntity, int intValue, Object value) {
        if ((intValue & 1) != 0) {
            iEntity = entityMovementEvent.movedEntity;
        }

        return entityMovementEvent.copy(iEntity);
    }

    @NotNull
    public String toString() {
        return "EntityMovementEvent(movedEntity=" + this.movedEntity + ")";
    }

    public int hashCode() {
        IEntity iEntity = this.movedEntity;
        return iEntity != null ? iEntity.hashCode() : 0;
    }

    public boolean equals(@Nullable Object value) {
        if (this != value) {
            if (!(value instanceof EntityMovementEvent)) return false;

            EntityMovementEvent entityMovementEvent3 = (EntityMovementEvent) value;
            if (!Intrinsics.areEqual(this.movedEntity, entityMovementEvent3.movedEntity))
                return false;
        }

        return true;
    }
}
