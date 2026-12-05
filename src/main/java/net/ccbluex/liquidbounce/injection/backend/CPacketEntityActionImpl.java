package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.minecraft.network.play.client.CPacketEntityAction;
import org.jetbrains.annotations.NotNull;

public final class CPacketEntityActionImpl<T extends CPacketEntityAction> extends PacketImpl<T>
        implements ICPacketEntityAction {
    public CPacketEntityActionImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
