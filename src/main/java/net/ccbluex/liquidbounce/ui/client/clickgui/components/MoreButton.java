package net.ccbluex.liquidbounce.ui.client.clickgui.components;

import java.awt.Color;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.minecraft.util.ResourceLocation;

@ProtectionMarkerOf
public class MoreButton extends TextButton {
    public MoreButton(int intValue, int intValue2, int intValue3, int intValue4) {
        super("", intValue, intValue2, intValue3, intValue4);
    }

    @Override
    public void the(int intValue, int intValue2) {
        Color color = new Color(168, 168, 168, 128);
        RenderUtilities.the(
                (float) ((TextButton) this).be,
                (float) ((TextButton) this).and,
                (float) (((TextButton) this).be + ((TextButton) this).of),
                (float) (((TextButton) this).and + ((TextButton) this).a),
                3.0F,
                color.getRGB());

        if (intValue >= ((TextButton) this).be
                && intValue <= ((TextButton) this).be + ((TextButton) this).of
                && intValue2 >= ((TextButton) this).and
                && intValue2 <= ((TextButton) this).and + ((TextButton) this).a) {
            Color color2 = new Color(0, 0, 0, 139);
            RenderUtilities.the(
                    (float) ((TextButton) this).be,
                    (float) ((TextButton) this).and,
                    (float) (((TextButton) this).be + ((TextButton) this).of),
                    (float) (((TextButton) this).and + ((TextButton) this).a),
                    3.0F,
                    color2.getRGB());
        }

        String text = "More".toLowerCase();

        StringBuilder textBuilder = new StringBuilder().append(text);
        RenderUtilities.drawTexture(
                ((TextButton) this).be,
                ((TextButton) this).and,
                ((TextButton) this).of,
                ((TextButton) this).a,
                new ResourceLocation(((Object) textBuilder.append("/image/reload.png")).toString()));
    }
}
