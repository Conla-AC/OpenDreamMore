package net.ccbluex.liquidbounce.features.module.modules.render;

import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.TextValue;

@ModuleInfo(name = "CustomFont", description = "CustomFont", category = ModuleCategory.RENDER)
public class CustomFont extends Module {
    public static final ListValue the;
    public static final TextValue be;
    public static final IntegerValue and;
    public static final FloatValue of;

    static {
        String[] stringArray = new String[] {"LiquidBounce", "Outline", "Default", "Custom"};

        the = new ListValue("ShadowMode", stringArray, "Default");
        be = new TextValue("DisplayText", "More");
        and = new IntegerValue("FontWidth", 7, 5, 10);
        of = new FloatValue("ShadowStrengh", 0.1F, 0.1F, 1.0f);
    }
}
