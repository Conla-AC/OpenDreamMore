package net.ccbluex.liquidbounce.utils.entity;

import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import org.jetbrains.annotations.Nullable;

public interface RaycastEntityFilter {
    public boolean canRaycast(@Nullable IEntity entity);
}
