package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.login.server.ISPacketEncryptionRequest;
import net.minecraft.network.login.server.SPacketEncryptionRequest;
import org.jetbrains.annotations.NotNull;

public final class SPacketEncryptionRequestImpl<T extends SPacketEncryptionRequest>
        extends PacketImpl<T> implements ISPacketEncryptionRequest {
    @Override
    @NotNull
    public byte[] getVerifyToken() {
        byte[] byArray = ((SPacketEncryptionRequest) this.getWrapped()).func_149607_e();
        Intrinsics.checkExpressionValueIsNotNull(byArray, "");
        return byArray;
    }

    public SPacketEncryptionRequestImpl(@NotNull T wrapped) {
        super(wrapped);
    }
}
