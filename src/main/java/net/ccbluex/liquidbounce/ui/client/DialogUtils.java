package net.ccbluex.liquidbounce.ui.client;

import java.awt.Window;
import javax.swing.JOptionPane;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAuraRotationComparator;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchorFactory;

public class DialogUtils {
    public static void the(String text, String text2) {
        ((Window) JOptionPane.getRootFrame()).setAlwaysOnTop(true);
        JOptionPane.showMessageDialog(null, text2, text, 2);
    }

    public static String the(String text) {
        ((Window) JOptionPane.getRootFrame()).setAlwaysOnTop(true);
        return JOptionPane.showInputDialog(text);
    }

    public static Throwable H(Throwable throwable) {
        if (KillAuraRotationComparator.E == null) {
            Throwable throwable2;
            KillAuraRotationComparator.E = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable sn(Throwable throwable) {
        if (HudAnchorFactory.Kn == null) {
            Throwable throwable2;
            HudAnchorFactory.Kn = throwable2 = throwable;
        }
        return throwable;
    }
}
