package net.ccbluex.liquidbounce.ui.client.clickgui.components.values;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.ui.client.clickgui.ModuleSettingsPanel;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.RectBounds;
import net.ccbluex.liquidbounce.ui.font.AtlasFontRenderer;
import net.ccbluex.liquidbounce.ui.font.UiFontCatalog;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.TextValue;
import net.ccbluex.liquidbounce.value.Value;
import org.lwjgl.input.Keyboard;

public class TextValueComponent extends ValueComponent {
    public TextValue of;
    HUD a;
    private float in;
    private float to;
    private float have;

    public TextValueComponent(
            TextValue textValue,
            float f,
            float floatValue,
            int intValue,
            int intValue2,
            ModuleSettingsPanel guy2) {
        super(textValue, f, floatValue, intValue, intValue2, guy2);
        Class<HUD> type = HUD.class;

        this.a = (HUD) LiquidBounce.moduleManager.requireModule(type);
        this.of = textValue;
    }

    @Override
    public void render(int intValue, int intValue2) {
        String text;

        short shortValue = 200;

        this.in = LiquidBounce.INSTANCE.that().in();

        this.to = LiquidBounce.INSTANCE.that().a();

        this.have = this.be.be + this.in();

        float floatValue = this.in + 5.0F + this.be.the + 55.0F;

        float floatValue2 = this.to + 17.0F + this.have + 8.0F;

        int rgb = new Color(59, 63, 72).getRGB();
        TextValue textValue = this.of;
        int rgb2;
        if (!textValue.getTextHovered()) {
            rgb2 = new Color(85, 90, 96).getRGB();
        } else {
            Integer intValue3 = (Integer) this.a.getHudColorValue().get();

            rgb2 = new Color(intValue3.intValue()).getRGB();
        }

        RenderUtilities.the(floatValue, floatValue2, 75.0F, 11.0F, 1.0F, rgb, 1.0F, rgb2);

        if (this.be(intValue, intValue2) && !this.of.getTextHovered()) {
            float floatValue3 = this.in + 5.0F + this.be.the + 55.0F;
            float floatValue4 = this.to + 17.0F + this.have;

            int rgb3;
            float floatValue5 = floatValue4 + 8.0F;

            rgb3 = new Color(0, 0, 0, 0).getRGB();

            Integer intValue4 = (Integer) this.a.getHudColorValue().get();

            RenderUtilities.the(floatValue3, floatValue5, 75.0F, 11.0F, 1.0F, rgb3, 1.0F, new Color(intValue4.intValue()).getRGB());
        }

        String text2;
        AtlasFontRenderer that;

        AtlasFontRenderer that2 = UiFontCatalog.that;

        that2.of(
                this.of.getName(),
                this.in + 5.0F + this.be.the + 4.0F,
                this.to + 17.0F + this.have + 13.0F,
                new Color((int) shortValue, (int) shortValue, (int) shortValue).getRGB());
        that = UiFontCatalog.that;
        if ((byte) (this.of.getTextHovered() ? 1 : 0) == 0) {
            text2 = (String) this.of.get();
        } else {
            text2 = "" + (String) this.of.get() + "_";
        }

        if (that.the(text2) > 70) {
            AtlasFontRenderer that3 = UiFontCatalog.that;
            AtlasFontRenderer atlasFontRenderer = UiFontCatalog.be;

            if (!this.of.getTextHovered()) {
                text = (String) this.of.get();
            } else {
                text = "" + (String) this.of.get() + "_";
            }

            byte byteValue = 78;

            that3.of(
                    atlasFontRenderer.the(text, byteValue, true),
                    this.in + 5.0F + this.be.the + 57.0F,
                    this.to + 17.0F + this.have + 13.0F,
                    new Color((int) shortValue, (int) shortValue, (int) shortValue).getRGB());
        } else {
            if (((String) this.of.get()).isEmpty() && !this.of.getTextHovered()) {
                UiFontCatalog.that.of(
                        "Type Here...",
                        this.in + 5.0F + this.be.the + 57.0F,
                        this.to + 17.0F + this.have + 13.0F,
                        new Color((int) shortValue, (int) shortValue, (int) shortValue).getRGB());

                return;
            }

            AtlasFontRenderer that4 = UiFontCatalog.that;
            TextValue textValue2 = this.of;
            String text3;
            if (!textValue2.getTextHovered()) {
                text3 = (String) this.of.get();
            } else {
                text3 = "" + (String) this.of.get() + "_";
            }

            that4.of(text3, this.in + 5.0F + this.be.the + 57.0F, this.to + 17.0F + this.have + 13.0F, new Color((int) shortValue, (int) shortValue, (int) shortValue).getRGB());
        }
    }

    public boolean be(int intValue, int intValue2) {
        RectBounds across2 = ((ValueComponent) this).be;

        if (!((float) intValue >= this.in + 5.0F + across2.the + 55.0F)) return false;

        RectBounds across3 = ((ValueComponent) this).be;

        if (!((float) intValue <= this.in + 5.0F + across3.the + 55.0F + 75.0F)) return false;

        if (!((float) intValue2 >= this.to + 17.0F + this.have + 8.0F)) return false;

        return (float) intValue2 <= this.to + 17.0F + this.have + 8.0F + 11.0F;
    }

    @Override
    public void mouseClicked(int intValue, int intValue2, int intValue3) {
        if (!this.be(intValue, intValue2)) {
            if (!((Value) this.of).getTextHovered()) return;

            ((Value) this.of).setTextHovered(false);
            return;
        }

        boolean textHovered = !((Value) this.of).getTextHovered();

        ((Value) this.of).setTextHovered(textHovered);
    }

    @Override
    public void keyTyped(char c, int intValue) {
        if (!((Value) this.of).getTextHovered()) return;

        if (intValue == 1) {
            ((Value) this.of).setTextHovered(false);
        } else {
            if (intValue != 14
                    && intValue != 157
                    && intValue != 29
                    && intValue != 54
                    && intValue != 42
                    && intValue != 15
                    && intValue != 58
                    && intValue != 211
                    && intValue != 199
                    && intValue != 210) {
                if (intValue != 200) {
                    if (intValue != 208) {
                        if (intValue != 205) {
                            if (intValue != 203) {
                                if (intValue != 56) {
                                    if (intValue != 184) {
                                        if (intValue != 197) {
                                            if (intValue != 70) {
                                                if (intValue != 207) {
                                                    if (intValue != 201) {
                                                        if (intValue != 209) {
                                                            if (intValue != 221) {
                                                                if (intValue != 59) {
                                                                    if (intValue != 60) {
                                                                        if (intValue != 61) {
                                                                            if (intValue != 62) {
                                                                                if (intValue
                                                                                        != 63) {
                                                                                    if (intValue
                                                                                            != 64) {
                                                                                        if (intValue
                                                                                                != 65) {
                                                                                            if (intValue
                                                                                                    != 66) {
                                                                                                if (intValue
                                                                                                        != 67) {
                                                                                                    if (intValue
                                                                                                            != 68) {
                                                                                                        if (intValue
                                                                                                                != 87) {
                                                                                                            if (intValue
                                                                                                                    != 88) {
                                                                                                                Character c2 = Character.valueOf(c);

                                                                                                                this.of.append(c2);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (!((Value) ((TextValue) ((ValueComponent) this).the)).getTextHovered()) {
            return;
        }

        if (!Keyboard.isKeyDown(14)) {
            return;
        }

        if (((String) ((Value) this.of).get()).length() < 1) return;

        TextValue textValue6 = this.of;

        int intValue2 = ((String) ((Value) this.of).get()).length() - 1;

        String text = ((String) ((Value) textValue6).get()).substring(0, intValue2);

        ((Value) this.of).set(text);
    }

    @Override
    public void mouseReleased(int intValue, int intValue2, int intValue3) {}
}
