package net.ccbluex.liquidbounce.api.minecraft.client.render;

import java.awt.image.BufferedImage;
import org.jetbrains.annotations.Nullable;

public interface WIImageBuffer {
    @Nullable
    public BufferedImage parseUserSkin(@Nullable BufferedImage bufferedImage);

    public void skinAvailable();
}
