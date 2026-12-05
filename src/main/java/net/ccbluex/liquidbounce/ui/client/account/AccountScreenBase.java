package net.ccbluex.liquidbounce.ui.client.account;

import java.awt.Color;
import net.ccbluex.liquidbounce.render.ShapeDrawUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;

@ProtectionMarkerOf
public class AccountScreenBase extends MinecraftInstance {
    public static int the() {
        return RenderUtilities.be();
    }

    public static int be() {
        return RenderUtilities.the();
    }

    public void and() {}

    public void the(int intValue, int intValue2) {}

    public void the(int intValue, int intValue2, int intValue3) {}

    public void the(char c, int intValue) {}

    public void be(int intValue, int intValue2, int intValue3) {}

    public void of() {
        Color color = new Color(255, 255, 255, 63);
        RenderUtilities.the(0, 0, AccountScreenBase.the(), AccountScreenBase.be(), color.getRGB());
        ShapeDrawUtils.the(0.0f, 0.0f, AccountScreenBase.the(), AccountScreenBase.be(), 30.0F);
    }

    public AccountScreenBase() {
        this.and();
    }
}
