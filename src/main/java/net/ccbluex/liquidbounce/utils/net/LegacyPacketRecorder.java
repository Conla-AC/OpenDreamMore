package net.ccbluex.liquidbounce.utils.net;

import java.util.ArrayList;
import java.util.List;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.network.play.client.CPacketConfirmTransaction;
import net.minecraft.network.play.client.CPacketKeepAlive;
import org.jetbrains.annotations.NotNull;

public final class LegacyPacketRecorder extends MinecraftInstance {
    public static List<IPacket> the;

    public static void the(IPacket iPacket) {
        the.add(iPacket);
        MinecraftInstance.mc.getNetHandler().getNetworkManager().sendPacket(iPacket);
    }

    public static void the(@NotNull CPacketKeepAlive cPacketKeepAlive) {}

    public static void the(@NotNull CPacketConfirmTransaction cPacketConfirmTransaction) {}

    static {
        the = new ArrayList<IPacket>();
    }
}
