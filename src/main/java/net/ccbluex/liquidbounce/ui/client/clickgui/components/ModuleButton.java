package net.ccbluex.liquidbounce.ui.client.clickgui.components;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategoryFilter;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.render.RenderUtils;
import net.ccbluex.liquidbounce.ui.animation.Animation;
import net.ccbluex.liquidbounce.ui.animation.AnimationDirection;
import net.ccbluex.liquidbounce.ui.animation.QuadraticEaseInOutValue;
import net.ccbluex.liquidbounce.ui.animation.QuadraticEaseOut;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ModuleValuePanel;
import net.ccbluex.liquidbounce.ui.font.managed.FontManagerFactory;
import net.ccbluex.liquidbounce.ui.font.managed.families.sf.SfFont20;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class ModuleButton extends AbstractGuiInput {
    public final FontManagerFactory be;
    public final Module and;
    private final ModuleValuePanel he;
    private final Animation with;
    private final Animation on;
    private final Animation recoveredField_35f97215838e;
    public Animation of;
    public Animation a;
    public float in;
    public float to;
    public float have;
    public float it;
    public float I;
    public int that;
    int recoveredField_57cba4af5234;
    int you;
    private double say;

    public ModuleButton(Module module) {
        this.be = FontManagerFactory.the();
        this.with = new QuadraticEaseInOutValue(300, 1.0, AnimationDirection.BACKWARDS);
        this.on = new QuadraticEaseInOutValue(250, 1.0, AnimationDirection.BACKWARDS);
        this.recoveredField_35f97215838e = new QuadraticEaseOut(250, 1.0, AnimationDirection.BACKWARDS);
        this.and = module;
        this.he = new ModuleValuePanel(module);
    }

    @Override
    public void the() {
        AnimationDirection experience2 = !this.and.getState() ? AnimationDirection.BACKWARDS : AnimationDirection.FORWARDS;

        this.with.be(experience2);
    }

    @Override
    public void the(char c, int intValue) {
        if (this.and.getExpanded()) {
            ((AbstractGuiInput) this.he).the(c, intValue);
        }
    }

    @Override
    public void the(int intValue, int intValue2) {
        Color color;
        float floatValue;

        Class<HUD> type = HUD.class;
        HUD hud = (HUD) LiquidBounce.moduleManager.requireModule(type);
        Color color2 = new Color(43, 45, 50, this.that);
        Color color3 = new Color(255, 255, 255, this.that);
        Color color4 = new Color(ClickGUI.be());
        float that = this.that;
        int rgb;

        color = RenderUtils.be(color4, that / 255.0F);
        float that2 = this.that;
        floatValue = that2 / 255.0F;
        AnimationDirection experience2 = !RenderUtils.the(this.in, this.to, this.have, this.it, intValue, intValue2) ? AnimationDirection.BACKWARDS : AnimationDirection.FORWARDS;
        this.recoveredField_35f97215838e.be(experience2);
        double doubleValue = this.in;
        double doubleValue2 = this.to;
        double have = this.have;
        double doubleValue3 = this.it;
        int rgb2 = color2.getRGB();
        rgb = RenderUtils.and(color2, 0.8F).getRGB();
        RenderUtils.the(doubleValue, doubleValue2, have, doubleValue3, RenderUtils.the(rgb2, rgb, (float) this.recoveredField_35f97215838e.have()));
        double doubleValue4 = this.in;
        double doubleValue5 = this.to;
        double have2 = this.have;
        double doubleValue6 = this.it;
        RenderUtils.the(doubleValue4, doubleValue5, have2, doubleValue6, RenderUtils.be(color, (float) this.with.have()).getRGB());
        SfFont20.RENDERER.the(this.and.getSpacedName(), this.in + 5.0F, this.to + SfFont20.RENDERER.the(this.it), color3.getRGB());
        if (Keyboard.isKeyDown(15) && this.and.getKeyBind() != 0) {
            String keyName = Keyboard.getKeyName(this.and.getKeyBind());

            SfFont20.RENDERER.the(keyName, this.in + this.have - SfFont20.RENDERER.the(keyName) - 5.0F, this.to + SfFont20.RENDERER.the(this.it), color3.getRGB());
        } else {
            this.on.be(!this.and.getExpanded() ? AnimationDirection.BACKWARDS : AnimationDirection.FORWARDS);
            RenderUtils.the(0.0F);
            RenderUtils.the();
            that2 = this.in + this.have;
            RenderUtils.the(that2 - (6.0F + 5.0F), this.to + this.it / 2.0F - 2.0F, 6.0F, this.on, color3.getRGB());
        }

        double doubleValue7;

        Color color5 = new Color(32, 32, 32, this.that);
        ModuleValuePanel moduleValuePanel = this.he;
        Animation animation = this.of;
        doubleValue7 = moduleValuePanel.recoveredField_b1d627ac1f3b * animation.have();
        if (!(!this.and.getExpanded() && this.of.of())) {
            RenderUtils.the(this.in, this.to + this.it, this.have, doubleValue7 * this.it, color5.getRGB());
            RenderUtils.the(this.in, this.to, this.have, (float)(this.it + doubleValue7 * this.it), intValue, intValue2);
            if ((Boolean) ClickGUI.to.get()) {
                RenderUtils.the();

                float floatValue2 = (float)(Double.longBitsToDouble(-23418718062326580L >>> 6978) * this.with.have()) * floatValue;
                double doubleValue8 = this.in;
                double doubleValue9 = this.to + this.it;
                double have3 = this.have;
                double doubleValue10 = (float) (doubleValue7 * this.it);

                RenderUtils.the(doubleValue8, doubleValue9, have3, doubleValue10, RenderUtils.be(color, floatValue2).getRGB());
            }
            float floatValue3 = this.in;
            ModuleValuePanel moduleValuePanel2 = this.he;
            moduleValuePanel2.in = floatValue3;
            float floatValue4 = this.to + this.it;
            ModuleValuePanel moduleValuePanel3 = this.he;
            moduleValuePanel3.to = floatValue4;
            float have4 = this.have;
            ModuleValuePanel moduleValuePanel4 = this.he;
            moduleValuePanel4.have = have4;
            float floatValue5 = this.it;
            ModuleValuePanel moduleValuePanel5 = this.he;
            moduleValuePanel5.it = floatValue5;
            float floatValue6 = this.I;
            ModuleValuePanel moduleValuePanel6 = this.he;
            moduleValuePanel6.I = floatValue6;
            int that3 = this.that;
            ModuleValuePanel moduleValuePanel7 = this.he;
            moduleValuePanel7.that = that3;
            Animation animation2 = this.of;
            ModuleValuePanel moduleValuePanel8 = this.he;
            moduleValuePanel8.and = animation2;

            if (this.of.of()) {
                this.he.the(intValue, intValue2);
                double doubleValue11 = this.in;
                double doubleValue12 = this.to + this.it;
                double have5 = this.have;
                double doubleValue13 = 6.0D;

                RenderUtils.the(doubleValue11, doubleValue12, have5, doubleValue13, new Color(0, 0, 0, 60).getRGB(), new Color(0, 0, 0, 0).getRGB());
                double doubleValue14 = this.in;

                doubleValue12 = this.to + 11.0F + doubleValue7 * this.it;
                have5 = this.have;
                doubleValue13 = 6.0D;

                RenderUtils.the(doubleValue14, doubleValue12, have5, doubleValue13, new Color(0, 0, 0, 0).getRGB(), new Color(0, 0, 0, 60).getRGB());
            } else {

                GL11.glEnable(3089);
                RenderUtils.the((double) this.in, (double)(this.to + this.it), (double) this.have, doubleValue7 * this.it);
                this.he.the(intValue, intValue2);
                double doubleValue15 = this.in;
                double doubleValue16 = this.to + this.it;
                double have6 = this.have;
                double doubleValue17 = 6.0D;
                RenderUtils.the(doubleValue15, doubleValue16, have6, doubleValue17, new Color(0, 0, 0, 60).getRGB(), new Color(0, 0, 0, 0).getRGB());
                double doubleValue18 = this.in;
                double doubleValue19 = this.to + 11.0F + doubleValue7 * this.it;
                have6 = this.have;
                doubleValue17 = 6.0D;
                RenderUtils.the(doubleValue18, doubleValue19, have6, doubleValue17, new Color(0, 0, 0, 0).getRGB(), new Color(0, 0, 0, 60).getRGB());
                GL11.glDisable(3089);
            }
        }

        this.say = doubleValue7;
    }

    @Override
    public void the(int intValue, int intValue2, int intValue3) {
        float floatValue = this.I;

        if (this.the(this.to, floatValue)
                && RenderUtils.the(this.in, this.to, this.have, this.it, intValue, intValue2)) {
            switch (intValue3) {
                case 0:
                    this.recoveredField_57cba4af5234 = intValue;
                    this.you = intValue2;
                    Animation with = this.with;
                    Module module = this.and;
                    AnimationDirection experience2 = module.getState() ? AnimationDirection.BACKWARDS : AnimationDirection.FORWARDS;
                    Animation animation = with;
                    animation.be(experience2);
                    Module module2 = this.and;
                    module2.toggle();
                    break;
                case 1:
                    Module module3;
                    Module module4 = module3 = this.and;
                    boolean expanded = !module3.getExpanded();
                    Module module5 = module4;
                    module5.setExpanded(expanded);
            }
        }

        if (this.and.getExpanded()) {
            this.he.the(intValue, intValue2, intValue3);
        }
    }

    @Override
    public void be(int intValue, int intValue2, int intValue3) {
        if (this.and.getExpanded()) {
            ((AbstractGuiInput) this.he).be(intValue, intValue2, intValue3);
        }
    }

    public double be() {
        return this.say;
    }

    public boolean the(float f, float floatValue) {
        if (!(f > floatValue)) return false;
        return f < floatValue + ModuleCategoryFilter.and + 17.0F;
    }
}
