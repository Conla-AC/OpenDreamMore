package net.ccbluex.liquidbounce.ui.client.hud.designer;

import java.io.IOException;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.file.configs.FileConfigBase;
import net.ccbluex.liquidbounce.ui.client.hud.HUD;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.utils.Throwables;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class HudEditorScreen extends WrappedGuiScreen {
    private HudElementListWidget the;
    @Nullable private AbstractHudElement be;
    private boolean and;

    @Nullable
    public final AbstractHudElement the() {
        return this.be;
    }

    public final void the(@Nullable AbstractHudElement able2) {
        this.be = able2;
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);

        this.the =
                new HudElementListWidget(this, ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2, ((WrappedGuiScreen) this).getRepresentedScreen().getHeight() / 2);
    }

    @Override
    public void drawScreen(int intValue, int intValue2, float f) {
        LiquidBounce.INSTANCE.getHud().render(true);
        LiquidBounce.INSTANCE.getHud().handleMouseMove(intValue, intValue2);
        if (!LiquidBounce.INSTANCE.getHud().the().contains(this.be)) this.be = null;
        int wheel = Mouse.getDWheel();
        boolean panelHovered = this.the.contains(intValue, intValue2);
        this.the.the(intValue, intValue2, wheel);
        if (wheel == 0 || panelHovered) return;
        for (Object value : CollectionsKt___CollectionsKt.reversed(LiquidBounce.INSTANCE.getHud().the())) {
            AbstractHudElement element = (AbstractHudElement) value;
            if (element.the(intValue / element.be() - element.of(), intValue2 / element.be() - element.a())) {
                element.the(Math.max(0.1F, Math.min(10.0F, element.be() + (wheel > 0 ? 0.05F : -0.05F))));
                break;
            }
        }
    }

    @Override
    public void mouseClicked(int intValue, int intValue2, int intValue3) {
        this.getRepresentedScreen().superMouseClicked(intValue, intValue2, intValue3);
        if (this.the.contains(intValue, intValue2)) {
            this.the.mouseClicked(intValue, intValue2, intValue3);
            return;
        }
        this.be = null;
        this.the.the(false);
        LiquidBounce.INSTANCE.getHud().handleMouseClick(intValue, intValue2, intValue3);
        if (intValue3 != 0) return;
        for (Object value : CollectionsKt___CollectionsKt.reversed(LiquidBounce.INSTANCE.getHud().the())) {
            AbstractHudElement element = (AbstractHudElement) value;
            if (element.the(intValue / element.be() - element.of(), intValue2 / element.be() - element.a())) {
                this.be = element;
                break;
            }
        }
    }

    @Override
    public void mouseReleased(int intValue, int intValue2, int intValue3) {
        ((WrappedGuiScreen) this).getRepresentedScreen().superMouseReleased(intValue, intValue2, intValue3);

        this.the.mouseReleased(intValue3);
        LiquidBounce.INSTANCE.getHud().of();
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
        this.the.mouseReleased(0);
        LiquidBounce.INSTANCE.getHud().of();
        LiquidBounce he2 = LiquidBounce.INSTANCE;

        FileConfigBase million2 = LiquidBounce.INSTANCE.to().that;

        he2.to().be(million2);
        super.onGuiClosed();
    }

    @Override
    public void keyTyped(char c, int keyCode) {
        switch (keyCode) {
            case 1:
                {
                    AbstractHudElement able2 = null;

                    this.be = able2;

                    this.the.the(false);
                    break;
                }
            default:
                {
                    LiquidBounce.INSTANCE.getHud().handleKey(c, keyCode);
                    break;
                }
            case 211:
                {
                    if (211 != keyCode) break;

                    if (this.be == null || this.be.the().and()) break;

                    HUD hUD = LiquidBounce.INSTANCE.getHud();

                    AbstractHudElement able3 = this.be;
                    if (able3 == null) {
                        Intrinsics.throwNpe();
                    }

                    hUD.be(able3);
                }
        }
        try {
            super.keyTyped(c, keyCode);
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    public HudEditorScreen() {
        this.the = new HudElementListWidget(this, 2, 2);
    }
}
