package net.ccbluex.liquidbounce.ui.client.hud.editor;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.render.RenderUtils;
import net.ccbluex.liquidbounce.ui.animation.easing.CubicSmoothstep;
import net.ccbluex.liquidbounce.ui.animation.easing.DirectedAnimation;
import net.ccbluex.liquidbounce.ui.animation.layout.LayoutAnimationDirection;
import net.ccbluex.liquidbounce.ui.client.clickgui.ModuleSettingsPanel;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.RectBounds;
import net.ccbluex.liquidbounce.ui.font.AtlasFontRenderer;
import net.ccbluex.liquidbounce.ui.font.UiFontCatalog;
import net.ccbluex.liquidbounce.utils.MathUtils;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class ModuleCategoryPanel {
    private float be;
    private int pointerX;
    private int pointerY;
    private float and;
    private float of;
    private float a;
    public RectBounds the;
    private final ModuleCategory in;
    private float to;
    private float have;
    private float it;
    private boolean I;
    private final List<ModuleSettingsPanel> that;
    private DirectedAnimation recoveredField_4a2083ed9da5;

    public ModuleCategoryPanel(ModuleCategory moduleCategory, float f) {
        this.be = 3.4028235E38F;
        this.and = 0.0f;
        this.that = new CopyOnWriteArrayList<ModuleSettingsPanel>();
        this.recoveredField_4a2083ed9da5 = new CubicSmoothstep(0, 0.0, LayoutAnimationDirection.BACKWARDS);
        this.in = moduleCategory;
        this.to = f;
        this.the = new RectBounds(0.0f, 0.0f, 0.0f, 0.0f);
        int intValue = 0;
        int intValue2 = 0;
        int intValue3 = 0;

        Iterator iterator2 = LiquidBounce.moduleManager.getModules().iterator();
        while (iterator2.hasNext()) {
            ModuleSettingsPanel guy2;
            RectBounds across2;
            Module module3;
            Module module4;

            if (!((Object)((Object)(module4 = module3 = (Module) iterator2.next()).getCategory())).equals((Object) this.in)) continue;

            float floatValue = this.the.the + (float) (intValue % 2 == 0 ? 0 : 145);

            float floatValue2 = this.the.be + (float) (intValue % 2 == 0 ? intValue2 : intValue3);
            RectBounds across5 = across2 = new RectBounds(floatValue, floatValue2, 0.0f, 30.0F);
            RectBounds across6 = across2;
            RectBounds across7 = across2;
            RectBounds across8 = across2;
            ModuleSettingsPanel guy3 = guy2 = new ModuleSettingsPanel(module4, across5.the, across6.be, across7.and, across8.of);
            across2.of = guy3.in;
            if (intValue % 2 == 0) {
                RectBounds across9 = across2;
                intValue2 = (int) ((float) intValue2 + (across9.of + 20.0F));
            } else {
                RectBounds across10 = across2;
                intValue3 = (int) ((float) intValue3 + (across10.of + 20.0F));
            }

            this.that.add(guy2);
            intValue++;
        }
    }

    public String the(ModuleCategory moduleCategory) {
        if (((Enum) moduleCategory).name().equals("Combat")) {
            return "combat";
        }

        if (((Enum) moduleCategory).name().equals("Player")) {
            return "player";
        }

        if (((Enum) moduleCategory).name().equals("Movement")) {
            return "move";
        }

        if (((Enum) moduleCategory).name().equals("Render")) {
            return "visuals";
        }

        if (((Enum) moduleCategory).name().equals("World")) {
            return "world";
        }

        if (((Enum) moduleCategory).name().equals("Misc")) {
            return "misc";
        }

        if (((Enum) moduleCategory).name().equals("Exploit")) {
            return "exploit";
        }

        if (((Enum) moduleCategory).name().equals("Hyt")) {
            return "huayuting";
        }
        return "";
    }

    public void the(int intValue, int intValue2) {
        this.pointerX = intValue;
        this.pointerY = intValue2;
        short shortValue;

        shortValue = 255;

        this.have = LiquidBounce.INSTANCE.that().a();

        this.it = LiquidBounce.INSTANCE.that().in();
        if (!(!this.I && !this.I)) {
            float contentBottom = 0.0F;
            for (ModuleSettingsPanel panel : this.that) contentBottom = Math.max(contentBottom, 17.0F + panel.the.be + panel.in);
            this.be = Math.max(0.0F, contentBottom - 300.0F);
            this.the(30);
            double doubleValue = this.the();
            for (ModuleSettingsPanel panel : this.that) panel.to = (int) MathUtils.roundToHalf(doubleValue);
        }

        AtlasFontRenderer that = UiFontCatalog.that;

        String text = this.the(this.in);
        float floatValue = this.to + this.have;

        floatValue += 77.0F;

        float floatValue2 = this.it - 29.0F;

        byte byteValue2 = -1;

        that.of(text, floatValue, floatValue2, byteValue2);
        if (this.I) {
            float floatValue3 = this.to + this.have + 76.0F;

            float floatValue4 = this.it - 29.0F - 3.0F;

            floatValue = UiFontCatalog.that.the(this.the(this.in)) + 2;

            ShapeRenderer.the(floatValue3, floatValue4, floatValue, 9.0F, 1.0F, new Color(shortValue, shortValue, shortValue, 60));
            GL11.glPushMatrix();

            RenderUtils.the(0.0, (double) LiquidBounce.INSTANCE.that().in(), 1920.0D, 300.0D);

            text = "d74r0x";

            text = "74";
            GL11.glEnable(3089);
            this.that.stream().sorted(ModuleCategoryPanel::the).forEach(guy -> ModuleCategoryPanel.the(intValue, intValue2, guy));

            text = "48";

            GL11.glDisable(3089);
            GL11.glPopMatrix();
        }

        if (this.be(intValue, intValue2)) {
            float floatValue5 = this.to + this.have;
            text = "28";

            float floatValue6 = floatValue5 + 76.0F;

            float floatValue7 = this.it - 29.0F - 3.0F;

            floatValue = UiFontCatalog.that.the(this.the(this.in)) + 2;

            ShapeRenderer.the(floatValue6, floatValue7, floatValue, 9.0F, 1.0F, new Color(shortValue, shortValue, shortValue, 60));
        }
    }

    public void the(int intValue) {
        DirectedAnimation director2 = this.recoveredField_4a2083ed9da5;

        this.a = (float) ((double) this.of - director2.have());

        int wheel = 0;
        if (this.pointerX >= this.have && this.pointerX < this.have + 290.0F && this.pointerY >= this.it && this.pointerY < this.it + 300.0F) wheel = Mouse.getDWheel();
        for (ModuleSettingsPanel panel : this.that) {
            if (panel.scrollExpandedValue(this.pointerX, this.pointerY, wheel)) {
                wheel = 0;
                break;
            }
        }
        this.of = this.of + wheel / 4.0F;

        this.of = Math.max(Math.min(this.and, this.of), -this.be);

        this.recoveredField_4a2083ed9da5 = new CubicSmoothstep(intValue, this.of - this.a, LayoutAnimationDirection.BACKWARDS);
    }

    public float the() {
        DirectedAnimation director2 = this.recoveredField_4a2083ed9da5;

        this.a = (float) ((double) this.of - director2.have());

        return this.a;
    }

    public boolean be(int intValue, int intValue2) {
        if (!((float) intValue >= this.to + this.have + 76.0F)) return false;

        String text = this.the(this.in);
        AtlasFontRenderer strong2 = UiFontCatalog.that;

        if (!((float) intValue <= this.to + this.have + 76.0F + (float) strong2.the(text) + 2.0f))
            return false;

        if (!((float) intValue2 >= this.it - 29.0F - 3.0F)) return false;

        return (float) intValue2 <= this.it - 29.0F - 3.0F + 9.0F;
    }

    protected void the(int intValue, int intValue2, int intValue3) {
        for (ModuleSettingsPanel panel : this.that) {
            if (panel.consumeExpandedClick(intValue, intValue2, intValue3)) return;
        }
        this.that.forEach(
                guy2 -> {
                    int intValue4 = intValue3;
                    int intValue5 = intValue2;
                    int intValue6 = intValue;
                    ModuleSettingsPanel guy3 = guy2;
                    guy3.the(intValue6, intValue5, intValue4);
                });
    }

    public void be(int intValue, int intValue2, int intValue3) {
        this.that.forEach(
                guy2 -> {
                    int intValue4 = intValue3;
                    int intValue5 = intValue2;
                    int intValue6 = intValue;
                    ModuleSettingsPanel guy3 = guy2;
                    guy3.be(intValue6, intValue5, intValue4);
                });
    }

    public void the(char c, int intValue) {
        this.that.forEach(
                guy2 -> {
                    int intValue2 = intValue;
                    char c2 = c;
                    ModuleSettingsPanel guy3 = guy2;
                    guy3.the(c2, intValue2);
                });
    }

    public void the(boolean flag) {
        this.I = flag;
    }

    public boolean be() {
        return this.I;
    }

    private static void the(int intValue, int intValue2, ModuleSettingsPanel guy2) {
        guy2.the(intValue, intValue2);
    }

    private static int the(ModuleSettingsPanel guy2, ModuleSettingsPanel guy3) {
        return Boolean.compare(guy2.the(), guy3.the());
    }
}
