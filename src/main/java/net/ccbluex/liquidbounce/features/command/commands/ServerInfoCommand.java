package net.ccbluex.liquidbounce.features.command.commands;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IServerData;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.handshake.client.ICPacketHandshake;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

public final class ServerInfoCommand extends Command implements Listenable {
    private String the;
    private int be;

    @Override
    public void execute(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        if (MinecraftInstance.mc.getCurrentServerData() == null) {
            ((Command) this).chat("This command does not work in single player.");
            return;
        }
        IServerData iServerData = MinecraftInstance.mc.getCurrentServerData();
        if (iServerData != null) {
            ((Command) this).chat("Server infos:");

            String text = "§7Name: §8" + iServerData.getServerName();

            ((Command) this).chat(text);

            String text2 = "§7IP: §8" + this.the + ':' + this.be;

            ((Command) this).chat(text2);

            String text3 = "§7Players: §8" + iServerData.getPopulationInfo();

            ((Command) this).chat(text3);

            String text4 = "§7MOTD: §8" + iServerData.getServerMOTD();

            ((Command) this).chat(text4);

            String text5 = "§7ServerVersion: §8" + iServerData.getGameVersion();

            ((Command) this).chat(text5);

            String text6 = "§7ProtocolVersion: §8" + iServerData.getVersion();

            ((Command) this).chat(text6);

            String text7 = "§7Ping: §8" + iServerData.getPingToServer();

            ((Command) this).chat(text7);
            return;
        }
    }

    @EventTarget
    public final void the(@NotNull PacketEvent packetEvent) {
        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        IPacket iPacket = packetEvent.getPacket();
        if (!MinecraftInstance.classProvider.isCPacketHandshake(iPacket)) {
            return;
        }
        ICPacketHandshake iCPacketHandshake = iPacket.asCPacketHandshake();

        this.the = iCPacketHandshake.getIp();

        this.be = iCPacketHandshake.getPort();
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    public ServerInfoCommand() {
        super("serverinfo", new String[0]);
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Listenable listenable = this;

        he2.getEventManager().registerListener(listenable);
        this.the = "";
    }
}
