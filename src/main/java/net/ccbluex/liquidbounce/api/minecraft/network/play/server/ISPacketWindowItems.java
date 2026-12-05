package net.ccbluex.liquidbounce.api.minecraft.network.play.server;

import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;

public interface ISPacketWindowItems extends IPacket {
    public int getWindowId();
}
