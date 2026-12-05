package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.IEnumConnectionState;
import net.ccbluex.liquidbounce.api.minecraft.network.handshake.client.ICPacketHandshake;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.handshake.client.C00Handshake;
import org.jetbrains.annotations.NotNull;

public final class CPacketHandshakeImpl<T extends C00Handshake> extends PacketImpl<T>
        implements ICPacketHandshake {
    @Override
    public int getPort() {
        return ((C00Handshake) this.getWrapped()).field_149599_c;
    }

    @Override
    @NotNull
    public String getIp() {
        String field_149598_b = ((C00Handshake) this.getWrapped()).field_149598_b;
        Intrinsics.checkExpressionValueIsNotNull(field_149598_b, "");
        return field_149598_b;
    }

    @Override
    public void setIp(@NotNull String value2) {
        Intrinsics.checkParameterIsNotNull(value2, "");
        ((C00Handshake) this.getWrapped()).field_149598_b = value2;
    }

    @Override
    @NotNull
    public IEnumConnectionState getRequestedState() {
        EnumConnectionState enumConnectionState = ((C00Handshake) this.getWrapped()).func_149594_c();
        Intrinsics.checkExpressionValueIsNotNull((Object) enumConnectionState, "");

        return new EnumConnectionStateImpl(enumConnectionState);
    }

    public CPacketHandshakeImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
