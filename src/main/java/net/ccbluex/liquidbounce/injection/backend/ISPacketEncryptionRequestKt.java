package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.login.server.ISPacketEncryptionRequest;
import net.minecraft.network.login.server.SPacketEncryptionRequest;
import org.jetbrains.annotations.NotNull;

public final class ISPacketEncryptionRequestKt {
    @NotNull
    public static final SPacketEncryptionRequest unwrap(
            @NotNull ISPacketEncryptionRequest $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (SPacketEncryptionRequest)((SPacketEncryptionRequestImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ISPacketEncryptionRequest wrap(
            @NotNull SPacketEncryptionRequest $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new SPacketEncryptionRequestImpl<SPacketEncryptionRequest>($this$wrap);
    }
}
