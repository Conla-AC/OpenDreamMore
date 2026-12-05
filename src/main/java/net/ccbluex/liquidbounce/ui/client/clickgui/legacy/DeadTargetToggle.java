package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;

class DeadTargetToggle extends ClickGuiElementBase {
    final TargetFilterPanel the;

    DeadTargetToggle(TargetFilterPanel party$2, String text) {
        super(text);
        this.the = party$2;
    }

    @Override
    public void the(String text) {
        int rgb;

        if (!EntityTargetingUtils.a) {
            rgb = Integer.MAX_VALUE;
        } else {
            rgb = ClickGUI.the().getRGB();
        }
        int intValue = rgb;

        ((ClickGuiElementBase) this).and = intValue;
        super.the(text);
    }

    @Override
    public String the() {
        int rgb;

        ((ClickGuiElementBase) this).be = "Dead";
        if (EntityTargetingUtils.a) {
            rgb = ClickGUI.the().getRGB();
        } else {
            rgb = Integer.MAX_VALUE;
        }
        int intValue = rgb;

        ((ClickGuiElementBase) this).and = intValue;
        return super.the();
    }

    @Override
    public void the(int intValue, int intValue2, int intValue3) {
        int rgb;

        if (intValue3 != 0) {
            return;
        }

        if (!((ClickGuiElementBase) this).the(intValue, intValue2)) {
            return;
        }

        if (!((ClickGuiElement) this).to()) {
            return;
        }

        EntityTargetingUtils.a = !EntityTargetingUtils.a;

        ((ClickGuiElementBase) this).be = "Dead";
        if (!EntityTargetingUtils.a) {
            rgb = Integer.MAX_VALUE;
        } else {
            rgb = ClickGUI.the().getRGB();
        }
        int intValue4 = rgb;

        ((ClickGuiElementBase) this).and = intValue4;
        MinecraftInstance.mc.getSoundHandler().playSound("gui.button.press", 1.0f);
    }
}
