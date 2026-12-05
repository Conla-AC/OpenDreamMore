package net.ccbluex.liquidbounce.api.minecraft;

import javax.crypto.SecretKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import org.jetbrains.annotations.NotNull;

public interface INetworkManager {
    public void sendPacket(@NotNull IPacket packet);

    public void enableEncryption(@NotNull SecretKey secretKey);

    public void sendPacket(@NotNull IPacket packet, @NotNull Function0<Unit> function0);
}
