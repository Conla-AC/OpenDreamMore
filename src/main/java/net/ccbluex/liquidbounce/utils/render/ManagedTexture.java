package net.ccbluex.liquidbounce.utils.render;

import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.texture.TextureUtil;
import org.lwjgl.opengl.GL11;

public class ManagedTexture {
    private final BufferedImage the;
    private boolean be;
    private int and;

    public ManagedTexture(BufferedImage bufferedImage) {
        this.and = -1;
        this.the = bufferedImage;
    }

    public int the() {
        if (this.be) {
            throw new IllegalStateException("Texture unloaded");
        }

        if (this.and == -1) {
            this.and = TextureUtil.func_110989_a(TextureUtil.func_110996_a(), this.the, true, true);
        }

        return this.and;
    }

    public void be() {
        if (!this.be) {
            GL11.glDeleteTextures(this.and);

            this.be = true;
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();

        this.be();
    }
}
