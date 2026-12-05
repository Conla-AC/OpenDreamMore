package net.ccbluex.liquidbounce.api.minecraft.network.play.server;

import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;

public interface ISPacketAnimation extends IPacket {
    public int getAnimationType();

    public int getEntityID();
}
