package net.ccbluex.liquidbounce.api.minecraft.network.play.client;

import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;

public interface ICPacketHeldItemChange extends IPacket {
    public int getSlotId();
}
