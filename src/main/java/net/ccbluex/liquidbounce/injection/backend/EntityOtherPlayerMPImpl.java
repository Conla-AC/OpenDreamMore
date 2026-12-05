package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityOtherPlayerMP;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import org.jetbrains.annotations.NotNull;

public final class EntityOtherPlayerMPImpl<T extends EntityOtherPlayerMP>
        extends EntityPlayerImpl<T> implements IEntityOtherPlayerMP {
    public EntityOtherPlayerMPImpl(@NotNull T wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
