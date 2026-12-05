package net.ccbluex.liquidbounce.utils.client;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import javax.imageio.ImageIO;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchorFactory;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.ArraylistModuleWidthComparator;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.ImageCompanion;
import net.ccbluex.liquidbounce.utils.sound.AsyncSoundPlaybackTask;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value = Side.CLIENT)
public final class WindowIconBuffers {
    public static ByteBuffer[] the() {
        try {
            return new ByteBuffer[] {
                WindowIconBuffers.the(WindowIconBuffers.class.getResourceAsStream("/assets/minecraft/more/icon_16x16.png")),
                WindowIconBuffers.the(WindowIconBuffers.class.getResourceAsStream("/assets/minecraft/more/icon_32x32.png"))
            };
        } catch (IOException iOException) {
            ((Throwable) iOException).printStackTrace();
            return null;
        }
    }

    private static ByteBuffer the(InputStream inputStream) throws IOException {
        if (inputStream != null) {
            BufferedImage bufferedImage = ImageIO.read(inputStream);
            int width = bufferedImage.getWidth();

            int[] nArray = null;
            int height = bufferedImage.getHeight();

            int[] nArray2 = bufferedImage.getRGB(0, 0, bufferedImage.getWidth(), height, nArray, 0, width);
            ByteBuffer byteBuffer = ByteBuffer.allocate(4 * nArray2.length);

            int length = nArray2.length;
            int index = 0;
            while (true) {
                if (index >= length) {
                    ((Buffer) byteBuffer).flip();
                    return byteBuffer;
                }
                int intValue = nArray2[index];

                byteBuffer.putInt(intValue << 8 | intValue >> 24 & 0xFF);
                index++;
            }
        }
        return null;
    }

    public static Throwable Mn(Throwable throwable) {
        if (ArraylistModuleWidthComparator.rn != null) {
            Throwable throwable2;
            AsyncSoundPlaybackTask.In = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable Un(Throwable throwable) {
        if (HudAnchorFactory.Kn == null) {
            Throwable throwable2;
            HudAnchorFactory.Kn = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable Wn(Throwable throwable) {
        if (ImageCompanion.Tn == null) {
            Throwable throwable2;
            ImageCompanion.Tn = throwable2 = throwable;
        }
        return throwable;
    }
}
