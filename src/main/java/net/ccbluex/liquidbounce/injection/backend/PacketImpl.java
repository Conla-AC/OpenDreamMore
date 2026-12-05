package net.ccbluex.liquidbounce.injection.backend;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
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
import net.minecraft.network.Packet;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.play.client.CPacketChatMessage;
import net.minecraft.network.play.client.CPacketCustomPayload;
import net.minecraft.network.play.client.CPacketHeldItemChange;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.network.play.server.SPacketAnimation;
import net.minecraft.network.play.server.SPacketChat;
import net.minecraft.network.play.server.SPacketCloseWindow;
import net.minecraft.network.play.server.SPacketEntity;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import net.minecraft.network.play.server.SPacketResourcePackSend;
import net.minecraft.network.play.server.SPacketTabComplete;
import net.minecraft.network.play.server.SPacketWindowItems;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PacketImpl<T extends Packet<?>> implements IPacket {
    @NotNull private final T wrapped;

    @Override
    @NotNull
    public ISPacketChat asSPacketChat() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.server.SPacketChat");
        }
        return new SPacketChatImpl<SPacketChat>((SPacketChat) t);
    }

    @Override
    @NotNull
    public ISPacketAnimation asSPacketAnimation() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.server.SPacketAnimation");
        }
        return new SPacketAnimationImpl<SPacketAnimation>((SPacketAnimation) t);
    }

    @Override
    @NotNull
    public ISPacketEntity asSPacketEntity() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.server.SPacketEntity");
        }
        return new SPacketEntityImpl<SPacketEntity>((SPacketEntity) t);
    }

    @Override
    @NotNull
    public ICPacketPlayer asCPacketPlayer() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.client.CPacketPlayer");
        }
        return new CPacketPlayerImpl<CPacketPlayer>((CPacketPlayer) t);
    }

    @Override
    @NotNull
    public ICPacketUseEntity asCPacketUseEntity() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.client.CPacketUseEntity");
        }
        return new CPacketUseEntityImpl<CPacketUseEntity>((CPacketUseEntity) t);
    }

    @Override
    @NotNull
    public ISPacketEntityVelocity asSPacketEntityVelocity() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.server.SPacketEntityVelocity");
        }
        return new SPacketEntityVelocityImpl<SPacketEntityVelocity>((SPacketEntityVelocity) t);
    }

    @Override
    @NotNull
    public ICPacketChatMessage asCPacketChatMessage() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.client.CPacketChatMessage");
        }
        return new CPacketChatMessageImpl<CPacketChatMessage>((CPacketChatMessage) t);
    }

    @Override
    @NotNull
    public ISPacketCloseWindow asSPacketCloseWindow() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.server.SPacketCloseWindow");
        }
        return new SPacketCloseWindowImpl<SPacketCloseWindow>((SPacketCloseWindow) t);
    }

    @Override
    @NotNull
    public ISPacketTabComplete asSPacketTabComplete() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.server.SPacketTabComplete");
        }
        return new SPacketTabCompleteImpl<SPacketTabComplete>((SPacketTabComplete) t);
    }

    @Override
    @NotNull
    public ISPacketPosLook asSPacketPosLook() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.server.SPacketPlayerPosLook");
        }
        return new SPacketPosLookImpl<SPacketPlayerPosLook>((SPacketPlayerPosLook) t);
    }

    @Override
    @NotNull
    public ISPacketResourcePackSend asSPacketResourcePackSend() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.server.SPacketResourcePackSend");
        }
        return new SPacketResourcePackSendImpl<SPacketResourcePackSend>((SPacketResourcePackSend) t);
    }

    @Override
    @NotNull
    public ICPacketHeldItemChange asCPacketHeldItemChange() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.client.CPacketHeldItemChange");
        }
        return new CPacketHeldItemChangeImpl<CPacketHeldItemChange>((CPacketHeldItemChange) t);
    }

    @Override
    @NotNull
    public ISPacketWindowItems asSPacketWindowItems() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.server.SPacketWindowItems");
        }
        return new SPacketWindowItemsImpl<SPacketWindowItems>((SPacketWindowItems) t);
    }

    @Override
    @NotNull
    public ICPacketCustomPayload asCPacketCustomPayload() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.client.CPacketCustomPayload");
        }
        return new CPacketCustomPayloadImpl<CPacketCustomPayload>((CPacketCustomPayload) t);
    }

    @Override
    @NotNull
    public ICPacketHandshake asCPacketHandshake() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.handshake.client.C00Handshake");
        }
        return new CPacketHandshakeImpl<C00Handshake>((C00Handshake) t);
    }

    @Override
    @NotNull
    public ICPacketPlayerDigging asCPacketPlayerDigging() {
        T t = this.wrapped;
        if (t == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.minecraft.network.play.client.CPacketPlayerDigging");
        }
        return new CPacketPlayerDiggingImpl<CPacketPlayerDigging>((CPacketPlayerDigging) t);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof PacketImpl && Intrinsics.areEqual(((PacketImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final T getWrapped() {
        return this.wrapped;
    }

    public PacketImpl(@NotNull T wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
