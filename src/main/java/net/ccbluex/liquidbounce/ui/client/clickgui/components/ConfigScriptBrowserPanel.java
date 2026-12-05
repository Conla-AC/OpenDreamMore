package net.ccbluex.liquidbounce.ui.client.clickgui.components;

import java.awt.Color;
import java.util.HashMap;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.render.ColorRenderMathUtils;
import net.ccbluex.liquidbounce.render.RenderUtils;
import net.ccbluex.liquidbounce.ui.animation.Animation;
import net.ccbluex.liquidbounce.ui.animation.AnimationDirection;
import net.ccbluex.liquidbounce.ui.animation.QuadraticEaseOut;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiBounds;
import net.ccbluex.liquidbounce.ui.font.managed.families.sf_bold.SfBoldFont26;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.utils.time.ElapsedTimerWithReset;
import net.minecraft.client.gui.ScaledResolution;

public class ConfigScriptBrowserPanel extends GuiPanelBase {
    private final String[] in;
    public boolean of;
    public Animation a;
    private Animation to;
    private Animation have;
    private Animation it;
    private HashMap<String, Animation[]> I;
    private ClickGuiBounds that;
    private String recoveredField_af3305d97b96;
    private ElapsedTimerWithReset you;

    public ConfigScriptBrowserPanel() {
        this.in = new String[] {"Scripts", "Configs"};
        this.I = new HashMap();
        this.recoveredField_af3305d97b96 = "Configs";
    }

    @Override
    public void the() {
        this.of = false;

        this.you = new ElapsedTimerWithReset();

        ((GuiPanelBase) this).be = 550.0F;

        ((GuiPanelBase) this).and = 350.0F;

        ScaledResolution scaledResolution = new ScaledResolution(((GuiPanelBase) this).the);

        this.that = new ClickGuiBounds(scaledResolution.func_78326_a() - 30, (float) scaledResolution.func_78328_b() / 2.0f - ((GuiPanelBase) this).and / 2.0f);

        this.have = new QuadraticEaseOut(500, 1.0);

        AnimationDirection experience2 = AnimationDirection.BACKWARDS;

        this.have.be(experience2);

        this.a = new QuadraticEaseOut(325, 1.0);

        AnimationDirection experience3 = AnimationDirection.BACKWARDS;

        this.a.be(experience3);

        this.I = new HashMap();

        String[] stringArray = this.in;
        int length = stringArray.length;
        int index = 0;
        while (true) {
            if (index >= length) {
                this.it = new QuadraticEaseOut(250, 1.0);

                AnimationDirection experience4 = AnimationDirection.BACKWARDS;

                this.it.be(experience4);

                this.to = new QuadraticEaseOut(250, 1.0);

                AnimationDirection experience5 = AnimationDirection.BACKWARDS;

                this.to.be(experience5);
                return;
            }
            String text = stringArray[index];

            Animation[] someoneArray = new Animation[] { new QuadraticEaseOut(250, 1.0), new QuadraticEaseOut(250, 1.0) };

            this.I.put(text, someoneArray);
            index++;
        }
    }

    @Override
    public void keyTyped(char character, int intValue) {
        String recoveredField_af3305d97b96 = this.recoveredField_af3305d97b96;
        byte byteValue = -1;
        int intValue2 = recoveredField_af3305d97b96.hashCode();

        switch (intValue2) {
            case -1679196847:
                if (recoveredField_af3305d97b96.equals("Configs")) {}

                break;
            case -703799064:
                if (!recoveredField_af3305d97b96.equals("Scripts")) {
                    break;
                } else {
                    byteValue = 1;
                }
            default:
                int intValue3 = 1822297717;
                String text = "28";
                switch (byteValue ^ -2091917862) {
                    case -2091917862:
                    case -2091917861:
                }
        }
    }

    @Override
    public void render(int intValue, int intValue2, float floatValue, int intValue3) {
        byte byteValue;
        float floatValue2;
        byte byteValue2;
        AnimationDirection experience2;

        byteValue2 = 45;
        floatValue2 = 2.0F;
        byteValue = -1;
        AnimationDirection experience22 = !this.of ? AnimationDirection.BACKWARDS : AnimationDirection.FORWARDS;
        this.a.be(experience22);
        if (!RenderUtils.the(this.that.the(), this.that.be(), this.be, this.and, intValue, intValue2)) {
            experience2 = AnimationDirection.BACKWARDS;
        } else {
            experience2 = AnimationDirection.FORWARDS;
        }

        ScaledResolution scaledResolution;
        boolean flag;

        AnimationDirection experience23 = experience2;
        this.to.be(experience23);
        scaledResolution = new ScaledResolution(this.the);
        if (!(!this.of
                && (!this.you.the(6000L)
                        || !this.to.of()
                        || this.to.of() && this.to.in().equals(AnimationDirection.FORWARDS)))) {
            flag = false;
        } else {

            flag = true;
        }

        AnimationDirection experience24 = flag ? AnimationDirection.FORWARDS : AnimationDirection.BACKWARDS;

        this.have.be(experience24);

        if (this.have.of()
                && this.have.in().equals(AnimationDirection.FORWARDS)
                && this.have.of()) {}

        if (!this.a.of()) {
            ClickGuiBounds that = this.that;
            float floatValue3 = scaledResolution.func_78326_a() - 30;
            float floatValue4;
            if (!this.of) {
                floatValue4 = this.that.the();
            } else {
                floatValue4 = scaledResolution.func_78326_a() / floatValue2 - this.be / floatValue2;
            }

            that.the(ColorRenderMathUtils.the(floatValue3, floatValue4, (double)((float) this.a.have())));
            ClickGuiBounds that2 = this.that;
            float floatValue5 = scaledResolution.func_78328_b() / floatValue2 - this.and / floatValue2;

            floatValue4 = this.that.be();

            that2.be(ColorRenderMathUtils.the(floatValue5, floatValue4, (double)((float) this.a.have())));
        }

        if (this.that.the() + this.be > scaledResolution.func_78326_a()
                && this.of
                && this.a.of()
                && this.a.in().equals(AnimationDirection.FORWARDS)) {
            flag = true;
        } else {
            flag = false;
        }

        AnimationDirection experience25 = !flag ? AnimationDirection.BACKWARDS : AnimationDirection.FORWARDS;

        this.it.be(experience25);

        double doubleValue = (float) (185.0D + 30.0D * this.to.have() + 70.0D * this.a.have());

        float floatValue6 = (float) Math.min(doubleValue - 70.0D * this.it.have(), 255.0D);
        float floatValue7 = intValue3;

        floatValue6 *= floatValue7 / 255.0F;

        Color color = new Color(30, 30, 30, (int) floatValue6);
        if (this.of) {
            this.that.the(intValue, intValue2);
        }

        float floatValue8 = this.that.the();

        float floatValue9 = this.that.be();
        ShapeRenderer.the(floatValue8, floatValue9, this.be, this.and, 9.0F, color);
        if (this.of) {
            float floatValue10 = intValue3;

            int intValue4 = RenderUtils.the(byteValue, floatValue10 / 255.0F);
            int intValue5 = 0;

            for (String charSequence : this.in) {
                float floatValue11;
                float floatValue12;
                Animation animation;
                Animation animation2;

                floatValue11 = floatValue8 + this.be / floatValue2 - 50.0F + intValue5;
                floatValue12 = floatValue9 + 15.0F;
                boolean flag2 = RenderUtils.the(floatValue11 - 30.0F, floatValue12 - 5.0F, 60.0F, (float)(SfBoldFont26.RENDERER.be() + 10), intValue, intValue2);
                animation = this.I.get(charSequence)[0];
                animation2 = this.I.get(charSequence)[1];
                if (!flag2) {
                    experience2 = AnimationDirection.BACKWARDS;
                } else {
                    experience2 = AnimationDirection.FORWARDS;
                }

                animation.be(experience2);

                animation2.be(!this.recoveredField_af3305d97b96.equals(charSequence) ? AnimationDirection.BACKWARDS : AnimationDirection.FORWARDS);
                Class<ClickGUI> type = ClickGUI.class;

                ClickGUI clickGUI = (ClickGUI) LiquidBounce.moduleManager.requireModule(type);
                Color color2 = ClickGUI.the();
                Color color3 = new Color(byteValue2, byteValue2, byteValue2, intValue3);

                Color color4 = RenderUtils.the(color3, RenderUtils.and(color3, 0.8F), (float) animation.have());
                float floatValue13 = intValue3;

                Color color5 = RenderUtils.the(color4, RenderUtils.be(color2, floatValue13 / 255.0F), (float) animation2.have());

                float floatValue14 = floatValue11 - 30.0F;
                float floatValue15 = floatValue12 - 5.0F;

                float floatValue16 = SfBoldFont26.RENDERER.be() + 10;

                ShapeRenderer.the(floatValue14, floatValue15, 60.0F, floatValue16, 6.0F, color5);
                RenderUtils.the();

                SfBoldFont26.RENDERER.be(charSequence, floatValue11, floatValue9 + 15.0F, intValue4);
                intValue5 += 100;
            }

            double doubleValue2 = floatValue8 + 20.0F;

            double doubleValue3 = floatValue9 + 50.0F;

            double doubleValue4 = this.be - 40.0F;

            RenderUtils.the(doubleValue2, doubleValue3, doubleValue4, 1.0, new Color(byteValue2, byteValue2, byteValue2, intValue3).getRGB());
            if (this.recoveredField_af3305d97b96.equals("Scripts")) {}

            RenderUtils.the(0.0F);
            double doubleValue5 = floatValue8 + 20.0F;
            double doubleValue6 = floatValue9 + 51.0F;

            double doubleValue7 = this.be - 40.0F;

            float floatValue17 = intValue3;

            RenderUtils.the(doubleValue5, doubleValue6, doubleValue7, 8.0D, new Color(0, 0, 0, (int)(60.0F * (floatValue17 / 255.0F))).getRGB(), new Color(0, 0, 0, 0).getRGB());
            Class<HUD> type2 = HUD.class;

            HUD hud = (HUD) LiquidBounce.moduleManager.requireModule(type2);
            RenderUtils.the(0.0F);
            double doubleValue8 = scaledResolution.func_78326_a() - 40;

            double doubleValue9 = scaledResolution.func_78328_b();

            RenderUtils.and(
                    doubleValue8,
                    0.0,
                    40.0D,
                    doubleValue9,
                    RenderUtils.the(ClickGUI.the().getRGB(), 0.0F),
                    RenderUtils.the(ClickGUI.the().getRGB(), (float) (0.4D * this.it.have())));
            RenderUtils.the(1.0F);
        }
    }

    @Override
    public void mouseClicked(int intValue, int intValue2, int intValue3) {
        float floatValue = this.that.the();

        if (RenderUtils.the(floatValue, this.that.be(), this.be, this.and, intValue, intValue2)
                && intValue3 == 0
                && !this.of) {
            this.of = true;
        } else {
            if (this.of) {
                boolean flag;

                floatValue = this.that.the();
                float floatValue2 = this.that.be();
                if (!RenderUtils.the(floatValue, floatValue2, this.be, 50.0F, intValue, intValue2)) {
                    floatValue = this.that.the();
                    floatValue2 = this.that.be();
                    if (!RenderUtils.the(floatValue, floatValue2, 20.0F, this.and, intValue, intValue2)) {
                        flag = false;

                    } else {
                        flag = true;
                    }
                } else {
                    flag = true;
                }

                boolean flag2 = flag;

                this.that.the(intValue, intValue2, intValue3, flag2);

                float floatValue3 = this.that.the();

                float floatValue4 = this.that.be();
                byte byteValue = 0;
                String[] strings = this.in;
                int length = strings.length;
                int index = 0;

                for (; (index < length); index++) {
                    String text = strings[index];
                    floatValue = floatValue3 + this.be / 2.0F;

                    float floatValue5 = floatValue - 50.0F + byteValue;

                    float floatValue6 = floatValue4 + 15.0F;
                    floatValue = floatValue5 - 30.0F;

                    if (RenderUtils.the(floatValue, floatValue6 - 5.0F, 60.0F, (float)(SfBoldFont26.RENDERER.be() + 10), intValue, intValue2)) {
                        this.recoveredField_af3305d97b96 = text;
                        return;
                    }

                    byteValue += 100;
                }

                if (this.recoveredField_af3305d97b96.equals("Configs")) {}
            }
        }
    }

    @Override
    public void mouseReleased(int intValue, int intValue2, int intValue3) {
        if (!this.of) {
            return;
        }

        this.that.the(intValue3);

        ScaledResolution scaledResolution = new ScaledResolution(((GuiPanelBase) this).the);

        if (this.that.the() + ((GuiPanelBase) this).be > (float) scaledResolution.func_78326_a()
                && this.a.of()) {
            this.of = false;
        }

        if (this.recoveredField_af3305d97b96.equals("Configs")) return;
    }
}
