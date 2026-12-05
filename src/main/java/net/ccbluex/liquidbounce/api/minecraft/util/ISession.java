package net.ccbluex.liquidbounce.api.minecraft.util;

import com.mojang.authlib.GameProfile;
import org.jetbrains.annotations.NotNull;

public interface ISession {
    @NotNull
    public GameProfile getProfile();

    @NotNull
    public String getUsername();

    @NotNull
    public String getPlayerId();

    @NotNull
    public String getSessionType();

    @NotNull
    public String getToken();
}
