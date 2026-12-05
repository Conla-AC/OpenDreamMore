package net.ccbluex.liquidbounce.injection.backend;

import java.awt.image.BufferedImage;
import net.ccbluex.liquidbounce.api.minecraft.client.render.WIImageBuffer;
import net.minecraft.client.renderer.IImageBuffer;

public final class ClassProviderImpl$createThreadDownloadImageData$1 implements IImageBuffer {
    final WIImageBuffer $imageBufferIn;

    public BufferedImage func_78432_a(BufferedImage image) {
        return this.$imageBufferIn.parseUserSkin(image);
    }

    public void func_152634_a() {
        this.$imageBufferIn.skinAvailable();
    }

    ClassProviderImpl$createThreadDownloadImageData$1(WIImageBuffer imageBufferIn) {
        this.$imageBufferIn = imageBufferIn;
    }
}
