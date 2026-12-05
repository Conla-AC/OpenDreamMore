package net.ccbluex.liquidbounce.event;

import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import org.jetbrains.annotations.Nullable;

public final class AttackEvent extends Event {
    @Nullable private final IEntity targetEntity;

    @Nullable
    public final IEntity getTargetEntity() {
        return this.targetEntity;
    }

    public AttackEvent(@Nullable IEntity iEntity) {
        this.targetEntity = iEntity;
    }
}
