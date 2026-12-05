package net.ccbluex.liquidbounce.api.minecraft.network.play.client;

import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import org.jetbrains.annotations.NotNull;

public interface ICPacketUseEntity extends IPacket {
    @NotNull
    public WAction getAction();

    public enum WAction {
        INTERACT,
        ATTACK,
        INTERACT_AT
    }
}
