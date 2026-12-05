package net.ccbluex.liquidbounce.api.minecraft.network.play.client;

import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;

public interface ICPacketResourcePackStatus extends IPacket {
    public enum WAction {
        SUCCESSFULLY_LOADED,
        DECLINED,
        FAILED_DOWNLOAD,
        ACCEPTED
    }
}
