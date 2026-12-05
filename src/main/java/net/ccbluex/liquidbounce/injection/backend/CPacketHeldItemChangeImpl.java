package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketHeldItemChange;
import net.minecraft.network.play.client.CPacketHeldItemChange;
import org.jetbrains.annotations.NotNull;

public final class CPacketHeldItemChangeImpl<T extends CPacketHeldItemChange> extends PacketImpl<T>
        implements ICPacketHeldItemChange {
    @Override
    public int getSlotId() {
        return ((CPacketHeldItemChange) this.getWrapped()).func_149614_c();
    }

    public CPacketHeldItemChangeImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
