package net.ccbluex.liquidbounce.api.minecraft.network.play.client;

import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import org.jetbrains.annotations.NotNull;

public interface ICPacketPlayerTryToUseItem extends IPacket {
    @NotNull
    public WEnumHand getHand();
}
