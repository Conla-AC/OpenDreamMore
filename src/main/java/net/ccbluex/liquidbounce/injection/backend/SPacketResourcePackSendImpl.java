package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketResourcePackSend;
import net.minecraft.network.play.server.SPacketResourcePackSend;
import org.jetbrains.annotations.NotNull;

public final class SPacketResourcePackSendImpl<T extends SPacketResourcePackSend>
        extends PacketImpl<T> implements ISPacketResourcePackSend {
    @Override
    @NotNull
    public String getUrl() {
        String text = ((SPacketResourcePackSend) this.getWrapped()).func_179783_a();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    @NotNull
    public String getHash() {
        String text = ((SPacketResourcePackSend) this.getWrapped()).func_179784_b();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    public SPacketResourcePackSendImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
