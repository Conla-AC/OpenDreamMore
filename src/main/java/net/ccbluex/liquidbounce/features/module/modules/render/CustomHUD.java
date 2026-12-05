package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.render.PrimitiveRenderUtils;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.render.ColorBlendUtils;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.TextValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;

@ModuleInfo(name = "CustomHUD", description = "CustomHUD.", category = ModuleCategory.RENDER)
public class CustomHUD extends Module {
    public static ListValue the;
    public static final TextValue be;
    public static final BoolValue and;

    @EventTarget
    public void onRender2D(Render2DEvent render2DEvent) {
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());

        if (LiquidBounce.INSTANCE.be() != -14.0F) {
            Color color;
            LiquidBounce he3 = LiquidBounce.INSTANCE;
            LiquidBounce he4 = LiquidBounce.INSTANCE;

            Float f = (Float) ((Value) CustomColor.it).get();

            Integer intValue = (Integer) ((Value) CustomColor.of).get();

            Integer intValue2 = (Integer) ((Value) CustomColor.a).get();

            Integer intValue3 = (Integer) ((Value) CustomColor.in).get();

            Integer intValue4 = (Integer) ((Value) CustomColor.have).get();

            Integer intValue5 = (Integer) ((Value) CustomColor.the).get();

            Integer intValue6 = (Integer) ((Value) CustomColor.be).get();

            Integer intValue7 = (Integer) ((Value) CustomColor.and).get();

            Integer intValue8 = (Integer) ((Value) CustomColor.to).get();
            color = new Color(((Number) intValue5).intValue(), ((Number) intValue6).intValue(), ((Number) intValue7).intValue(), ((Number) intValue8).intValue());

            Integer intValue9 = (Integer) ((Value) CustomColor.of).get();

            Integer intValue10 = (Integer) ((Value) CustomColor.a).get();

            Integer intValue11 = (Integer) ((Value) CustomColor.in).get();

            Integer intValue12 = (Integer) ((Value) CustomColor.have).get();

            Integer intValue13 = (Integer) ((Value) CustomColor.the).get();

            Integer intValue14 = (Integer) ((Value) CustomColor.be).get();

            Integer intValue15 = (Integer) ((Value) CustomColor.and).get();

            Integer intValue16 = (Integer) ((Value) CustomColor.to).get();
            ShapeRenderer.the(
                    6.0F,
                    (float) scaledResolution.func_78328_b() - (he3.be() + 30.0F),
                    340.0F,
                    he4.be() + 10.0F,
                    ((Number) f).floatValue(),
                    ColorBlendUtils.the(
                            new Color(((Number) intValue).intValue(), ((Number) intValue2).intValue(), ((Number) intValue3).intValue(), ((Number) intValue4).intValue()),
                            0.85F),
                    color,
                    new Color(((Number) intValue9).intValue(), ((Number) intValue10).intValue(), ((Number) intValue11).intValue(), ((Number) intValue12).intValue()),
                    new Color(((Number) intValue13).intValue(), ((Number) intValue14).intValue(), ((Number) intValue15).intValue(), ((Number) intValue16).intValue()));

            if (((Boolean) ((Value) CustomBlur.the).get()).booleanValue()) {
                GL11.glTranslated(0.0, 0.0, 0.3D);
                LiquidBounce he5 = LiquidBounce.INSTANCE;
                LiquidBounce he6 = LiquidBounce.INSTANCE;

                Integer intValue17 = (Integer) ((Value) CustomBlur.be).get();
                PrimitiveRenderUtils.the(5.0F, (float) scaledResolution.func_78328_b() - (he5.be() + 32.0F), 342.0F, he6.be() + 12.0F, ((Number) intValue17).intValue());
                GL11.glTranslated(0.0, 0.0, 0.3D);
            }
        }

        if (!((String) ((Value) the).get()).equals("WaterMark")) {
            return;
        }

        String text = "More | v2.4 | Fps:" + Minecraft.func_175610_ah();

        Float f = (Float) ((Value) CustomColor.it).get();

        Integer intValue18 = (Integer) ((Value) CustomColor.of).get();

        Integer intValue19 = (Integer) ((Value) CustomColor.a).get();

        Integer intValue20 = (Integer) ((Value) CustomColor.in).get();

        Integer intValue21 = (Integer) ((Value) CustomColor.have).get();

        Integer intValue22 = (Integer) ((Value) CustomColor.the).get();

        Integer intValue23 = (Integer) ((Value) CustomColor.be).get();

        Integer intValue24 = (Integer) ((Value) CustomColor.and).get();

        Integer intValue25 = (Integer) ((Value) CustomColor.to).get();

        Integer intValue26 = (Integer) ((Value) CustomColor.of).get();

        Integer intValue27 = (Integer) ((Value) CustomColor.a).get();

        Integer intValue28 = (Integer) ((Value) CustomColor.in).get();

        Integer intValue29 = (Integer) ((Value) CustomColor.have).get();

        Integer intValue30 = (Integer) ((Value) CustomColor.the).get();

        Integer intValue31 = (Integer) ((Value) CustomColor.be).get();

        Integer intValue32 = (Integer) ((Value) CustomColor.and).get();

        Integer intValue33 = (Integer) ((Value) CustomColor.to).get();
        ShapeRenderer.the(
                3.0F,
                4.0F,
                FontCatalog.by.getStringWidth(text) + 4,
                15.0F,
                ((Number) f).floatValue(),
                ColorBlendUtils.the(
                        new Color(((Number) intValue18).intValue(), ((Number) intValue19).intValue(), ((Number) intValue20).intValue(), ((Number) intValue21).intValue()),
                        0.85F),
                new Color(((Number) intValue22).intValue(), ((Number) intValue23).intValue(), ((Number) intValue24).intValue(), ((Number) intValue25).intValue()),
                new Color(((Number) intValue26).intValue(), ((Number) intValue27).intValue(), ((Number) intValue28).intValue(), ((Number) intValue29).intValue()),
                new Color(((Number) intValue30).intValue(), ((Number) intValue31).intValue(), ((Number) intValue32).intValue(), ((Number) intValue33).intValue()));
        Color color = new Color(255, 255, 255, 255);
        FontCatalog.by.drawString(text, 5, 8, color.getRGB());
    }

    static {
        ListValue listValue;
        the = listValue = new ListValue("NameMode", new String[] {"None", "WaterMark"}, "WaterMark");
        be = new TextValue("Domain", "More");
        and = new BoolValue("ChineseScore", false);
    }
}
