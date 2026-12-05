package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketCustomPayload;
import net.ccbluex.liquidbounce.api.network.IPacketBuffer;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.CPacketCustomPayload;
import org.jetbrains.annotations.NotNull;

public final class CPacketCustomPayloadImpl<T extends CPacketCustomPayload> extends PacketImpl<T>
        implements ICPacketCustomPayload {
    @Override
    @NotNull
    public IPacketBuffer getData() {
        PacketBuffer packetBuffer = ((CPacketCustomPayload) this.getWrapped()).field_149561_c;
        Intrinsics.checkExpressionValueIsNotNull(packetBuffer, "");

        return new PacketBufferImpl(packetBuffer);
    }

    @Override
    public void setData(@NotNull IPacketBuffer value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        CPacketCustomPayload wrapped = this.getWrapped();

        PacketBuffer wrapped2 = ((PacketBufferImpl) value).getWrapped();
        wrapped.field_149561_c = wrapped2;
    }

    @Override
    @NotNull
    public String getChannelName() {
        String text = ((CPacketCustomPayload) this.getWrapped()).func_149559_c();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    public CPacketCustomPayloadImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
