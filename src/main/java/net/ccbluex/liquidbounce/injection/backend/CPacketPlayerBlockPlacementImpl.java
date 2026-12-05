package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerBlockPlacement;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import org.jetbrains.annotations.NotNull;

public final class CPacketPlayerBlockPlacementImpl<T extends CPacketPlayerTryUseItemOnBlock>
        extends PacketImpl<T> implements ICPacketPlayerBlockPlacement {
    public CPacketPlayerBlockPlacementImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
