package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketWindowItems;
import net.minecraft.network.play.server.SPacketWindowItems;
import org.jetbrains.annotations.NotNull;

public final class SPacketWindowItemsImpl<T extends SPacketWindowItems> extends PacketImpl<T>
        implements ISPacketWindowItems {
    @Override
    public int getWindowId() {
        return ((SPacketWindowItems) this.getWrapped()).func_148911_c();
    }

    public SPacketWindowItemsImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
