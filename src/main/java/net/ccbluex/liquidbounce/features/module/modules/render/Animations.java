package net.ccbluex.liquidbounce.features.module.modules.render;

import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;

@ModuleInfo(
        name = "Animations",
        description = "Blocking animations",
        category = ModuleCategory.RENDER)
public class Animations extends Module {
    public static final FloatValue the;
    public static final FloatValue be;
    public static final FloatValue and;
    public static final FloatValue of;
    public static final FloatValue a;
    public static final FloatValue in;
    public static final FloatValue to;
    public static final FloatValue have;
    public static final BoolValue it;
    public static final BoolValue I;
    public static final BoolValue that;
    public static final FloatValue recoveredField_c78dbdefa30e;
    public static final ListValue you;
    public static final FloatValue he;
    public static final FloatValue with;
    public static final FloatValue on;
    public static final IntegerValue recoveredField_ed4b503227db;
    public static final ListValue say;
    public static final ListValue recoveredField_54ad99569329;

    @Override
    public String getTag() {
        return (String) ((Value) recoveredField_54ad99569329).get();
    }

    static {
        float floatValue = -2.0F;
        the = new FloatValue("Blocking-X", 0.0f, floatValue, 2.0f);
        be = new FloatValue("Blocking-Y", 0.0f, floatValue, 2.0f);
        and = new FloatValue("Blocking-Z", 0.0f, floatValue, 2.0f);
        of = new FloatValue("Blocking-scale", 0.8F, 0.1F, 1.0f);
        a = new FloatValue("Held-X", 0.0f, floatValue, 2.0f);
        in = new FloatValue("Held-Y", 0.0f, floatValue, 2.0f);
        to = new FloatValue("Held-Z", 0.0f, floatValue, 2.0f);
        have = new FloatValue("Held-scale", 0.8F, 0.1F, 1.0f);
        it = new BoolValue("Held", true);
        I = new BoolValue("Progress", true);
        that = new BoolValue("Progress1.8", true);
        recoveredField_c78dbdefa30e = new FloatValue("Rotate-Speed", 1.0f, 0.0f, 10.0F);
        String[] stringArray = new String[] {"RotateY", "RotateXY", "Custom", "None"};

        you = new ListValue("RotateMode", stringArray, "RotateY");
        he = new FloatValue("CustomRotateXAxis", 0.0f, (-180.0F), 180.0F);
        with = new FloatValue("CustomRotateYAxis", 0.0f, (-180.0F), 180.0F);
        on = new FloatValue("CustomRotateZAxis", 0.0f, (-180.0F), 180.0F);
        recoveredField_ed4b503227db = new IntegerValue("Swing-Speed", 4, 0, 20);
        String[] stringArray2 = new String[] {"None", "Zoom", "Slide"};

        say = new ListValue("Tab-Animation", stringArray2, "Zoom");
        String[] stringArray3 = new String[] { "Old", "1.7", "WindMill", "Push", "Smooth", "SigmaOld", "BigGod", "Jello" };

        recoveredField_54ad99569329 = new ListValue("Sword", stringArray3, "1.7");
    }
}
