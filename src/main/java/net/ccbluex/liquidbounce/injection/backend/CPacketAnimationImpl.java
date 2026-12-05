package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketAnimation;
import net.minecraft.network.play.client.CPacketAnimation;
import org.jetbrains.annotations.NotNull;

public final class CPacketAnimationImpl<T extends CPacketAnimation> extends PacketImpl<T>
        implements ICPacketAnimation {
    public CPacketAnimationImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
