package net.ccbluex.liquidbounce.injection.forge.mixins.splash;

import java.awt.Color;
import java.io.IOException;
import java.util.Iterator;
import javax.imageio.ImageIO;
import net.ccbluex.liquidbounce.ui.animation.AnimatedDoubleValue;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.easing.EasingCurve;
import net.minecraftforge.fml.client.SplashProgress;
import net.minecraftforge.fml.common.ProgressManager;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
        targets = {"net.minecraftforge.fml.client.SplashProgress$2"},
        remap = false)
public abstract class MixinSplashProgressRunnable {
    @Shadow(remap = false)
    protected abstract void setGL();

    @Shadow(remap = false)
    protected abstract void clearGL();

    @Inject(
            method = {"run()V"},
            at = {@At(value = "HEAD")},
            remap = false,
            cancellable = true)
    private void run(CallbackInfo callbackInfo) {
        int tex;
        callbackInfo.cancel();
        this.setGL();
        GL11.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glEnable(3553);
        try {
            tex = RenderUtilities.the(ImageIO.read(this.getClass().getResourceAsStream("/assets/minecraft/more/splash.png")));
        } catch (IOException e) {
            tex = 0;
        }
        GL11.glDisable(3553);
        AnimatedDoubleValue animatedValue = new AnimatedDoubleValue();
        animatedValue.the(EasingCurve.CIRC);
        animatedValue.the(600L);
        while (!SplashProgress.done) {
            GL11.glClear(16384);
            int width = Display.getWidth();
            int height = Display.getHeight();
            GL11.glViewport(0, 0, width, height);
            GL11.glMatrixMode(5889);
            GL11.glLoadIdentity();
            GL11.glOrtho(0.0, width, height, 0.0, -1.0, 1.0);
            GL11.glMatrixMode(5888);
            GL11.glLoadIdentity();
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            GL11.glEnable(3553);
            GL11.glBindTexture(3553, tex);
            GL11.glBegin(7);
            GL11.glTexCoord2f(0.0f, 0.0f);
            GL11.glVertex2f(0.0f, 0.0f);
            GL11.glTexCoord2f(1.0f, 0.0f);
            GL11.glVertex2f(width, 0.0f);
            GL11.glTexCoord2f(1.0f, 1.0f);
            GL11.glVertex2f(width, height);
            GL11.glTexCoord2f(0.0f, 1.0f);
            GL11.glVertex2f(0.0f, height);
            GL11.glEnd();
            GL11.glDisable(3553);
            float rectX = (float) width * 0.2f;
            float rectX2 = (float) width * 0.8f;
            float rectY = (float) height * 0.85f;
            float rectY2 = (float) height * 0.8f;
            float rectRadius = (float) height * 0.025f;
            float progress = (float) animatedValue.be(MixinSplashProgressRunnable.getProgress());
            if (progress != 1.0f) {
                GL11.glColor4f(0.0f, 0.0f, 0.0f, 0.3f);
                RenderUtilities.and(rectX, rectY, rectX2, rectY2, rectRadius, new Color(255, 255, 255, 40).getRGB());
            }
            if (progress != 0.0f) {
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                RenderUtilities.and(rectX, rectY, rectX + (float) width * 0.6f * progress, rectY2, rectRadius, new Color(255, 255, 255, 170).getRGB());
            }
            SplashProgress.mutex.acquireUninterruptibly();
            Display.update();
            SplashProgress.mutex.release();
            if (SplashProgress.pause) {
                this.clearGL();
                this.setGL();
            }
            Display.sync(60);
        }
        GL11.glDeleteTextures(tex);
        this.clearGL();
    }

    private static float getProgress() {
        float progress = 0.0f;
        Iterator<ProgressManager.ProgressBar> it2 = ProgressManager.barIterator();
        if (it2.hasNext()) {
            ProgressManager.ProgressBar bar = it2.next();
            progress = (float) bar.getStep() / (float) bar.getSteps();
        }
        return progress;
    }
}
