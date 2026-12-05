package net.ccbluex.liquidbounce.ui.client;

import net.ccbluex.liquidbounce.ui.client.hud.editor.ParticleField;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value = Side.CLIENT)
public final class MouseParticleEffect {
    private static final ParticleField the;

    public static void the(int intValue, int intValue2) {
        the.the(intValue, intValue2);
    }

    static {
        the = new ParticleField(100);
    }
}
