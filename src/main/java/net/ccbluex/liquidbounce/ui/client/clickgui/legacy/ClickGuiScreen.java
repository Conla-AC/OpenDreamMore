package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

import java.util.Iterator;
import java.util.List;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.features.module.ModuleCategoryFilter;
import net.ccbluex.liquidbounce.render.RenderUtils;
import net.ccbluex.liquidbounce.ui.animation.Animation;
import net.ccbluex.liquidbounce.ui.animation.AnimationDirection;
import net.ccbluex.liquidbounce.ui.animation.BackEaseAnimation;
import net.ccbluex.liquidbounce.ui.animation.QuadraticEaseOut;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.ClickGuiElement;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.ConfigScriptBrowserPanel;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.GuiPanelBase;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.ModuleCategoryPanel;
import net.ccbluex.liquidbounce.ui.client.hud.designer.HudEditorScreen;
import net.ccbluex.liquidbounce.ui.font.managed.FontManagerFactory;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;

public class ClickGuiScreen extends WrappedGuiScreen {
    private Animation be;
    private float inputScale = 1.0F;
    private BackEaseAnimation and;
    private final IResourceLocation of;
    private QuadraticEaseOut a;
    public List<ModuleCategoryPanel> the;

    public ClickGuiScreen() {
        String text = "More".toLowerCase();

        this.of = MinecraftInstance.classProvider.createResourceLocation("" + text + "/custom_hud_icon.png");
    }

    @Override
    public void initGui() {

        boolean flag;

        if (!(!(this.the == null || (flag = ModuleCategoryFilter.be)) && !flag)) {

            this.the = new ModuleCategoryList(this);
            ModuleCategoryFilter.be = false;
        }

        ((GuiPanelBase) FontManagerFactory.the().and()).the();

        this.and = new BackEaseAnimation(400, 1.0, 2.0f);

        this.be = new BackEaseAnimation(400, 0.4000000059604645D, 2.0f);

        this.a = new QuadraticEaseOut(250, 1.0);

        Iterator iterator2 = this.the.iterator();
        while (iterator2.hasNext()) {
            ModuleCategoryPanel plan2 = (ModuleCategoryPanel) iterator2.next();

            BackEaseAnimation reach4 = this.and;

            plan2.the = reach4;

            Animation someone2 = this.be;

            plan2.and = someone2;
            plan2.the();
        }
        return;
    }

    @Override
    public void keyTyped(char c, int intValue) {
        if (intValue == 1) {
            AnimationDirection experience2 = AnimationDirection.BACKWARDS;

            this.be.be(experience2);

            ConfigScriptBrowserPanel college2 = FontManagerFactory.the().and();
            college2.of = false;

            AnimationDirection experience3 = this.be.in();

            ((Animation) this.and).be(experience3);
        }

        ((GuiPanelBase) FontManagerFactory.the().and()).keyTyped(c, intValue);

        this.the.forEach(plan2 -> plan2.keyTyped(c, intValue));
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Override
    public void drawScreen(int rawX, int rawY, float f) {
        this.inputScale = Math.max(0.05F, (float) this.be.have() + 0.6F);
        final int intValue = inputX(rawX);
        final int intValue2 = inputY(rawY);
        RenderUtilities.the(this.of, 9, ((WrappedGuiScreen) this).representedScreen.getHeight() - 41, 32, 32);
        if (ModuleCategoryFilter.be) {
            ((WrappedGuiScreen) this).initGui();
        }

        if (this.be.of()
                && ((Object)((Object) this.be.in())).equals((Object) AnimationDirection.BACKWARDS)) {
            MinecraftInstance.mc.displayGuiScreen(null);
            return;
        }

        boolean flag = FontManagerFactory.the().and().of;
        int intValue3 = !flag ? intValue : 0;
        int intValue4 = !flag ? intValue2 : 0;

        IScaledResolution iScaledResolution = LiquidBounce.INSTANCE.getWrapper().getClassProvider().createScaledResolution(MinecraftInstance.mc);

        AnimationDirection experience2 =
                RenderUtils.the(
                                (float)
                                        (((WrappedGuiScreen) this).representedScreen.getWidth()
                                                - 120),
                                (float)
                                        (((WrappedGuiScreen) this).representedScreen.getHeight()
                                                - 65),
                                75.0F,
                                25.0F,
                                intValue3,
                                intValue4)
                        ? AnimationDirection.FORWARDS
                        : AnimationDirection.BACKWARDS;

        ((Animation) this.a).be(experience2);

        int intValue5 = Math.max(0, Math.min(255, (int) (255.0D * ((Animation) this.and).have())));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);

        Animation someone4 = this.be;
        ModuleValuePanel.be = (float) (someone4.have() + 0.6000000238418579D);

        Animation someone5 = this.be;
        RenderUtils.the(
                (float) iScaledResolution.getScaledWidth() / 2.0f,
                (float) iScaledResolution.getScaledHeight() / 2.0f,
                this.inputScale,
                () -> {
                    ClickGuiScreen renderState = this;

                    Iterator iterator2 = this.the.iterator();
                    while (true) {
                        if (!iterator2.hasNext()) {
                            FontManagerFactory cleanup = FontManagerFactory.the();
                            int intValue6 = intValue5;
                            float floatValue = f;
                            int intValue7 = intValue2;
                            int intValue8 = intValue;
                            ConfigScriptBrowserPanel selectedCollege = cleanup.and();
                            ((GuiPanelBase) selectedCollege).render(intValue8, intValue7, floatValue, intValue6);
                            return;
                        }
                        ModuleCategoryPanel plan2 = (ModuleCategoryPanel) iterator2.next();
                        plan2.render(intValue3, intValue4);
                    }
                });
    }

    @Override
    public void mouseClicked(int rawX, int rawY, int intValue3) {
        if (intValue3 == 0 && rawX >= 5 && rawX <= 50 && rawY >= this.representedScreen.getHeight() - 50 && rawY <= this.representedScreen.getHeight() - 5) {
            MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(new HudEditorScreen()));
            return;
        }
        if (this.be.in() == AnimationDirection.BACKWARDS) return;
        final int intValue = inputX(rawX);
        final int intValue2 = inputY(rawY);
        boolean flag = FontManagerFactory.the().and().of;

        ((GuiPanelBase) FontManagerFactory.the().and()).mouseClicked(intValue, intValue2, intValue3);
        if (!flag) {
            this.the.forEach(
                    plan2 ->
                            ((ClickGuiElement) plan2).mouseClicked(intValue, intValue2, intValue3));
        }
    }

    @Override
    public void mouseReleased(int rawX, int rawY, int intValue3) {
        final int intValue = inputX(rawX);
        final int intValue2 = inputY(rawY);
        boolean flag = FontManagerFactory.the().and().of;

        ((GuiPanelBase) FontManagerFactory.the().and()).mouseReleased(intValue, intValue2, intValue3);
        if (!flag) {
            this.the.forEach(
                    plan2 ->
                            ((ClickGuiElement) plan2).mouseReleased(intValue, intValue2, intValue3));
        }
    }

    private int inputX(int x) {
        float center = this.representedScreen.getWidth() / 2.0F;
        return (int) Math.floor(center + (x - center) / this.inputScale);
    }

    private int inputY(int y) {
        float center = this.representedScreen.getHeight() / 2.0F;
        return (int) Math.floor(center + (y - center) / this.inputScale);
    }
}
