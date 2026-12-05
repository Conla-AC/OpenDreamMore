package net.ccbluex.liquidbounce.features.module.modules.render;

import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

@ModuleInfo(name = "CustomColor", description = "CustomColor", category = ModuleCategory.RENDER)
public class CustomColor extends Module {
    public static final IntegerValue the;
    public static final IntegerValue be;
    public static final IntegerValue and;
    public static final IntegerValue of;
    public static final IntegerValue a;
    public static final IntegerValue in;
    public static final IntegerValue to;
    public static final IntegerValue have;
    public static final FloatValue it;
    public static final IntegerValue I;
    public static final BoolValue that;
    public static final BoolValue recoveredField_68e72f5d41bc;
    private float you;
    private float he;

    public CustomColor() {
        this.you = 65.0F;
        this.he = 65.0F;
    }

    @EventTarget
    public void onRender2D(Render2DEvent render2DEvent) {
        new ScaledResolution(Minecraft.func_71410_x());
    }

    static {
        the = new IntegerValue("R", 0, 0, 255);
        be = new IntegerValue("G", 255, 0, 255);
        and = new IntegerValue("B", 255, 0, 255);
        of = new IntegerValue("R2", 255, 0, 255);
        a = new IntegerValue("G2", 255, 0, 255);
        in = new IntegerValue("B2", 255, 0, 255);
        to = new IntegerValue("A", 100, 0, 255);
        have = new IntegerValue("A2", 100, 0, 255);
        it = new FloatValue("Radius", 4.5F, 0.1F, 8.0F);
        I = new IntegerValue("ColorSpeed", 100, 10, 1000);
        that = new BoolValue("Interpolate", false);
        recoveredField_68e72f5d41bc = new BoolValue("chatPosition", false);
    }
}
