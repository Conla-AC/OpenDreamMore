package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.file.configs.FileConfigBase;
import net.ccbluex.liquidbounce.ui.client.hud.designer.HudEditorScreen;
import net.ccbluex.liquidbounce.ui.font.AwtGlyphFontRenderer;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class LegacyClickGuiScreen extends WrappedGuiScreen {
    public final List<ClickGuiPanelBase> panels;
    private final IResourceLocation and;
    public ClickGuiPanelRenderer panelRenderer;
    private ClickGuiPanelBase of;
    private int a;
    private int in;
    private int to;

    public LegacyClickGuiScreen() {
        this.panels = new ArrayList<ClickGuiPanelBase>();
        this.and = MinecraftInstance.classProvider.createResourceLocation("liquidbounce/custom_hud_icon.png");
        this.panelRenderer = new DefaultClickGuiPanelRenderer();

        int intValue = 5;
        for (ModuleCategory moduleCategory : ModuleCategory.values()) {
            this.panels.add(new ModuleCategoryPanel(this, moduleCategory.and(), 100, intValue, 100, 18, false, moduleCategory));
            intValue += 20;
        }
        intValue -= 64;

        this.panels.add(new TargetFilterPanel(this, "Targets", 100, intValue += 84, 100, 18, false));
    }

    @Override
    public void drawScreen(int intValue, int intValue2, float partialTicks) {
        double scale = ((ClickGUI) LiquidBounce.moduleManager.requireModule(ClickGUI.class)).scaleValue.get();
        int mouseX = (int) Math.floor(intValue / scale);
        int mouseY = (int) Math.floor((intValue2 - this.to) / scale);
        this.a = mouseX;
        this.in = mouseY;
        this.representedScreen.drawDefaultBackground();
        RenderUtilities.the(this.and, 9, this.representedScreen.getHeight() - 41, 32, 32);
        AwtGlyphFontRenderer.the.the(true);
        GL11.glPushMatrix();
        try {
            GlStateManager.func_179109_b(0.0F, this.to, 0.0F);
            GL11.glScaled(scale, scale, scale);
            for (ClickGuiPanelBase panel : this.panels) {
                panel.the(RenderUtilities.the);
                panel.the(mouseX, mouseY, partialTicks);
            }
            for (ClickGuiPanelBase panel : this.panels) {
                for (ClickGuiElement element : (List<ClickGuiElement>) panel.I()) {
                    if (element instanceof ClickGuiModuleRow && element.to() && panel.have()
                            && ((ClickGuiModuleRow) element).the(mouseX, mouseY)
                            && element.a() <= panel.of() + panel.that()) {
                        this.panelRenderer.the(mouseX, mouseY, ((ClickGuiModuleRow) element).have().getDescription());
                    }
                }
            }
            MinecraftInstance.classProvider.getGlStateManager().disableLighting();
            MinecraftInstance.functions.disableStandardItemLighting();
        } finally {
            GL11.glPopMatrix();
            AwtGlyphFontRenderer.the.the(false);
        }
        if (Mouse.hasWheel()) {
            int wheel = Mouse.getDWheel();
            boolean consumed = false;
            if (wheel != 0) {
                for (int index = this.panels.size() - 1; index >= 0; index--) {
                    if (this.panels.get(index).and(mouseX, mouseY, wheel)) {
                        consumed = true;
                        break;
                    }
                }
                if (!consumed) this.to = Math.min(0, this.to + (wheel > 0 ? 15 : -15));
            }
        }
        super.drawScreen(intValue, intValue2, partialTicks);
    }

    @Override
    public void mouseClicked(int intValue, int intValue2, int mouseButton) {
        if (mouseButton == 0 && intValue >= 5 && intValue <= 50
                && intValue2 >= this.representedScreen.getHeight() - 50 && intValue2 <= this.representedScreen.getHeight() - 5) {
            MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(new HudEditorScreen()));
            return;
        }
        double scale = ((ClickGUI) LiquidBounce.moduleManager.requireModule(ClickGUI.class)).scaleValue.get();
        int mouseX = (int) Math.floor(intValue / scale);
        int mouseY = (int) Math.floor((intValue2 - this.to) / scale);
        for (ClickGuiPanelBase panel : this.panels) panel.to = false;
        for (int index = this.panels.size() - 1; index >= 0; index--) {
            ClickGuiPanelBase panel = this.panels.get(index);
            boolean header = panel.the(mouseX, mouseY);
            boolean body = panel.have() && mouseX >= panel.and() && mouseX < panel.and() + panel.a()
                    && mouseY >= panel.of() + panel.in() && mouseY < panel.of() + panel.in() + panel.that();
            if (!panel.it() || !header && !body) continue;
            panel.the(mouseX, mouseY, mouseButton);
            if (header && mouseButton == 0) {
                panel.a = panel.and - mouseX;
                panel.in = panel.of - mouseY;
                panel.to = true;
            }
            this.panels.remove(index);
            this.panels.add(panel);
            break;
        }
        try {
            super.mouseClicked(intValue, intValue2, mouseButton);
        } catch (IOException failure) {
            throw Throwables.rethrow(failure);
        }
    }

    @Override
    public void mouseReleased(int intValue, int intValue2, int intValue3) {
        Class<ClickGUI> type = ClickGUI.class;

        double d = ((Number)((Float)((Value)((ClickGUI) Objects.requireNonNull(LiquidBounce.moduleManager.requireModule(type))).scaleValue).get())).floatValue();
        intValue = (int) ((double) intValue / d);
        intValue2 = (int) Math.floor((intValue2 - this.to) / d);

        Iterator iterator2 = this.panels.iterator();
        while (iterator2.hasNext()) {
            ((ClickGuiPanelBase) iterator2.next()).be(intValue, intValue2, intValue3);
        }
        return;
    }

    @Override
    public void updateScreen() {

        Iterator iterator2 = this.panels.iterator();
        while (iterator2.hasNext()) {

            ClickGuiPanelBase within2;

            Iterator iterator3 = (within2 = (ClickGuiPanelBase) iterator2.next()).I().iterator();
            while (iterator3.hasNext()) {

                ClickGuiElement result2;

                ClickGuiElementBase grow2;

                result2 = (ClickGuiElement) iterator3.next();
                if (result2 instanceof ClickGuiElementBase) {
                    grow2 = (ClickGuiElementBase) result2;
                    if (!grow2.the(this.a, this.in)) {
                        if (grow2.of > 0) {
                            ClickGuiElementBase grow8 = grow2;
                            int intValue2 = grow8.of - 1;
                            grow8.of = intValue2;
                        }
                    } else {
                        if (grow2.of < 7) {
                            ClickGuiElementBase grow6 = grow2;
                            int intValue = grow6.of + 1;

                            grow6.of = intValue;
                        }
                    }
                }

                if (!(result2 instanceof ClickGuiModuleRow)) continue;
                if (!((ClickGuiModuleRow) result2).have().getState()) {
                    if (((ClickGuiModuleRow) result2).a > 0) {
                        ClickGuiModuleRow open7 = (ClickGuiModuleRow) result2;
                        int intValue3 = open7.a - 20;
                        open7.a = intValue3;
                    }
                } else {
                    if (((ClickGuiModuleRow) result2).a < 255) {
                        ClickGuiModuleRow open5 = (ClickGuiModuleRow) result2;
                        int intValue4 = open5.a + 20;

                        open5.a = intValue4;
                    }
                }

                if (((ClickGuiModuleRow) result2).a > 255) {
                    ClickGuiModuleRow open10 = (ClickGuiModuleRow) result2;
                    open10.a = 255;
                }

                if (((ClickGuiModuleRow) result2).a >= 0) continue;

                ClickGuiModuleRow open12 = (ClickGuiModuleRow) result2;
                open12.a = 0;
            }
        }

        super.updateScreen();
    }

    @Override
    public void onGuiClosed() {
        FileConfigBase million2 = LiquidBounce.it.to;

        LiquidBounce.it.be(million2);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
