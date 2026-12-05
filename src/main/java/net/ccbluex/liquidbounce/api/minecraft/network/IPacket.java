package net.ccbluex.liquidbounce.api.minecraft.network;

import net.ccbluex.liquidbounce.api.minecraft.network.handshake.client.ICPacketHandshake;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketChatMessage;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketCustomPayload;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketHeldItemChange;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketUseEntity;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ISPacketCloseWindow;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketAnimation;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketChat;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketEntity;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketEntityVelocity;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketPosLook;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketResourcePackSend;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketTabComplete;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketWindowItems;
import org.jetbrains.annotations.NotNull;

public interface IPacket {
    @NotNull
    public ISPacketChat asSPacketChat();

    @NotNull
    public ISPacketAnimation asSPacketAnimation();

    @NotNull
    public ISPacketEntity asSPacketEntity();

    @NotNull
    public ICPacketPlayer asCPacketPlayer();

    @NotNull
    public ICPacketUseEntity asCPacketUseEntity();

    @NotNull
    public ISPacketEntityVelocity asSPacketEntityVelocity();

    @NotNull
    public ICPacketChatMessage asCPacketChatMessage();

    @NotNull
    public ISPacketCloseWindow asSPacketCloseWindow();

    @NotNull
    public ISPacketTabComplete asSPacketTabComplete();

    @NotNull
    public ISPacketPosLook asSPacketPosLook();

    @NotNull
    public ISPacketResourcePackSend asSPacketResourcePackSend();

    @NotNull
    public ICPacketHeldItemChange asCPacketHeldItemChange();

    @NotNull
    public ISPacketWindowItems asSPacketWindowItems();

    @NotNull
    public ICPacketCustomPayload asCPacketCustomPayload();

    @NotNull
    public ICPacketHandshake asCPacketHandshake();

    @NotNull
    public ICPacketPlayerDigging asCPacketPlayerDigging();
}
