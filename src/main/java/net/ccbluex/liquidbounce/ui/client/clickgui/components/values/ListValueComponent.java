package net.ccbluex.liquidbounce.ui.client.clickgui.components.values;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.ui.animation.easing.DirectedAnimation;
import net.ccbluex.liquidbounce.ui.animation.easing.QuadraticEaseInOut;
import net.ccbluex.liquidbounce.ui.animation.layout.LayoutAnimationDirection;
import net.ccbluex.liquidbounce.ui.client.clickgui.ModuleSettingsPanel;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.RectBounds;
import net.ccbluex.liquidbounce.ui.font.UiFontCatalog;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.lwjgl.opengl.GL11;

public class ListValueComponent extends ValueComponent {
    final HUD of;
    private final DirectedAnimation a;
    private final ListValue in;
    private float to;
    private float have;
    private float it;
    private int firstVisibleOption;

    public ListValueComponent(
            ListValue listValue,
            float f,
            float floatValue,
            int intValue,
            int intValue2,
            ModuleSettingsPanel guy2) {
        super(listValue, f, floatValue, intValue, intValue2, guy2);
        Class<HUD> type = HUD.class;

        this.of = (HUD) LiquidBounce.moduleManager.requireModule(type);
        this.a = new QuadraticEaseInOut(250, 1.0, LayoutAnimationDirection.BACKWARDS);
        this.in = listValue;
    }

    @Override
    public void render(int intValue, int intValue2) {
        updateInputBounds();
        float left = this.to + 5.0F + this.be.the + 80.0F;
        float top = this.have + 17.0F + this.it + 8.0F;
        int foreground = new Color(200, 200, 200).getRGB();
        int accent = ((Number) this.of.getHudColorValue().get()).intValue();
        UiFontCatalog.that.of(this.in.getName(), this.to + 9.0F + this.be.the, top + 5.0F, foreground);
        RenderUtilities.the(left, top, 50.0F, 11.0F, 1.0F, new Color(59, 63, 72).getRGB(), 1.0F,
                this.be(intValue, intValue2) ? accent : new Color(85, 90, 96).getRGB());
        UiFontCatalog.that.of((String) this.in.get(), left + 2.0F, top + 5.0F, foreground);
        this.a.be(this.in.and ? LayoutAnimationDirection.FORWARDS : LayoutAnimationDirection.BACKWARDS);
        RenderUtilities.the(left + 43.5F, top + 5.0F, 4.0F, this.a, new Color(222, 224, 236).getRGB());
        if (!this.in.and) return;
        int count = visibleRows();
        this.firstVisibleOption = Math.max(0, Math.min(Math.max(0, this.in.getValues().length - count), this.firstVisibleOption));
        float listTop = popupTop();
        GL11.glPushMatrix();
        try {
            GL11.glTranslatef(0.0F, 0.0F, 2.0F);
            RenderUtilities.and(left, listTop, left + 50.0F, listTop + count * 11.0F, 1.0F,
                    new Color(85, 90, 96).getRGB(), new Color(59, 63, 72).getRGB());
            for (int row = 0; row < count; row++) {
                String option = this.in.getModeGet(this.firstVisibleOption + row);
                UiFontCatalog.that.of(option, left + 2.0F, listTop + 5.0F + row * 11.0F,
                        option.equals(this.in.get()) ? accent : foreground);
            }
        } finally {
            GL11.glPopMatrix();
        }
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    @Override
    public void mouseClicked(int intValue, int intValue2, int intValue3) {
        updateInputBounds();
        if ((intValue3 == 0 || intValue3 == 1) && this.be(intValue, intValue2)) {
            this.in.and = !this.in.and;
            if (this.in.and) {
                int selected = this.in.getModeListNumber((String) this.in.get());
                this.firstVisibleOption = Math.max(0, Math.min(Math.max(0, this.in.getValues().length - visibleRows()), selected));
            }
            return;
        }
        if (!this.in.and || intValue3 != 0) return;
        float left = this.to + 5.0F + this.be.the + 80.0F;
        float top = popupTop();
        if (intValue >= left && intValue < left + 50.0F && intValue2 >= top && intValue2 < top + visibleRows() * 11.0F) {
            int index = this.firstVisibleOption + (int) ((intValue2 - top) / 11.0F);
            this.in.set(this.in.getModeGet(index));
            this.in.and = false;
        }
    }

    public boolean be(int intValue, int intValue2) {
        updateInputBounds();
        float left = this.to + 5.0F + this.be.the + 80.0F;
        float top = this.have + 17.0F + this.it + 8.0F;
        return intValue >= left && intValue < left + 50.0F && intValue2 >= top && intValue2 < top + 11.0F;
    }

    @Override
    public void mouseReleased(int intValue, int intValue2, int intValue3) {}

    private void updateInputBounds() {
        this.to = LiquidBounce.INSTANCE.that().a();
        this.have = LiquidBounce.INSTANCE.that().in();
        this.it = this.be.be + this.in();
    }

    public boolean isExpanded() {
        return this.in.and;
    }

    public boolean consumeExpandedClick(int x, int y, int button) {
        if (!this.in.and) return false;
        if (button != 0 && button != 1) return false;
        mouseClicked(x, y, button);
        // Dismissing a popup must not activate the checkbox or slider underneath.
        this.in.and = false;
        return true;
    }

    private int visibleRows() {
        int desired = Math.min(8, this.in.getValues().length);
        float headerTop = this.have + 17.0F + this.it + 8.0F;
        float clipTop = LiquidBounce.INSTANCE.that().in();
        float available = Math.max(clipTop + 300.0F - headerTop - 13.0F, headerTop - 2.0F - clipTop);
        return Math.min(desired, Math.max(1, (int) (available / 11.0F)));
    }

    private float popupTop() {
        float headerTop = this.have + 17.0F + this.it + 8.0F;
        float height = visibleRows() * 11.0F;
        float clipTop = LiquidBounce.INSTANCE.that().in();
        return headerTop + 13.0F + height <= clipTop + 300.0F ? headerTop + 13.0F : headerTop - 2.0F - height;
    }

    public boolean scrollExpanded(int mouseX, int mouseY, int wheel) {
        if (!this.in.and || wheel == 0) return false;
        updateInputBounds();
        float left = this.to + 5.0F + this.be.the + 80.0F;
        float top = popupTop();
        if (mouseX < left || mouseX >= left + 50.0F || mouseY < top || mouseY >= top + visibleRows() * 11.0F) return false;
        this.firstVisibleOption = Math.max(0, Math.min(Math.max(0, this.in.getValues().length - visibleRows()),
                this.firstVisibleOption + (wheel > 0 ? -1 : 1)));
        return true;
    }
}
