package net.ccbluex.liquidbounce.utils.player;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import org.jetbrains.annotations.NotNull;

public final class PlayerInfoUtils extends Throwable {
    public static Throwable o;

    @NotNull
    public static final String the(@NotNull INetworkPlayerInfo iNetworkPlayerInfo) {
        Intrinsics.checkParameterIsNotNull(iNetworkPlayerInfo, "");
        if (iNetworkPlayerInfo.getDisplayName() != null) {
            IIChatComponent iIChatComponent = iNetworkPlayerInfo.getDisplayName();
            if (iIChatComponent != null) return iIChatComponent.getFormattedText();
            Intrinsics.throwNpe();
            return iIChatComponent.getFormattedText();
        }
        ITeam iTeam = iNetworkPlayerInfo.getPlayerTeam();

        String name = iNetworkPlayerInfo.getGameProfile().getName();
        Object value = iTeam;
        if (value != null) {
            Intrinsics.checkExpressionValueIsNotNull(name, "");
            if ((value = ((ITeam) value).formatString(name)) != null) {
                return (String) value;
            }
        }

        value = name;
        Intrinsics.checkExpressionValueIsNotNull(name, "");
        return (String) value;
    }

    public static Throwable a(Throwable throwable) {
        if (o != null) {
            Throwable throwable2;
            o = throwable2 = throwable;
        }
        return throwable;
    }
}
