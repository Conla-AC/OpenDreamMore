package net.ccbluex.liquidbounce.injection.backend;

import com.mojang.authlib.GameProfile;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NetworkPlayerInfoImpl implements INetworkPlayerInfo {
    @NotNull private final NetworkPlayerInfo wrapped;

    @Override
    @NotNull
    public IResourceLocation getLocationSkin() {
        ResourceLocation resourceLocation = this.wrapped.func_178837_g();
        Intrinsics.checkExpressionValueIsNotNull(resourceLocation, "");

        return new ResourceLocationImpl(resourceLocation);
    }

    @Override
    public int getResponseTime() {
        return this.wrapped.func_178853_c();
    }

    @Override
    @NotNull
    public GameProfile getGameProfile() {
        GameProfile gameProfile = this.wrapped.func_178845_a();
        Intrinsics.checkExpressionValueIsNotNull(gameProfile, "");
        return gameProfile;
    }

    @Override
    @Nullable
    public ITeam getPlayerTeam() {
        ITeam iTeam;
        ScorePlayerTeam scorePlayerTeam = this.wrapped.func_178850_i();
        if (scorePlayerTeam != null) {
            Team $this$wrap$iv = scorePlayerTeam;

            iTeam = new TeamImpl($this$wrap$iv);
        } else {
            iTeam = null;
        }
        return iTeam;
    }

    @Override
    @Nullable
    public IIChatComponent getDisplayName() {
        IIChatComponent iIChatComponent;
        ITextComponent iTextComponent = this.wrapped.func_178854_k();
        if (iTextComponent != null) {
            iIChatComponent = new IChatComponentImpl(iTextComponent);
        } else {
            iIChatComponent = null;
        }
        return iIChatComponent;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof NetworkPlayerInfoImpl && Intrinsics.areEqual(((NetworkPlayerInfoImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final NetworkPlayerInfo getWrapped() {
        return this.wrapped;
    }

    public NetworkPlayerInfoImpl(@NotNull NetworkPlayerInfo wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
