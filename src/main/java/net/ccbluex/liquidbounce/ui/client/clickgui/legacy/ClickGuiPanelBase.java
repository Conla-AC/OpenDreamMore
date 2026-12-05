package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.util.StringUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value = Side.CLIENT)
public abstract class ClickGuiPanelBase extends MinecraftInstance {
    private final String title;
    public int and;
    public int of;
    public int a;
    public int in;
    private final int be;
    private final int have;
    private int it;
    private int I;
    private boolean that;
    public boolean to;
    private boolean recoveredField_e7592819d00c;
    private final List<ClickGuiElement> elements;
    private boolean he;
    private float with;
    private float on;

    public ClickGuiPanelBase(
            String text, int intValue, int intValue2, int intValue3, int intValue4, boolean flag) {
        this(text, intValue, intValue2, intValue3, intValue4, flag, false);
    }

    protected ClickGuiPanelBase(
            String text,
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            boolean flag,
            boolean deferInitialization) {
        this.title = text;
        this.elements = new ArrayList<ClickGuiElement>();
        this.recoveredField_e7592819d00c = false;
        this.and = intValue;
        this.of = intValue2;
        this.be = intValue3;
        this.have = intValue4;
        this.that = flag;
        this.he = true;
        if (!deferInitialization) {
            this.the();
        }
    }

    protected final void initializeWithin() {
        this.the();
    }

    public abstract void the();

    public void the(int intValue, int intValue2, float f) {
        int intValue3;
        int intValue4;

        if (!this.he) return;
        Class<ClickGUI> type = ClickGUI.class;

        int intValue5 = ((Number)((Integer)((Value)((ClickGUI) Objects.requireNonNull(LiquidBounce.moduleManager.requireModule(type))).a).get())).intValue();

        if (this.to) {
            intValue4 = this.a + intValue;

            intValue3 = this.in + intValue2;
            if (intValue4 > -1) {
                this.and = intValue4;
            }
            if (intValue3 > -1) {
                this.of = intValue3;
            }
        }
        float floatValue = this.you() - 1;

        this.with = floatValue;

        intValue4 = this.elements.size() >= intValue5 ? 1 : 0;

        if ((this.recoveredField_e7592819d00c ? 1 : 0) != intValue4) {
            this.recoveredField_e7592819d00c = intValue4 != 0;
        }

        LiquidBounce.with.panelRenderer.the(intValue, intValue2, this);

        intValue3 = this.of + this.have - 2;
        int intValue6 = 0;

        Iterator iterator2 = this.elements.iterator();
        while (iterator2.hasNext()) {
            ClickGuiElement result2 = (ClickGuiElement) iterator2.next();

            if (++intValue6 > this.it
                    && intValue6 < this.it + (intValue5 + 1)
                    && this.it < this.elements.size()) {
                int intValue7 = intValue3;

                result2.be(this.and, intValue7);

                result2.of(this.a());

                if ((float) intValue3 <= (float) this.of() + this.on) {
                    result2.the(intValue, intValue2, f);
                }

                intValue3 += result2.be() + 1;

                result2.the(true);

                continue;
            }

            result2.the(false);
        }
        return;
    }

    public void the(int intValue, int intValue2, int intValue3) {
        int intValue4;
        int intValue5;
        ClickGuiPanelBase within2;

        if (!this.he) return;
        if (intValue3 == 1 && (within2 = this).the(intValue5 = intValue, intValue4 = intValue2)) {
            this.that = !this.that;
            MinecraftInstance.mc.getSoundHandler().playSound("random.bow", 1.0f);
            return;
        }

        if (!this.that || this.the(intValue, intValue2)) return;
        Iterator iterator2 = this.elements.iterator();
        while (iterator2.hasNext()) {
            ClickGuiElement result2 = (ClickGuiElement) iterator2.next();
            if (!result2.to() || result2.a() < this.of + this.have - 2 || result2.a() >= this.of + this.have + this.on) continue;

            result2.the(intValue, intValue2, intValue3);
        }
        return;
    }

    public void be(int intValue, int intValue2, int intValue3) {
        if (!this.he) return;

        this.to = false;

        if (!this.that) return;

        Iterator iterator2 = this.elements.iterator();
        while (iterator2.hasNext()) {
            ((ClickGuiElement) iterator2.next()).be(intValue, intValue2, intValue3);
        }
        return;
    }

    public boolean and(int intValue, int intValue2, int intValue3) {
        if (!this.he || !this.that || intValue3 == 0 || intValue < this.and || intValue >= this.and + this.be
                || intValue2 < this.of || intValue2 >= this.of + this.have + this.on) return false;
        int visibleRows = Math.max(1, ((ClickGUI) LiquidBounce.moduleManager.requireModule(ClickGUI.class)).a.get());
        int maximum = Math.max(0, this.elements.size() - visibleRows);
        this.it = Math.max(0, Math.min(maximum, this.it + (intValue3 > 0 ? -1 : 1)));
        this.I = this.it;
        return true;
    }

    void the(int intValue) {
        if (!this.that) {
            if (this.on > 0.0f) {
                this.on = this.on - 0.4F * (float) intValue;
            }

            if (!(this.on < 0.0f)) {
                return;
            }

            this.on = 0.0f;
            return;
        }

        if (this.on < this.with) {
            this.on = this.on + 0.4F * (float) intValue;
        }

        if (!(this.on > this.with)) return;

        float f = (int) this.with;

        this.on = f;
    }

    public String be() {
        return this.title;
    }

    public int and() {
        return this.and;
    }

    public int of() {
        return this.of;
    }

    public void be(int intValue) {
        this.and = intValue;
    }

    public void and(int intValue) {
        this.of = intValue;
    }

    public int a() {
        return this.be;
    }

    public int in() {
        return this.have;
    }

    public boolean to() {
        return this.recoveredField_e7592819d00c;
    }

    public void the(boolean flag) {
        this.that = flag;
    }

    public boolean have() {
        return this.that;
    }

    public void be(boolean flag) {
        this.he = flag;
    }

    public boolean it() {
        return this.he;
    }

    public List I() {
        return this.elements;
    }

    public int that() {
        return (int) this.on;
    }

    public int recoveredMethod_46d6e4f41df3() {
        return this.I;
    }

    private int you() {
        int intValue = 0;
        int intValue2 = 0;

        Iterator iterator2 = this.elements.iterator();
        while (iterator2.hasNext()) {
            ClickGuiElement result2 = (ClickGuiElement) iterator2.next();
            Class<ClickGUI> type = ClickGUI.class;

            if (intValue2
                    >= ((Number)((Integer)((Value)((ClickGUI) Objects.requireNonNull(LiquidBounce.moduleManager.requireModule(type))).a).get())).intValue()) {
                continue;
            }

            intValue += result2.be() + 1;
            ++intValue2;
        }
        return intValue;
    }

    boolean the(int intValue, int intValue2) {
        float f = (float) MinecraftInstance.mc.getFontRendererObj().getStringWidth(StringUtils.func_76338_a(this.title)) - 100.0F;

        if (!((float) intValue >= (float) this.and - f / 2.0f - 19.0F)) return false;

        if ((float) intValue
                <= (float) this.and
                        - f / 2.0f
                        + (float)
                                MinecraftInstance.mc.getFontRendererObj().getStringWidth(StringUtils.func_76338_a(this.title))
                        + 19.0F) {
            if (intValue2 < this.of) return false;

            return intValue2 <= this.of + this.have - (!this.that ? 0 : 2);
        }
        return false;
    }
}
