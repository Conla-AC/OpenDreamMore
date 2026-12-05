package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketClientStatus;
import net.minecraft.network.play.client.CPacketClientStatus;
import org.jetbrains.annotations.NotNull;

public final class CPacketClientStatusImpl<T extends CPacketClientStatus> extends PacketImpl<T>
        implements ICPacketClientStatus {
    public CPacketClientStatusImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
