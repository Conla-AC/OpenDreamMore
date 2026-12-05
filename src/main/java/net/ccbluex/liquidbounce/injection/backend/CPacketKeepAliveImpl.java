package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketKeepAlive;
import net.minecraft.network.play.client.CPacketKeepAlive;
import org.jetbrains.annotations.NotNull;

public final class CPacketKeepAliveImpl<T extends CPacketKeepAlive> extends PacketImpl<T>
        implements ICPacketKeepAlive {
    public CPacketKeepAliveImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
