package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.util.ArrayList;
import java.util.stream.Collectors;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleManager;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomColor;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.ui.font.managed.families.sf.SfFont17;
import net.ccbluex.liquidbounce.utils.animation.Interpolation;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.value.Value;
import org.lwjgl.input.Keyboard;

@HudElementInfo(the = "KeyBinds")
public class KeyBinds extends AbstractHudElement {
    public static ArrayList<Module> the;
    float be;
    int and;
    float of;

    public KeyBinds() {
        this.be = 0.0f;
        this.and = 8;
        this.of = 110.0F;
    }

    @Override
    public Border you() {
        ArrayList arrayList;

        ModuleManager moduleManager = LiquidBounce.moduleManager;
        the =
                arrayList =
                        moduleManager.getModules().stream().filter(
                                        module -> {
                                            Module module2;
                                            Module module3 = module;
                                            return module3.getKeyBind() != 0 && (module2 = module).getState();
                                        }).collect(Collectors.toCollection(ArrayList::new));

        this.and = (int) Interpolation.the(this.and, the.size() * 10 + 10, 60.0F, 0.3F);

        Float floatValue = (Float) ((Value) CustomColor.it).get();
        ShapeRenderer.the(0.0f, -2.0F, this.of, (float) this.and, ((Number) floatValue).floatValue(), new Color(0, 0, 0, 200));

        Color color = new Color(255, 255, 255, 255);
        FontCatalog.from.drawString("n", (int) (this.of / 2.0f - 28.0F), 0, color.getRGB());

        Color color2 = new Color(255, 255, 255, 255);
        SfFont17.RENDERER.the((CharSequence) "KeyBinds", (int)(this.of / 2.0f - 18.0F), 0, color2.getRGB());
        int intValue = 0;
        while (true) {
            if (intValue >= the.size()) {
                return new Border(0.0f, this.be * 18.0F + 12.0F, 176.0F, 80.0F);
            }
            Module module2 = (Module) the.get(intValue);

            Color color3 = new Color(255, 255, 255, 255);
            SfFont17.RENDERER.the((CharSequence) module2.getName(), 4, (int) module2.getKeyBindY(), color3.getRGB());

            Color color4 = new Color(255, 255, 255, 255);
            SfFont17.RENDERER.the((CharSequence) Keyboard.getKeyName(module2.getKeyBind()), 100, (int) module2.getKeyBindY(), color4.getRGB());

            float keyBindY = (int) Interpolation.the((int) module2.getKeyBindY(), 10 + intValue * 10, 60.0F, 0.3F);

            module2.setKeyBindY(keyBindY);
            ++intValue;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        the = arrayList;
    }
}
