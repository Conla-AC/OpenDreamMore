package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityTNTPrimed;
import net.minecraft.entity.item.EntityTNTPrimed;
import org.jetbrains.annotations.NotNull;

public final class EntityTNTPrimedImpl extends EntityImpl<EntityTNTPrimed>
        implements IEntityTNTPrimed {
    @Override
    public int getFuse() {
        return ((EntityTNTPrimed) this.getWrapped()).func_184536_l();
    }

    public EntityTNTPrimedImpl(@NotNull EntityTNTPrimed wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
