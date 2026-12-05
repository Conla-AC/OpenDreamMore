package net.ccbluex.liquidbounce.ui.client.clickgui;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.file.configs.FileManager;
import net.ccbluex.liquidbounce.utils.io.ResourceFileIO;
import net.ccbluex.liquidbounce.utils.sound.AsyncSoundPlayer;
import org.jetbrains.annotations.NotNull;

public final class ClickGuiSoundEffects {
    @NotNull private AsyncSoundPlayer the;
    @NotNull private AsyncSoundPlayer be;
    @NotNull private AsyncSoundPlayer and;

    @NotNull
    public final AsyncSoundPlayer the() {
        return this.the;
    }

    public final void the(@NotNull AsyncSoundPlayer building2) {
        Intrinsics.checkParameterIsNotNull(building2, "");

        this.the = building2;
    }

    @NotNull
    public final AsyncSoundPlayer be() {
        return this.be;
    }

    public final void be(@NotNull AsyncSoundPlayer building2) {
        Intrinsics.checkParameterIsNotNull(building2, "");

        this.be = building2;
    }

    @NotNull
    public final AsyncSoundPlayer and() {
        return this.and;
    }

    public final void and(@NotNull AsyncSoundPlayer building2) {
        Intrinsics.checkParameterIsNotNull(building2, "");

        this.and = building2;
    }

    public ClickGuiSoundEffects() {
        File file;
        File file2;

        FileManager must2 = LiquidBounce.INSTANCE.to();
        File file3 = new File(must2.of, "on.wav");

        FileManager must3 = LiquidBounce.INSTANCE.to();
        File file4 = new File(must3.of, "off.wav");

        FileManager must4 = LiquidBounce.INSTANCE.to();
        File file5 = new File(must4.of, "ge.wav");

        if (!file3.exists()) {
            ResourceFileIO.the(file3, "assets/minecraft/more/enable.wav");
        }
        if (!(file2 = file4).exists()) {
            ResourceFileIO.the(file4, "assets/minecraft/more/disable.wav");
        }
        if (!(file = file5).exists()) {
            ResourceFileIO.the(file5, "assets/minecraft/more/ge.wav");
        }
        this.the = new AsyncSoundPlayer(file3);
        this.be = new AsyncSoundPlayer(file4);
        this.and = new AsyncSoundPlayer(file5);
    }
}
