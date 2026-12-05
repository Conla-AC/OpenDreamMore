package net.ccbluex.liquidbounce.api.minecraft.network.login.server;

import org.jetbrains.annotations.NotNull;

public interface ISPacketEncryptionRequest {
    @NotNull
    public byte[] getVerifyToken();
}
