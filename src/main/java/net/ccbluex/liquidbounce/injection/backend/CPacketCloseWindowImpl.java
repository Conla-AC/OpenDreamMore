package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketCloseWindow;
import net.minecraft.network.play.client.CPacketCloseWindow;
import org.jetbrains.annotations.NotNull;

public final class CPacketCloseWindowImpl<T extends CPacketCloseWindow> extends PacketImpl<T>
        implements ICPacketCloseWindow {
    public CPacketCloseWindowImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
