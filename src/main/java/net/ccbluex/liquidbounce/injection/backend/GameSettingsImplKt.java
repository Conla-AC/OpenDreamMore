package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.settings.IGameSettings;
import net.minecraft.client.settings.GameSettings;
import org.jetbrains.annotations.NotNull;

public final class GameSettingsImplKt {
    @NotNull
    public static final GameSettings unwrap(@NotNull IGameSettings $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((GameSettingsImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IGameSettings wrap(@NotNull GameSettings $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new GameSettingsImpl($this$wrap);
    }
}
