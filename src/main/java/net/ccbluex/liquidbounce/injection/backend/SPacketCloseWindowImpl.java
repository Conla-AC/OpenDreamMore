package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ISPacketCloseWindow;
import net.minecraft.network.play.server.SPacketCloseWindow;
import org.jetbrains.annotations.NotNull;

public final class SPacketCloseWindowImpl<T extends SPacketCloseWindow> extends PacketImpl<T>
        implements ISPacketCloseWindow {
    @Override
    public int getWindowId() {
        return ((SPacketCloseWindow) this.getWrapped()).field_148896_a;
    }

    public SPacketCloseWindowImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
