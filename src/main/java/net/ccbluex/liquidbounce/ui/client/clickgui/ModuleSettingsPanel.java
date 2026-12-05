package net.ccbluex.liquidbounce.ui.client.clickgui;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.RectBounds;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.values.BoolValueComponent;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.values.ColorValueComponent;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.values.FloatValueComponent;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.values.IntegerValueComponent;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.values.ListValueComponent;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.values.TextValueComponent;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.values.ValueComponent;
import net.ccbluex.liquidbounce.ui.font.AtlasFontRenderer;
import net.ccbluex.liquidbounce.ui.font.UiFontCatalog;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ColorValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.TextValue;
import net.ccbluex.liquidbounce.value.Value;
import org.lwjgl.input.Keyboard;

public class ModuleSettingsPanel {
    public RectBounds the;
    public float be;
    public float and;
    private float I;
    private final Module that;
    public boolean of;
    public boolean a;
    public int in;
    public int to;
    public List<ValueComponent> have;
    private float recoveredField_524e08bedfbf;
    private float you;
    HUD it;

    public ModuleSettingsPanel(
            Module module, float f, float floatValue, float floatValue2, float floatValue3) {
        this.I = 0.0f;
        this.in = 0;
        this.to = 0;
        this.have = new ArrayList<ValueComponent>();
        Class<HUD> type = HUD.class;

        this.it = (HUD) LiquidBounce.moduleManager.requireModule(type);
        this.that = module;
        int intValue = 20;

        for (Value value2 : module.getValues()) {
            if (value2 instanceof IntegerValue) {
                this.have.add(new IntegerValueComponent((IntegerValue) value2, f, floatValue + (float) intValue, 0, 0, this));
                intValue += 16;
            }

            if (value2 instanceof FloatValue) {
                this.have.add(new FloatValueComponent((FloatValue) value2, f, floatValue + (float) intValue, 0, 0, this));
                intValue += 16;
            }

            if (value2 instanceof BoolValue) {
                this.have.add(new BoolValueComponent((BoolValue) value2, f, floatValue + (float) intValue - 6.0F, 0, 0, this));
                intValue += 16;
            }

            if (value2 instanceof ListValue) {
                this.have.add(new ListValueComponent((ListValue) value2, f, floatValue + (float) intValue, -6, 0, this));
                intValue += 22;
            }

            if (value2 instanceof TextValue) {
                this.have.add(new TextValueComponent((TextValue) value2, f, floatValue + (float) intValue, -6, 0, this));
                intValue += 22;
            }

            if (!(value2 instanceof ColorValue)) {
                continue;
            }

            this.have.add(new ColorValueComponent((ColorValue) value2, f, floatValue + (float) intValue, -6, 0, this));
            intValue += 22;
        }
        this.in = intValue;
        this.the = new RectBounds(f, floatValue, floatValue2, intValue);
    }

    public void the(int intValue, int intValue2) {
        String text;
        String text2;
        String text3;
        String text4;
        String text5;
        String text6;
        int rgb;
        int rgb2;

        this.recoveredField_524e08bedfbf = LiquidBounce.INSTANCE.that().a();

        this.you = LiquidBounce.INSTANCE.that().in();

        this.and = this.the.the;

        this.be = this.the.be + (float) this.a();

        float[] fArray = this.it.getHudColorValue().be();
        Color color = Color.getHSBColor(fArray[0], fArray[1], 0.5F);

        RectBounds across4 = this.the;
        ShapeRenderer.the(this.recoveredField_524e08bedfbf + 5.0F + this.and, this.you + 17.0F + this.be, 135.0F, across4.of, 3.0F, new Color(50, 54, 65));

        Integer intValue3 = (Integer) ((Value) this.it.getHudColorValue()).get();
        ShapeRenderer.the(this.recoveredField_524e08bedfbf + 5.0F + this.and, this.you + 18.0F + this.be, 135.0F, 1.5F, 1.0f, color, new Color(((Number) intValue3).intValue()));

        Module module2 = this.that;

        int rgb3 = new Color(255, 255, 255).getRGB();
        float floatValue = this.you + 17.0F + this.be - 8.0F;
        float floatValue2 = this.recoveredField_524e08bedfbf + 5.0F + this.and;
        String spacedName = module2.getSpacedName();

        UiFontCatalog.you.of(spacedName, floatValue2, floatValue, rgb3);

        float floatValue3 = this.recoveredField_524e08bedfbf + 5.0F + this.and + 4.0F;

        float floatValue4 = this.you + 17.0F + this.be + 8.0F;

        if (this.that.getState()) {
            rgb2 = new Color(86, 94, 115).getRGB();
        } else {
            rgb2 = new Color(50, 54, 65).getRGB();
        }

        if (this.that.getState()) {
            rgb = new Color(86, 94, 115).getRGB();
        } else {
            rgb = new Color(85, 90, 96).getRGB();
        }
        RenderUtilities.the(floatValue3, floatValue4, 7.0F, 7.0F, 1.0f, rgb2, 1.0f, rgb);

        if (this.be(intValue, intValue2)) {
            Color color7 = new Color(0, 0, 0, 0);

            Integer intValue4 = (Integer) ((Value) this.it.getHudColorValue()).get();
            Color color8 = new Color(((Number) intValue4).intValue());
            RenderUtilities.the(
                    this.recoveredField_524e08bedfbf + 5.0F + this.and + 4.0F,
                    this.you + 17.0F + this.be + 8.0F,
                    7.0F,
                    7.0F,
                    1.0f,
                    color7.getRGB(),
                    1.0f,
                    color8.getRGB());
        }

        int rgb4 = new Color(200, 200, 200).getRGB();
        float floatValue5 = this.you + 17.0F + this.be + 8.0F + 3.0F;
        float floatValue6 = this.recoveredField_524e08bedfbf + 5.0F + this.and + 4.0F + 10.0F;

        UiFontCatalog.that.of("Enable", floatValue6, floatValue5, rgb4);

        for (ValueComponent girl2 : this.have) {
            if (!(girl2 instanceof ListValueComponent) || !((ListValueComponent) girl2).isExpanded()) girl2.render(intValue, intValue2);
        }
        for (ValueComponent girl2 : this.have) {
            if (girl2 instanceof ListValueComponent && ((ListValueComponent) girl2).isExpanded()) girl2.render(intValue, intValue2);
        }

        float floatValue7 = this.recoveredField_524e08bedfbf + 5.0F + this.and + 115.0F;

        if (!this.a) {
            text6 = Keyboard.getKeyName(this.that.getKeyBind()).toLowerCase();
        } else {
            text6 = "...";
        }
        String text7 = text6;

        float floatValue8 = floatValue7 - (float) UiFontCatalog.that.the(text7) + 13.0F;

        float floatValue9 = this.you + 17.0F + this.be + 8.0F + 0.5F;

        if (!this.a) {
            text5 = Keyboard.getKeyName(this.that.getKeyBind()).toLowerCase();
        } else {
            text5 = "...";
        }
        String text8 = text5;
        AtlasFontRenderer strong5 = UiFontCatalog.that;
        Color color10 = new Color(28, 32, 40);
        Color color11 = new Color(86, 94, 115);
        RenderUtilities.the(floatValue8, floatValue9, (float)(strong5.the(text8) + 4), 7.0F, 1.0f, color10.getRGB(), 1.0f, color11.getRGB());

        if (!this.a) {
            text4 = Keyboard.getKeyName(this.that.getKeyBind()).toLowerCase();
        } else {
            text4 = "...";
        }

        float floatValue10 = this.recoveredField_524e08bedfbf + 5.0F + this.and + 117.0F;

        if (!this.a) {
            text3 = Keyboard.getKeyName(this.that.getKeyBind()).toLowerCase();
        } else {
            text3 = "...";
        }
        String text9 = text3;
        AtlasFontRenderer strong6 = UiFontCatalog.that;

        float floatValue11 = this.you + 17.0F + this.be + 11.0F;
        float floatValue12 = floatValue10 - (float) strong6.the(text9) + 13.0F;
        String text10 = text4;

        UiFontCatalog.that.of(text10, floatValue12, floatValue11, -1);

        if (!this.and(intValue, intValue2)) {
            return;
        }

        float floatValue13 = this.recoveredField_524e08bedfbf + 5.0F + this.and + 115.0F;

        if (!this.a) {
            text2 = Keyboard.getKeyName(this.that.getKeyBind()).toLowerCase();
        } else {
            text2 = "...";
        }
        String text11 = text2;

        float floatValue14 = floatValue13 - (float) UiFontCatalog.that.the(text11) + 13.0F;

        float floatValue15 = this.you + 17.0F + this.be + 8.0F + 0.5F;

        if (!this.a) {
            text = Keyboard.getKeyName(this.that.getKeyBind()).toLowerCase();
        } else {
            text = "...";
        }
        String text12 = text;
        AtlasFontRenderer strong9 = UiFontCatalog.that;
        Color color12 = new Color(0, 0, 0, 0);

        Integer intValue5 = (Integer) ((Value) this.it.getHudColorValue()).get();
        Color color13 = new Color(((Number) intValue5).intValue());
        RenderUtilities.the(floatValue14, floatValue15, (float)(strong9.the(text12) + 4), 7.0F, 1.0f, color12.getRGB(), 1.0f, color13.getRGB());
    }

    public boolean the() {
        return this.of;
    }

    public void the(boolean flag) {
        this.of = flag;
    }

    public void the(int intValue, int intValue2, int intValue3) {
        if (consumeExpandedClick(intValue, intValue2, intValue3)) return;
        if (this.and(intValue, intValue2) && intValue3 == 0) {
            this.a = true;
        }

        if (!this.and(intValue, intValue2) && this.a && intValue3 == 0) {
            this.a = false;
        }

        if (this.be(intValue, intValue2) && intValue3 == 0) {
            this.that.toggle();
        }

        if (this.a && intValue3 == 1) {
            this.that.setKeyBind(0);

            this.a = false;
        }

        this.have.forEach(
                girl2 -> {
                    int childButton = intValue3;
                    int childY = intValue2;
                    int childX = intValue;
                    ValueComponent girl3 = girl2;
                    girl3.mouseClicked(childX, childY, childButton);
                });
    }

    public void be(int intValue, int intValue2, int intValue3) {
        this.have.forEach(
                girl2 -> {
                    int intValue4 = intValue3;
                    int intValue5 = intValue2;
                    int intValue6 = intValue;
                    ValueComponent girl3 = girl2;
                    girl3.mouseReleased(intValue6, intValue5, intValue4);
                });
    }

    public void the(char c, int intValue) {
        int intValue2 = intValue;

        this.have.forEach(
                girl2 -> {
                    int childButton = intValue2;
                    char c2 = c;
                    ValueComponent girl3 = girl2;
                    girl3.keyTyped(c2, childButton);
                });

        if (!this.a) {
            return;
        }
        if (intValue == 211) {
            intValue = 0;
        }

        int keyBind = intValue;

        this.that.setKeyBind(keyBind);

        this.a = false;
    }

    public boolean be(int intValue, int intValue2) {
        if (!((float) intValue >= this.recoveredField_524e08bedfbf + 5.0F + this.and + 4.0F))
            return false;

        if (!((float) intValue
                <= this.recoveredField_524e08bedfbf + 5.0F + this.and + 4.0F + 15.0F)) return false;

        if (!((float) intValue2 >= this.you + 17.0F + this.be + 8.0F)) return false;

        return (float) intValue2 <= this.you + 17.0F + this.be + 8.0F + 6.0F;
    }

    public boolean and(int intValue, int intValue2) {
        String text = Keyboard.getKeyName(this.that.getKeyBind()).toLowerCase();
        AtlasFontRenderer strong2 = UiFontCatalog.that;

        if (!((float) intValue
                >= this.recoveredField_524e08bedfbf
                        + 5.0F
                        + this.and
                        + 115.0F
                        - (float) strong2.the(text)
                        + 13.0F)) return false;

        String text2 = Keyboard.getKeyName(this.that.getKeyBind()).toLowerCase();
        AtlasFontRenderer strong3 = UiFontCatalog.that;

        String text3 = Keyboard.getKeyName(this.that.getKeyBind()).toLowerCase();
        AtlasFontRenderer strong4 = UiFontCatalog.that;

        if (!((float) intValue
                <= this.recoveredField_524e08bedfbf
                        + 5.0F
                        + this.and
                        + 115.0F
                        - (float) strong3.the(text2)
                        + 13.0F
                        + (float) strong4.the(text3)
                        + 3.0F)) return false;

        if (!((float) intValue2 >= this.you + 17.0F + this.be + 8.0F + 0.5F)) return false;

        return (float) intValue2 <= this.you + 17.0F + this.be + 8.0F + 0.5F + 7.0F;
    }

    public Module be() {
        return this.that;
    }

    public float and() {
        return this.the.be + (float) this.a();
    }

    public float of() {
        return this.have.get(this.have.size() - 1).and();
    }

    public void the(float f) {
        RectBounds across2 = this.the;
        across2.be = f;
    }

    public int a() {
        return this.to;
    }

    public void the(int intValue) {
        this.to = intValue;
    }

    public float in() {
        return this.I;
    }

    public void be(float f) {
        this.I = f;
    }

    public boolean consumeExpandedClick(int mouseX, int mouseY, int button) {
        for (ValueComponent component : this.have) {
            if (component instanceof ListValueComponent && ((ListValueComponent) component).consumeExpandedClick(mouseX, mouseY, button)) return true;
        }
        return false;
    }

    public boolean scrollExpandedValue(int mouseX, int mouseY, int wheel) {
        for (ValueComponent component : this.have) {
            if (component instanceof ListValueComponent && ((ListValueComponent) component).scrollExpanded(mouseX, mouseY, wheel)) return true;
        }
        return false;
    }
}
