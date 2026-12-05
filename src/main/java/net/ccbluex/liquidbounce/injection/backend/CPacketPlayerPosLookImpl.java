package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerPosLook;
import net.minecraft.network.play.client.CPacketPlayer;
import org.jetbrains.annotations.NotNull;

public final class CPacketPlayerPosLookImpl<T extends CPacketPlayer.PositionRotation>
        extends PacketImpl<T> implements ICPacketPlayerPosLook {
    public CPacketPlayerPosLookImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
