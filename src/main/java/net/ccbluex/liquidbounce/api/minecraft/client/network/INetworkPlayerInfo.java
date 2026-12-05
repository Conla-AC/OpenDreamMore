package net.ccbluex.liquidbounce.api.minecraft.client.network;

import com.mojang.authlib.GameProfile;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface INetworkPlayerInfo {
    @NotNull
    public IResourceLocation getLocationSkin();

    public int getResponseTime();

    @NotNull
    public GameProfile getGameProfile();

    @Nullable
    public ITeam getPlayerTeam();

    @Nullable
    public IIChatComponent getDisplayName();
}
