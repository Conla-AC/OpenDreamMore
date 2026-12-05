package net.ccbluex.liquidbounce.api.minecraft.network.play.server;

import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;

public interface ISPacketPosLook extends IPacket {
    public float getYaw();

    public void setYaw(float floatValue);

    public float getPitch();

    public void setPitch(float floatValue);
}
