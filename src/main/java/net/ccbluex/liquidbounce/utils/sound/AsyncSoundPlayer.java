package net.ccbluex.liquidbounce.utils.sound;

import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class AsyncSoundPlayer {
    private final File the;

    public final void the() {
        new Thread(new AsyncSoundPlaybackTask(this)).start();
    }

    public final void be() {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(this.the);
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
            return;
        } catch (Exception exception) {
            System.out.println((Object) "Error with playing sound.");
            ((Throwable) exception).printStackTrace();
        }
    }

    public AsyncSoundPlayer(@NotNull File file) {
        Intrinsics.checkParameterIsNotNull(file, "");
        this.the = file;
    }
}
