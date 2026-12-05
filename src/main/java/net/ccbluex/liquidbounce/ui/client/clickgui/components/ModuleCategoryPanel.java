package net.ccbluex.liquidbounce.ui.client.clickgui.components;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleCategoryFilter;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.render.RenderUtils;
import net.ccbluex.liquidbounce.ui.animation.Animation;
import net.ccbluex.liquidbounce.ui.animation.AnimationDirection;
import net.ccbluex.liquidbounce.ui.animation.QuadraticEaseOut;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiBounds;
import net.ccbluex.liquidbounce.ui.client.gui.GuiRuntimeContext;
import net.ccbluex.liquidbounce.ui.font.managed.FontRenderer;
import net.ccbluex.liquidbounce.ui.font.managed.families.check.CheckFont20;
import net.ccbluex.liquidbounce.ui.font.managed.families.sf_bold.SfBoldFont26;
import net.ccbluex.liquidbounce.ui.font.managed.families.style_icons.StyleIconsFont20;
import net.ccbluex.liquidbounce.utils.MathUtils;
import net.ccbluex.liquidbounce.utils.render.stencil.FramebufferStencil;

public class ModuleCategoryPanel implements ClickGuiElement {
    private final ModuleCategory in;
    private final float to;
    private final float have;
    public Animation the;
    public HashMap<ModuleButton, Animation> be;
    public Animation and;
    private List<ModuleButton> it;

    public ModuleCategoryPanel(ModuleCategory moduleCategory) {
        this.to = 110.0F;
        this.have = 18.0F;
        this.be = new HashMap();
        this.in = moduleCategory;
    }

    @Override
    public void the() {
        if (this.it == null) {
            this.it = new ArrayList<ModuleButton>();

            for (Module module2 :
                    (List<Module>)
                            ModuleCategoryFilter.the(this.in, LiquidBounce.moduleManager).stream().sorted(Comparator.comparing(Module::getSpacedName)).collect(Collectors.toList())) {
                ModuleButton death2 = new ModuleButton(module2);

                this.it.add(death2);

                this.be.put(death2, new QuadraticEaseOut(250, 1.0));
            }
        }

        if (this.it != null) {
            this.it.forEach(ModuleButton::the);
        }
    }

    @Override
    public void keyTyped(char c, int intValue) {
        if (this.it != null) {
            this.it.forEach(
                    death2 -> {
                        int intValue2 = intValue;
                        char c2 = c;
                        ModuleButton death3 = death2;
                        ((AbstractGuiInput) death3).the(c2, intValue2);
                    });
        }
    }

    @Override
    public void render(int intValue, int intValue2) {
        String charSequence;

        int intValue3 = (int) ((float) Math.max(0.0, Math.min(255.0D, 255.0D * this.the.have())));

        int rgb = new Color(29, 29, 29, intValue3).getRGB();

        int intValue4;

        int rgb2 = new Color(255, 255, 255, intValue3).getRGB();

        this.in.be().the(intValue, intValue2);

        float floatValue = this.in.be().the();

        float floatValue2 = this.in.be().be();
        RenderUtils.the(floatValue, floatValue2, 110.0D, 18.0D, rgb);
        RenderUtils.the(0.0F);
        FontRenderer fontRenderer = SfBoldFont26.RENDERER;

        charSequence = this.in.name();

        fontRenderer.the(charSequence, floatValue + 5.0F, floatValue2 + SfBoldFont26.RENDERER.the(18.0F), rgb2);
        String charSequence2 = "";

        if (!this.in.name().equalsIgnoreCase("Combat")) {

            if (!this.in.name().equalsIgnoreCase("Movement")) {
                if ((byte) (this.in.name().equalsIgnoreCase("Player") ? 1 : 0) == 0) {
                    if (this.in.name().equalsIgnoreCase("Render")) {
                        charSequence2 = "C";
                    } else {
                        if (!this.in.name().equalsIgnoreCase("Exploit")) {
                            if (this.in.name().equalsIgnoreCase("Misc")) {
                                charSequence2 = "F";
                            }
                        } else {
                            charSequence2 = "G";
                        }
                    }

                } else {
                    charSequence2 = "B";
                }
            } else {

                charSequence2 = "A";
            }

        } else {
            charSequence2 = "D";
        }

        RenderUtils.the(0.0F);
        RenderUtils.the();
        FontRenderer fontRenderer2 = StyleIconsFont20.RENDERER;
        float floatValue3 = floatValue + 110.0F;
        intValue4 = StyleIconsFont20.RENDERER.the(charSequence2);

        fontRenderer2.the(charSequence2, floatValue3 - (intValue4 + 5), floatValue2 + StyleIconsFont20.RENDERER.the(18.0F), rgb2);

        if (this.in.name().equalsIgnoreCase("World")) {
            CheckFont20.RENDERER.the("b", floatValue + 110.0F - (CheckFont20.RENDERER.the("b") + 5), floatValue2 + StyleIconsFont20.RENDERER.the(18.0F), rgb2);
        }

        if (!((String) ClickGUI.be.get()).equals("Value")) {
            float floatValue4 = 2 * LiquidBounce.INSTANCE.getWrapper().getClassProvider().createScaledResolution(GuiRuntimeContext.of).getScaledHeight();

            ModuleCategoryFilter.and = floatValue4 / 3.0F;
        } else {
            Integer intValue5 = (Integer) ClickGUI.and.get();
            ModuleCategoryFilter.and = intValue5.floatValue();
        }

        float floatValue5 = ModuleCategoryFilter.and;
        boolean flag = RenderUtils.the(floatValue, floatValue2 + 18.0F, 110.0F, floatValue5, intValue, intValue2);

        Math.max(1.0F, (float) this.and.have() + 0.7F);
        FramebufferStencil.the();

        double doubleValue = floatValue - 100.0F;
        double doubleValue2 = floatValue2 + 18.0F;

        double doubleValue3 = floatValue5;

        RenderUtils.the(doubleValue, doubleValue2, 260.0D, doubleValue3, -1);
        FramebufferStencil.the(1);

        double doubleValue4 = this.in.the().and();
        double doubleValue5 = 0.0;

        for (ModuleButton moduleButton : this.it) {
            Animation animation;
            AnimationDirection experience2;

            animation = this.be.get(moduleButton);
            if (!moduleButton.and.getExpanded()) {
                experience2 = AnimationDirection.BACKWARDS;
            } else {
                experience2 = AnimationDirection.FORWARDS;
            }

            animation.be(experience2);
            moduleButton.of = animation;
            moduleButton.that = intValue3;
            moduleButton.in = floatValue;

            moduleButton.it = 17.0F;
            moduleButton.I = floatValue2;
            Animation animation2 = this.and;
            moduleButton.a = animation2;
            moduleButton.to = (float)(floatValue2 + 18.0F + doubleValue5 * 17.0D + MathUtils.roundToHalf(doubleValue4));
            moduleButton.have = 110.0F;
            moduleButton.the(intValue, intValue2);
            doubleValue5 += 1.0 + moduleButton.be();
        }

        this.in.the().the(Math.max(0.0F, (float) (doubleValue5 * 17.0D - floatValue5)));
        if (flag) this.in.the().the(30);

        FramebufferStencil.be();
    }

    @Override
    public void mouseReleased(int intValue, int intValue2, int intValue3) {
        this.in.be().the(intValue3);
        if (this.it == null) return;

        this.it.forEach(
                death2 -> {
                    int childButton = intValue3;
                    int childY = intValue2;
                    int childX = intValue;
                    ModuleButton death3 = death2;
                    ((AbstractGuiInput) death3).be(childX, childY, childButton);
                });
    }

    @Override
    public void mouseClicked(int intValue, int intValue2, int intValue3) {
        float x = this.in.be().the();
        float y = this.in.be().be();
        boolean header = RenderUtils.the(x, y, 110.0F, 18.0F, intValue, intValue2);
        this.in.be().the(intValue, intValue2, intValue3, header);
        if (header || this.it == null || !RenderUtils.the(x, y + 18.0F, 110.0F, ModuleCategoryFilter.and, intValue, intValue2)) return;

        this.it.forEach(
                death2 -> {
                    int childButton = intValue3;
                    int intValue4 = intValue2;
                    int intValue5 = intValue;
                    ModuleButton death3 = death2;
                    ((AbstractGuiInput) death3).the(intValue5, intValue4, childButton);
                });
    }
}
