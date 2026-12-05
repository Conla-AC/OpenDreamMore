package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.ui.client.clickgui.ClickGuiValueRenderer;
import net.ccbluex.liquidbounce.ui.client.clickgui.ModuleCategorySelector;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiScreen;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.DefaultClickGuiPanelRenderer;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.LegacyClickGuiScreen;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ModuleRowRenderer;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;

@ModuleInfo(
        name = "ClickGUI",
        description = "Opens the ClickGUI.",
        category = ModuleCategory.RENDER,
        keyBind = 54,
        canEnable = false)
public class ClickGUI extends Module {
    private final ListValue have;
    private final ListValue modeValue;
    public static final ListValue the;
    public static final ListValue be;
    public static final IntegerValue and;
    public final FloatValue scaleValue;
    public final IntegerValue a;
    public final BoolValue displayValueValue;
    private static final IntegerValue I;
    private static final IntegerValue gValue;
    private static final IntegerValue bValue;
    private static final BoolValue rainbowValue;
    public static final BoolValue to;

    public ClickGUI() {
        String[] stringArray = new String[] {"LiquidBounce", "Null", "Slowly", "Astolfo"};

        this.have = new ClickGUI$StyleValue(this, "Style", stringArray, "Slowly");
        String[] stringArray2 = new String[] {"LiquidBounce", "Tenacity", "Temple", "Otc"};

        this.modeValue = new ListValue("Mode", stringArray2, "Tenacity");
        this.scaleValue = new FloatValue("Scale", 1.0f, 0.7F, 2.0f);
        this.a = new IntegerValue("MaxElements", 15, 1, 20);
        this.displayValueValue = new BoolValue("DisplayValue", false);
    }

    public static Color the() {
        Color color;

        if (!((Boolean) ((Value) ClickGUI.rainbowValue).get()).booleanValue()) {
            Integer intValue = (Integer) ((Value) I).get();

            Integer intValue2 = (Integer) ((Value) ClickGUI.gValue).get();

            Integer intValue3 = (Integer) ((Value) ClickGUI.bValue).get();

            color = new Color(((Number) intValue).intValue(), ((Number) intValue2).intValue(), ((Number) intValue3).intValue());
            return color;
        }
        color = ColorUtils.rainbow();
        return color;
    }

    public static int be() {
        int rgb;

        if (!((Boolean) ((Value) ClickGUI.rainbowValue).get()).booleanValue()) {
            Integer intValue = (Integer) ((Value) I).get();

            Integer intValue2 = (Integer) ((Value) ClickGUI.gValue).get();

            Integer intValue3 = (Integer) ((Value) ClickGUI.bValue).get();

            rgb = new Color(((Number) intValue).intValue(), ((Number) intValue2).intValue(), ((Number) intValue3).intValue()).getRGB();
            return rgb;
        }

        rgb = ColorUtils.rainbow().getRGB();
        return rgb;
    }

    @Override
    public void onEnable() {
        if ("Temple".equalsIgnoreCase((String) this.modeValue.get())) {
            throw new UnsupportedOperationException("The supplied client contains no Temple renderer. Choose LiquidBounce, Tenacity or Otc.");
        }
        if (((String) ((Value) this.modeValue).get()).equalsIgnoreCase("LiquidBounce")) {
            this.and();
            MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(LiquidBounce.with));
        }

        if (((String) ((Value) this.modeValue).get()).equalsIgnoreCase("Tenacity")) {
            MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(new ClickGuiScreen()));
        }

        if (!((String) ((Value) this.modeValue).get()).equalsIgnoreCase("Otc")) {
            return;
        }
        MinecraftInstance.mc2.func_147108_a(LiquidBounce.you);
    }

    private void and() {
        String text = ((String) this.have.get()).toLowerCase();
        int intValue;
        byte byteValue = -1;
        intValue = text.hashCode();
        switch (intValue) {
            case -703561496:
                {
                    boolean flag = text.equals("astolfo");

                    if (!flag) {
                        return;
                    }
                    byteValue = 3;
                    break;
                }
            default:
                {
                    break;
                }
            case -615955772:
                {
                    boolean flag3 = text.equals("liquidbounce");
                    boolean flag4;
                    if (!flag3) {
                        return;
                    }

                    LegacyClickGuiScreen with4 = LiquidBounce.with;
                    DefaultClickGuiPanelRenderer defaultClickGuiPanelRenderer = new DefaultClickGuiPanelRenderer();
                    with4.panelRenderer = defaultClickGuiPanelRenderer;
                    return;
                }
            case -899450034:
                {
                    byte byteValue3 = (byte) (text.equals("slowly") ? 1 : 0);
                    boolean flag6;
                    if (byteValue3 == 0) {
                        return;
                    }

                    {
                        LegacyClickGuiScreen with2 = LiquidBounce.with;
                        ClickGuiValueRenderer clickGuiValueRenderer = new ClickGuiValueRenderer();

                        with2.panelRenderer = clickGuiValueRenderer;

                        return;
                    }
                }
            case 3392903:
                {
                    boolean flag7 = text.equals("null");
                    boolean flag8;
                    if (!flag7) {
                        return;
                    }

                    {
                        LegacyClickGuiScreen with3 = LiquidBounce.with;
                        ModuleRowRenderer moduleRowRenderer = new ModuleRowRenderer();

                        with3.panelRenderer = moduleRowRenderer;

                        return;
                    }
                }
        }

        switch (byteValue ^ 514677471) {
            case 514677468:
                {
                    LegacyClickGuiScreen with = LiquidBounce.with;
                    ModuleCategorySelector moduleCategorySelector = new ModuleCategorySelector();
                    LegacyClickGuiScreen legacyClickGuiScreen = with;
                    legacyClickGuiScreen.panelRenderer = moduleCategorySelector;
                    return;
                }
            case 514677469:
                {
                    {
                        LegacyClickGuiScreen with2 = LiquidBounce.with;
                        ClickGuiValueRenderer clickGuiValueRenderer = new ClickGuiValueRenderer();

                        with2.panelRenderer = clickGuiValueRenderer;

                        return;
                    }
                }
            case 514677470:
                {
                    {
                        LegacyClickGuiScreen with3 = LiquidBounce.with;
                        ModuleRowRenderer moduleRowRenderer = new ModuleRowRenderer();

                        with3.panelRenderer = moduleRowRenderer;

                        return;
                    }
                }
            case 514677471:
                {
                    LegacyClickGuiScreen with4 = LiquidBounce.with;
                    DefaultClickGuiPanelRenderer defaultClickGuiPanelRenderer = new DefaultClickGuiPanelRenderer();
                    with4.panelRenderer = defaultClickGuiPanelRenderer;
                    return;
                }
            default:
                {
                    return;
                }
        }
    }

    @EventTarget(ignoreCondition = true)
    public void onPacket(PacketEvent packetEvent) {
        IPacket iPacket = packetEvent.getPacket();
        if (!MinecraftInstance.classProvider.isSPacketCloseWindow(iPacket)) return;
        if (!MinecraftInstance.classProvider.isClickGui(MinecraftInstance.mc.getCurrentScreen())) {
            return;
        }

        ((CancellableEvent) packetEvent).be();
    }

    public static void the(ClickGUI clickGUI) {
        clickGUI.and();
    }

    static {
        the = new ListValue("Setting Accent", new String[] {"White", "Color"}, "Color");
        be = new ListValue("Scroll Mode", new String[] {"Screen Height", "Value"}, "Value");
        and = new IntegerValue("Tab Height", 250, 100, 500);
        I = new IntegerValue("R", 0, 0, 255);
        gValue = new IntegerValue("G", 160, 0, 255);
        bValue = new IntegerValue("B", 255, 0, 255);
        rainbowValue = new BoolValue("Rainbow", false);
        to = new BoolValue("Background Accent", true);
    }
}
