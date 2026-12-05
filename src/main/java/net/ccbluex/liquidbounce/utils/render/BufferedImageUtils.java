package net.ccbluex.liquidbounce.utils.render;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura2AgeComparator;

public class BufferedImageUtils {
    public static Throwable dn;
    public static Throwable $n;
    public static Throwable Gn;

    public static ByteBuffer the(BufferedImage bufferedImage) {
        int width = bufferedImage.getWidth();

        int[] nArray = null;
        int height = bufferedImage.getHeight();

        int[] nArray2 = bufferedImage.getRGB(0, 0, bufferedImage.getWidth(), height, nArray, 0, width);
        ByteBuffer byteBuffer = ByteBuffer.allocateDirect(4 * nArray2.length);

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

    public static BufferedImage the(BufferedImage bufferedImage, int intValue, int intValue2) {
        BufferedImage bufferedImage2 = new BufferedImage(intValue, intValue2, 6);

        ImageObserver imageObserver = null;

        Image image2 = ((Image) bufferedImage).getScaledInstance(intValue, intValue2, 4);

        ((Image) bufferedImage2).getGraphics().drawImage(image2, 0, 0, imageObserver);
        return bufferedImage2;
    }

    public static Throwable tn(Throwable throwable) {
        if (KillAura2AgeComparator.en == null) {
            Throwable throwable2;
            PrimitiveRenderer.cn = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable Rn(Throwable throwable) {
        if (WorldEvent.Pn != null) {
            Throwable throwable2;
            $n = throwable2 = throwable;
        }
        return throwable;
    }
}
