package net.ccbluex.liquidbounce.ui.client.hud.editor;

import java.awt.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.ui.animation.hudlayout.ScrollDirection;
import net.ccbluex.liquidbounce.ui.font.AtlasFontRenderer;
import net.ccbluex.liquidbounce.ui.font.UiFontCatalog;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Mouse;

public class ModuleBrowserScreen extends GuiScreen {
    private float the;
    private float be;
    private float and;
    private float of;
    private int a;
    private int in;
    private boolean to;
    private final List<ModuleCategoryPanel> have;

    public int the() {
        return this.field_146295_m * 2;
    }

    public ModuleBrowserScreen() {
        this.the = 320.0F;
        this.be = 0.0f;
        this.and = 130.0F;
        this.of = 120.0F;
        this.have = new ArrayList<ModuleCategoryPanel>();
        for (ModuleCategory moduleCategory : ModuleCategory.values()) {
            this.have.add(new ModuleCategoryPanel(moduleCategory, this.be));

            String text = this.the(moduleCategory);
            AtlasFontRenderer strong2 = UiFontCatalog.recoveredField_54f541b33929;
            this.be = this.be + (float) (strong2.the(text) + 10);
        }
    }

    public String the(ModuleCategory moduleCategory) {
        if (((Enum) moduleCategory).name().equals("Combat")) {
            return "combat";
        }

        if (((Enum) moduleCategory).name().equals("Player")) return "player";

        if (((Enum) moduleCategory).name().equals("Movement")) return "move";

        if (((Enum) moduleCategory).name().equals("Render")) return "visuals";

        if (((Enum) moduleCategory).name().equals("World")) return "world";

        if (((Enum) moduleCategory).name().equals("Misc")) return "misc";

        if (((Enum) moduleCategory).name().equals("Exploit")) return "exploit";
        return "";
    }

    public void be() {
        super.func_73866_w_();
        this.to = false;
        for (net.ccbluex.liquidbounce.features.module.Module module : LiquidBounce.moduleManager.getModules()) {
            for (net.ccbluex.liquidbounce.value.Value<?> value : module.getValues()) {
                if (value instanceof net.ccbluex.liquidbounce.value.ListValue) ((net.ccbluex.liquidbounce.value.ListValue) value).and = false;
            }
        }
    }

    public void the(int intValue, int intValue2, float f) {
        HUD hUD;

        if (this.to) {
            float floatValue = this.a + intValue;

            this.the = floatValue;

            float floatValue2 = this.in + intValue2;

            this.and = floatValue2;
        }
        Class<HUD> type = HUD.class;

        float[] fArray = (hUD = (HUD) LiquidBounce.moduleManager.requireModule(type)).getHudColorValue().be();
        Color color = Color.getHSBColor(fArray[0], fArray[1], 0.5F);

        ScaledResolution scaledResolution = new ScaledResolution(((GuiScreen) this).field_146297_k);
        Color color2 = new Color(0, 0, 0, 120);
        RenderUtilities.the(0, 0, scaledResolution.func_78326_a(), scaledResolution.func_78328_b(), color2.getRGB());

        ShapeRenderer.the(this.the, this.and, 290.0F, this.of + 180.0F, 3.0F, new Color(44, 47, 56));

        ShapeRenderer.the(this.the, this.and - 50.0F, 290.0F, this.of - 80.0F, 3.0F, new Color(44, 47, 56));

        Integer intValue3 = (Integer) ((Value) hUD.getHudColorValue()).get();
        ShapeRenderer.the(this.the, this.and - 50.0F, 290.0F, this.of - 116.0F, 3.0F, color, new Color(((Number) intValue3).intValue()));

        int rgb = new Color(255, 255, 255).getRGB();
        float floatValue3 = this.and - 31.0F;
        float floatValue4 = this.the + 11.0F;

        UiFontCatalog.he.of("DreamMore", floatValue4, floatValue3, rgb);

        ShapeRenderer.the(this.the + 64.0F, this.and - 35.0F, 0.5F, this.of - 105.0F, 1.0f, new Color(255, 255, 255, 150));

        if (this.and() == null) {
            Color color4 = new Color(255, 255, 255);
            ((GuiScreen) this).field_146297_k.field_71466_p.func_78276_b("-------------", (int) this.the + 109, (int) this.and + 40, color4.getRGB());

            Color color5 = new Color(255, 255, 255);
            ((GuiScreen) this).field_146297_k.field_71466_p.func_78276_b(" Select one of", (int) this.the + 109, (int) this.and + 50, color5.getRGB());

            Color color6 = new Color(255, 255, 255);
            ((GuiScreen) this).field_146297_k.field_71466_p.func_78276_b("-------------", (int) this.the + 109, (int) this.and + 60, color6.getRGB());

            Color color7 = new Color(255, 255, 255);
            ((GuiScreen) this).field_146297_k.field_71466_p.func_78276_b("Enjoy DreamMore Client", (int) this.the + 107, (int) this.and + 75, color7.getRGB());

            Color color8 = new Color(255, 255, 255);
            ((GuiScreen) this).field_146297_k.field_71466_p.func_78276_b("Made By yangzi. ", (int) this.the + 110, (int) this.and + 290, color8.getRGB());
        }

        this.have.forEach(
                research2 -> {
                    int childY = intValue2;
                    int childX = intValue;
                    ModuleCategoryPanel childResearch = research2;
                    childResearch.the(childX, childY);
                });
        super.func_73863_a(intValue, intValue2, f);
    }

    protected void the(int intValue, int intValue2, int intValue3) {
        if (intValue3 == 0) {
            for (ModuleCategoryPanel moduleCategoryPanel : this.have) {
                if (moduleCategoryPanel.be(intValue, intValue2)) {
                    for (ModuleCategoryPanel moduleCategoryPanel2 : this.have) {
                        moduleCategoryPanel2.the(false);
                    }

                    moduleCategoryPanel.the(true);
                }
            }
        }

        if (intValue3 == 0 && this.the(intValue, intValue2)) {
            this.a = (int) (this.the - intValue);

            this.in = (int) (this.and - intValue2);

            this.to = true;
        }

        ModuleCategoryPanel moduleCategoryPanel3 = this.and();
        if (moduleCategoryPanel3 != null && intValue >= this.the && intValue < this.the + 290.0F
                && intValue2 >= this.and && intValue2 < this.and + 300.0F) {
            moduleCategoryPanel3.the(intValue, intValue2, intValue3);
        }

        try {
            super.func_73864_a(intValue, intValue2, intValue3);
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    public ModuleCategoryPanel and() {
        Object t = null;

        return this.have.stream().filter(ModuleCategoryPanel::be).findAny().orElse((ModuleCategoryPanel) t);
    }

    private boolean the(int intValue, int intValue2) {
        if (!((float) intValue >= this.the)) return false;

        if (!((float) intValue <= this.the + 45.0F + 105.0F + 270.0F)) return false;

        if (!((float) intValue2 >= this.and - 50.0F - 7.0F)) return false;

        return (float) intValue2 <= this.and - 50.0F + 20.0F;
    }

    public static ScrollDirection of() {
        int dWheel = Mouse.getDWheel();
        if (dWheel > 0) {
            return ScrollDirection.UP;
        }
        if (dWheel < 0) {
            return ScrollDirection.DOWN;
        }
        return null;
    }

    protected void be(int intValue, int intValue2, int intValue3) {
        if (intValue3 == 0) {
            this.to = false;
        }

        this.have.forEach(
                research2 -> {
                    int intValue4 = intValue3;
                    int intValue5 = intValue2;
                    int intValue6 = intValue;
                    ModuleCategoryPanel research3 = research2;
                    research3.be(intValue6, intValue5, intValue4);
                });
        super.func_146286_b(intValue, intValue2, intValue3);
    }

    protected void the(char c, int intValue) {
        this.have.forEach(
                research2 -> {
                    int intValue2 = intValue;
                    char c2 = c;
                    ModuleCategoryPanel research3 = research2;
                    research3.the(c2, intValue2);
                });
        try {
            super.func_73869_a(c, intValue);
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    public float a() {
        return this.the;
    }

    public float in() {
        return this.and;
    }

    public float to() {
        return this.a;
    }

    public float have() {
        return this.in;
    }

    public int it() {
        return (int) this.of;
    }

    // Preserve recovered entry points while restoring GuiScreen's SRG callbacks.
    @Override public void func_73866_w_() { this.be(); }
    @Override public void func_73863_a(int mouseX, int mouseY, float partialTicks) { this.the(mouseX, mouseY, partialTicks); }
    @Override public void func_73864_a(int mouseX, int mouseY, int button) { this.the(mouseX, mouseY, button); }
    @Override public void func_146286_b(int mouseX, int mouseY, int button) { this.be(mouseX, mouseY, button); }
    @Override public void func_73869_a(char typedChar, int keyCode) { this.the(typedChar, keyCode); }
    @Override public boolean func_73868_f() { return false; }
}
