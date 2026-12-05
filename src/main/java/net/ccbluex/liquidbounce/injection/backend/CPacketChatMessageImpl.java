package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketChatMessage;
import net.minecraft.network.play.client.CPacketChatMessage;
import org.jetbrains.annotations.NotNull;

public final class CPacketChatMessageImpl<T extends CPacketChatMessage> extends PacketImpl<T>
        implements ICPacketChatMessage {
    @Override
    @NotNull
    public String getMessage() {
        String field_149440_a = ((CPacketChatMessage) this.getWrapped()).field_149440_a;
        Intrinsics.checkExpressionValueIsNotNull(field_149440_a, "");
        return field_149440_a;
    }

    @Override
    public void setMessage(@NotNull String value2) {
        Intrinsics.checkParameterIsNotNull(value2, "");
        ((CPacketChatMessage) this.getWrapped()).field_149440_a = value2;
    }

    public CPacketChatMessageImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
