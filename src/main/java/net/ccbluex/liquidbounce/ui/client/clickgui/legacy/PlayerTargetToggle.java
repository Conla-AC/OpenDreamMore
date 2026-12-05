package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;

class PlayerTargetToggle extends ClickGuiElementBase {
    final TargetFilterPanel the;

    PlayerTargetToggle(TargetFilterPanel targetFilterPanel, String text) {
        super(text);
        this.the = targetFilterPanel;
    }

    @Override
    public void the(String text) {
        int rgb;

        if (EntityTargetingUtils.be) {
            rgb = ClickGUI.the().getRGB();
        } else {
            rgb = Integer.MAX_VALUE;
        }
        int intValue = rgb;

        ((ClickGuiElementBase) this).and = intValue;
        super.the(text);
    }

    @Override
    public String the() {
        int rgb;

        ((ClickGuiElementBase) this).be = "Players";
        if (!EntityTargetingUtils.be) {
            rgb = Integer.MAX_VALUE;
        } else {
            rgb = ClickGUI.the().getRGB();
        }
        int intValue = rgb;

        ((ClickGuiElementBase) this).and = intValue;
        return super.the();
    }

    @Override
    public void the(int intValue, int intValue2, int intValue3) {
        if (intValue3 == 0 && this.the(intValue, intValue2) && this.to()) {
            int rgb;

            EntityTargetingUtils.be = !EntityTargetingUtils.be;
            this.be = "Players";
            if (!EntityTargetingUtils.be && !EntityTargetingUtils.be) {

                rgb = Integer.MAX_VALUE;

                rgb = Integer.MAX_VALUE;
            } else {
                rgb = ClickGUI.the().getRGB();
            }

            this.and = rgb;
            MinecraftInstance.mc.getSoundHandler().playSound("gui.button.press", 1.0F);
        }
    }
}
