package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.io.Closeable;
import java.text.DecimalFormat;
import java.text.Format;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomColor;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.render.PrimitiveRenderUtils;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.ui.client.multiplayer.ServerReconnectHelper;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.utils.input.KeyCooldowns;
import net.ccbluex.liquidbounce.utils.input.KeyCooldowns$the;
import net.ccbluex.liquidbounce.utils.render.Palette;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.utils.render.shader.RainbowFontShader;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.TextValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.Session;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@HudElementInfo(the = "Text")
public final class Text extends AbstractHudElement {
    private final ListValue textColorValue;
    private final FloatValue brightnessValue;
    private final TextValue displayTextValue;
    private final IntegerValue textRValue;
    private final IntegerValue textGValue;
    private final IntegerValue textBValue;
    private final IntegerValue textR2Value;
    private final IntegerValue textG2Value;
    private final IntegerValue textB2Value;
    private final BoolValue topBlurValue;
    private final ListValue topShadowValue;
    private final FloatValue topRadiusValue;
    private final IntegerValue gidentSpeedValue;
    private final IntegerValue newRainbowOffsetValue;
    private final IntegerValue astolfoOffsetValue;
    private final IntegerValue astolfoRangeValue;
    private final IntegerValue astolfoIndexValue;
    private final FloatValue saturationValue;
    private final ListValue borderModeValue;
    private final FloatValue rainbowXValue;
    private final FloatValue but;
    private final BoolValue shadowValue;
    private final BoolValue borderValue;
    private final BoolValue slideValue;
    private final BoolValue notCharValue;
    private final IntegerValue n;
    private final IntegerValue bordAlphaValue;
    private final IntegerValue distanceValue;
    private final IntegerValue amountValue;
    private FontValue or;
    private boolean as;
    private int what;
    private long go;
    private String their;
    private String can;
    private int who;
    @NotNull private Stopwatch get;
    private boolean recoveredField_219152d0461c;
    @NotNull private static final SimpleDateFormat would;
    @NotNull private static final SimpleDateFormat her;
    @NotNull private static final DecimalFormat all;
    @NotNull private static final DecimalFormat my;
    public static final TextFormatCompanion the;

    private final String not() {
        CharSequence displayText = (CharSequence) this.displayTextValue.get();

        String displayText2;
        if (displayText.length() == 0 && !this.as) {
            displayText2 = "More | Fps:%fps% | %serverip%";
        } else {
            displayText2 = (String) this.displayTextValue.get();
        }

        return this.be(displayText2);
    }

    /*
     * WARNING - bad return control flow
     * Enabled aggressive block sorting
     */
    private final String the(String text) {
        String username;
        String text2;
        if ((MinecraftInstance.mc.getThePlayer() != null)) {
            text2 = text;
            switch (text2) {
                case "xInt":
                    {
                        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                        if (player == null) {
                            Intrinsics.throwNpe();
                        }
                        double d2 = player.getPosX();

                        return ((NumberFormat) my).format(d2);
                    }
                case "ydp":
                    {
                        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                        if (player2 != null) {
                            return String.valueOf(player2.getPosY());
                        }
                        Intrinsics.throwNpe();
                        return String.valueOf(player2.getPosY());
                    }
                case "bps":
                    {
                        return this.their;
                    }
                case "xdp":
                    {
                        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                        if (player3 != null) {
                            return String.valueOf(player3.getPosX());
                        }
                        Intrinsics.throwNpe();
                        return String.valueOf(player3.getPosX());
                    }
                case "ping":
                    {
                        IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                        if (player4 != null) {
                            return String.valueOf(EntityTargetingUtils.the(player4));
                        }
                        Intrinsics.throwNpe();
                        return String.valueOf(EntityTargetingUtils.the(player4));
                    }
                case "zdp":
                    {
                        IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                        if (player5 != null) {
                            return String.valueOf(player5.getPosZ());
                        }
                        Intrinsics.throwNpe();
                        return String.valueOf(player5.getPosZ());
                    }
                case "maxHealthInt":
                    {
                        IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                        if (player6 == null) {
                            Intrinsics.throwNpe();
                        }
                        Float f2 = Float.valueOf(player6.getMaxHealth());

                        return ((Format) my).format(f2);
                    }
                case "yawInt":
                    {
                        IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                        if (player7 == null) {
                            Intrinsics.throwNpe();
                        }
                        Float f3 = Float.valueOf(player7.getRotationYaw());

                        return ((Format) my).format(f3);
                    }
                case "pitchInt":
                    {
                        IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                        if (player8 == null) {
                            Intrinsics.throwNpe();
                        }
                        Float f4 = Float.valueOf(player8.getRotationPitch());

                        return ((Format) my).format(f4);
                    }
                case "health":
                    {
                        IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
                        if (player9 == null) {
                            Intrinsics.throwNpe();
                        }
                        Float f5 = Float.valueOf(player9.getHealth());

                        return ((Format) all).format(f5);
                    }
                case "velocity":
                    {
                        double d3;

                        IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
                        if (player10 == null) {
                            Intrinsics.throwNpe();
                        }
                        double motionX = player10.getMotionX();
                        IEntityPlayerSP player11 = MinecraftInstance.mc.getThePlayer();
                        if (player11 == null) {
                            Intrinsics.throwNpe();
                        }
                        double doubleValue = motionX * player11.getMotionX();
                        IEntityPlayerSP player12 = MinecraftInstance.mc.getThePlayer();
                        if (player12 == null) {
                            Intrinsics.throwNpe();
                        }
                        double motionZ = player12.getMotionZ();
                        IEntityPlayerSP player13 = MinecraftInstance.mc.getThePlayer();
                        if (player13 == null) {
                            Intrinsics.throwNpe();
                        }
                        double doubleValue2 = doubleValue + motionZ * player13.getMotionZ();
                        DecimalFormat decimalFormat = all;

                        double doubleValue3 = d3 = Math.sqrt(doubleValue2);

                        return ((NumberFormat) decimalFormat).format(doubleValue3);
                    }
                case "zInt":
                    {
                        IEntityPlayerSP player14 = MinecraftInstance.mc.getThePlayer();
                        if (player14 == null) {
                            Intrinsics.throwNpe();
                        }
                        if (player14 == null) {
                            Intrinsics.throwNpe();
                        }
                        double d4 = player14.getPosZ();

                        return ((NumberFormat) my).format(d4);
                    }
                case "healthInt":
                    {
                        IEntityPlayerSP player15 = MinecraftInstance.mc.getThePlayer();
                        if (player15 == null) {
                            Intrinsics.throwNpe();
                        }
                        Float f6 = Float.valueOf(player15.getHealth());

                        return ((Format) my).format(f6);
                    }
                case "yInt":
                    {
                        IEntityPlayerSP player16 = MinecraftInstance.mc.getThePlayer();
                        if (player16 == null) {
                            Intrinsics.throwNpe();
                        }
                        double d5 = player16.getPosY();

                        return ((NumberFormat) my).format(d5);
                    }
                case "yaw":
                    {
                        IEntityPlayerSP player17 = MinecraftInstance.mc.getThePlayer();
                        if (player17 == null) {
                            Intrinsics.throwNpe();
                        }
                        Float f7 = Float.valueOf(player17.getRotationYaw());

                        return ((Format) all).format(f7);
                    }
                case "onGround":
                    {
                        IEntityPlayerSP player18 = MinecraftInstance.mc.getThePlayer();
                        if (player18 != null) {
                            return String.valueOf(player18.getOnGround());
                        }
                        Intrinsics.throwNpe();
                        return String.valueOf(player18.getOnGround());
                    }
                case "x":
                    {
                        IEntityPlayerSP player22 = MinecraftInstance.mc.getThePlayer();
                        if (player22 == null) {
                            Intrinsics.throwNpe();
                        }
                        double d6 = player22.getPosX();

                        return ((NumberFormat) all).format(d6);
                    }
                case "y":
                    {
                        IEntityPlayerSP player23 = MinecraftInstance.mc.getThePlayer();
                        if (player23 == null) {
                            Intrinsics.throwNpe();
                        }
                        double d7 = player23.getPosY();

                        return ((NumberFormat) all).format(d7);
                    }
                case "z":
                    {
                        IEntityPlayerSP player24 = MinecraftInstance.mc.getThePlayer();
                        if (player24 == null) {
                            Intrinsics.throwNpe();
                        }
                        double d8 = player24.getPosZ();
                        return ((NumberFormat) all).format(d8);
                    }
                case "maxHealth":
                    {
                        IEntityPlayerSP player19 = MinecraftInstance.mc.getThePlayer();
                        if (player19 == null) {
                            Intrinsics.throwNpe();
                        }
                        Float f8 = Float.valueOf(player19.getMaxHealth());

                        return ((Format) all).format(f8);
                    }
                case "hurtTime":
                    {
                        IEntityPlayerSP player20 = MinecraftInstance.mc.getThePlayer();
                        if (player20 != null) {
                            return String.valueOf(player20.getHurtTime());
                        }
                        Intrinsics.throwNpe();
                        return String.valueOf(player20.getHurtTime());
                    }
                case "pitch":
                    {
                        IEntityPlayerSP player21 = MinecraftInstance.mc.getThePlayer();
                        if (player21 == null) {
                            Intrinsics.throwNpe();
                        }
                        Float f9 = Float.valueOf(player21.getRotationPitch());

                        return ((Format) all).format(f9);
                    }
                default:
                    {
                        if ((((((((((text2.hashCode() == 3648599)
                                                                                                || (text2.hashCode()
                                                                                                        == -1394017553))
                                                                                        || (text2.hashCode()
                                                                                                == -737639680))
                                                                                || (text2.hashCode()
                                                                                        == -259550065))
                                                                        || (text2.hashCode()
                                                                                == -1221262756))
                                                                || (text2.hashCode() == 29274099))
                                                        || (text2.hashCode() == 3678390))
                                                || (text2.hashCode() == 119407))
                                        || (text2.hashCode() == -906299168))
                                || (((((((text2.hashCode() == 119493)
                                                                                || (text2.hashCode()
                                                                                        == 118532))
                                                                        || (text2.hashCode()
                                                                                == 3441010))
                                                                || (text2.hashCode() == 120454))
                                                        || (text2.hashCode() == 1160949830))
                                                || (text2.hashCode() == 700855164))
                                        || (((text2.hashCode() == 97765))
                                                || (((text2.hashCode() == 2134260957))
                                                        || (((text2.hashCode() == 3708181))
                                                                || ((((text2.hashCode() == 120)
                                                                                        || (text2.hashCode()
                                                                                                == 121))
                                                                                || (text2.hashCode()
                                                                                        == 122))
                                                                        || ((text2.hashCode()
                                                                                == 106677056)))))))) {}
                        text2 = text;
                        switch (text2) {
                            case "date":
                                {
                                    {
                                        Long l2 = System.currentTimeMillis();

                                        username = ((Format) would).format(l2);
                                        return username;
                                    }
                                }
                            case "rcps":
                                {
                                    return String.valueOf(KeyCooldowns.be(KeyCooldowns$the.RIGHT));
                                }
                            case "clientcreator":
                                {
                                    return "CCBlueX, LvZiQiao";
                                }
                            case "clientversion":
                                {
                                    return "bv2.4";
                                }
                            case "clientName":
                                {
                                    return "More";
                                }
                            case "cps":
                                {
                                    return String.valueOf(KeyCooldowns.be(KeyCooldowns$the.LEFT));
                                }
                            case "fps":
                                {
                                    break;
                                }
                            case "lcps":
                                {
                                    return String.valueOf(KeyCooldowns.be(KeyCooldowns$the.LEFT));
                                }
                            case "mcps":
                                {
                                    return String.valueOf(KeyCooldowns.be(KeyCooldowns$the.MIDDLE));
                                }
                            case "userName":
                                {
                                    username = MinecraftInstance.mc.getSession().getUsername();
                                    return username;
                                }
                            case "clientVersion":
                                {
                                    username = "v2.4".toString();
                                    return username;
                                }
                            case "clientname":
                                {
                                    return "More";
                                }
                            case "serverip":
                                {
                                    username = ServerReconnectHelper.be();
                                    return username;
                                }
                            case "serverIp":
                                {
                                    username = ServerReconnectHelper.be();
                                    return username;
                                }
                            case "clientCreator":
                                {
                                    return "CCBlueX, LvZiQiao";
                                }
                            case "time":
                                {
                                    {
                                        Long l3 = System.currentTimeMillis();

                                        username = ((Format) her).format(l3);
                                        return username;
                                    }
                                }
                            case "username":
                                {
                                    {
                                        Session session = MinecraftInstance.mc2.func_110432_I();
                                        Intrinsics.checkExpressionValueIsNotNull(session, "");
                                        username = session.func_111285_a();
                                        return username;
                                    }
                                }
                            default:
                                {
                                    if (text2.hashCode() == 3076014
                                            || text2.hashCode() == 101609
                                            || text2.hashCode() == 3345945
                                            || text2.hashCode() == 3560141) {

                                        return null;
                                    }
                                    if (text2.hashCode() == 3494900
                                            || text2.hashCode() == 98726
                                            || text2.hashCode() == 3316154) {

                                        return null;
                                    }
                                    if (text2.hashCode() == -215825919
                                            || text2.hashCode() == -892772691
                                            || text2.hashCode() == 1102251254
                                            || text2.hashCode() == 1103204566) {

                                        return null;
                                    }
                                    if (text2.hashCode() == -266666762
                                            || text2.hashCode() == 771880589
                                            || text2.hashCode() == 1379104682
                                            || text2.hashCode() == 1379103690) {

                                        return null;
                                    }
                                    if (text2.hashCode() == 1448827361) {

                                        return null;
                                    }
                                    if (text2.hashCode() == -265713450) {

                                        return null;
                                    }
                                    break;
                                }
                        }

                        username = String.valueOf(Minecraft.func_175610_ah());
                        return username;
                    }
            }
        } else {
            text2 = text;
            switch (text2) {
                case "date":
                    {
                        {
                            Long l2 = System.currentTimeMillis();

                            username = ((Format) would).format(l2);
                            return username;
                        }
                    }
                case "rcps":
                    {
                        return String.valueOf(KeyCooldowns.be(KeyCooldowns$the.RIGHT));
                    }
                case "clientcreator":
                    {
                        return "CCBlueX, LvZiQiao";
                    }
                case "clientversion":
                    {
                        return "bv2.4";
                    }
                case "clientName":
                    {
                        return "More";
                    }
                case "cps":
                    {
                        return String.valueOf(KeyCooldowns.be(KeyCooldowns$the.LEFT));
                    }
                case "fps":
                    {
                        break;
                    }
                case "lcps":
                    {
                        return String.valueOf(KeyCooldowns.be(KeyCooldowns$the.LEFT));
                    }
                case "mcps":
                    {
                        return String.valueOf(KeyCooldowns.be(KeyCooldowns$the.MIDDLE));
                    }
                case "userName":
                    {
                        username = MinecraftInstance.mc.getSession().getUsername();
                        return username;
                    }
                case "clientVersion":
                    {
                        username = "v2.4".toString();
                        return username;
                    }
                case "clientname":
                    {
                        return "More";
                    }
                case "serverip":
                    {
                        username = ServerReconnectHelper.be();
                        return username;
                    }
                case "serverIp":
                    {
                        username = ServerReconnectHelper.be();
                        return username;
                    }
                case "clientCreator":
                    {
                        return "CCBlueX, LvZiQiao";
                    }
                case "time":
                    {
                        {
                            Long l3 = System.currentTimeMillis();

                            username = ((Format) her).format(l3);
                            return username;
                        }
                    }
                case "username":
                    {
                        {
                            Session session = MinecraftInstance.mc2.func_110432_I();
                            Intrinsics.checkExpressionValueIsNotNull(session, "");
                            username = session.func_111285_a();
                            return username;
                        }
                    }
                default:
                    {
                        if (text2.hashCode() == 3076014
                                || text2.hashCode() == 101609
                                || text2.hashCode() == 3345945
                                || text2.hashCode() == 3560141) {

                            return null;
                        }
                        if (text2.hashCode() == 3494900
                                || text2.hashCode() == 98726
                                || text2.hashCode() == 3316154) {

                            return null;
                        }
                        if (text2.hashCode() == -215825919
                                || text2.hashCode() == -892772691
                                || text2.hashCode() == 1102251254
                                || text2.hashCode() == 1103204566) {

                            return null;
                        }
                        if (text2.hashCode() == -266666762
                                || text2.hashCode() == 771880589
                                || text2.hashCode() == 1379104682
                                || text2.hashCode() == 1379103690) {

                            return null;
                        }
                        if (text2.hashCode() == 1448827361) {

                            return null;
                        }
                        if (text2.hashCode() == -265713450) {

                            return null;
                        }
                        break;
                    }
            }

            username = String.valueOf(Minecraft.func_175610_ah());
            return username;
        }
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    private final String be(String text) {
        int intValue = -1;
        StringBuilder textBuilder = new StringBuilder();
        int intValue2 = 0;
        int intValue3 = ((CharSequence) text).length();
        boolean flag = true;
        while (true) {
            String text2;
            Text oh2;
            int intValue4;
            if (!flag || (flag = false) || !true) {
                ++intValue2;
            }
            if ((intValue2 < intValue3)) {
                if ((text.charAt(intValue2) != '%')) {
                    if ((intValue != -1)) {
                        continue;
                    } else {
                        textBuilder.append(text.charAt(intValue2));
                    }
                } else {
                    if ((intValue == -1)) {
                        intValue = intValue2;
                        continue;
                    } else {
                        if ((intValue + 1 == intValue2)) {
                            {
                                int intValue7 = intValue2;
                                int intValue8 = intValue;
                                CharSequence charSequence3 = text;

                                textBuilder.append(charSequence3, intValue8, intValue7);
                            }
                            intValue = intValue2;
                            continue;
                        } else {

                            intValue4 = intValue + 1;
                            oh2 = this;

                            if (text == null) {
                                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                            }

                            text2 = text.substring(intValue4, intValue2);
                            Intrinsics.checkExpressionValueIsNotNull(text2, "");
                            String text4 = oh2.the(text2);
                            if ((text4 != null)) {
                                textBuilder.append(text4);
                                intValue = -1;
                                continue;
                            } else {
                                {
                                    int intValue7 = intValue2;
                                    int intValue8 = intValue;
                                    CharSequence charSequence3 = text;

                                    textBuilder.append(charSequence3, intValue8, intValue7);
                                }
                                intValue = intValue2;
                                continue;
                            }
                        }
                    }
                }
            } else {

                if (intValue != -1) {
                    int intValue5 = text.length();
                    int intValue6 = intValue;
                    CharSequence charSequence2 = text;

                    textBuilder.append(charSequence2, intValue6, intValue5);
                }
                String text3 = ((Object) textBuilder).toString();
                Intrinsics.checkExpressionValueIsNotNull(text3, "");
                return text3;
            }
        }
    }

    public final int recoveredMethod_de8484f47896() {
        return this.who;
    }

    public final void the(int intValue) {
        this.who = intValue;
    }

    @NotNull
    public final Stopwatch they() {
        return this.get;
    }

    public final void the(@NotNull Stopwatch evidence2) {
        Intrinsics.checkParameterIsNotNull(evidence2, "");

        this.get = evidence2;
    }

    public final boolean at() {
        return this.recoveredField_219152d0461c;
    }

    public final void be(boolean flag) {
        this.recoveredField_219152d0461c = flag;
    }

    @Override
    @Nullable
    public Border you() {
        final float intBitsToFloat = -2.0F;
        final IFontRenderer fontRenderer = (IFontRenderer) this.or.get();
        float intBitsToFloat2 = 4.5F;
        final String can = this.can;
        if (can == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        final char[] charArray = can.toCharArray();
        Intrinsics.checkExpressionValueIsNotNull(charArray, "");

        if (!(boolean) this.notCharValue.get()) {
            for (int length = charArray.length, i = 0; i < length; ++i) {
                intBitsToFloat2 += fontRenderer.getStringWidth(String.valueOf(charArray[i]));
            }
        } else {
            intBitsToFloat2 = (float) fontRenderer.getStringWidth(this.can);
        }

        if (!(boolean) this.slideValue.get()
                || MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) {
            this.can = this.not();
        } else {
            if (this.get.the(((Number) this.n.get()).intValue())) {
                if (this.who <= this.not().length() && this.recoveredField_219152d0461c) {
                    ++this.who;
                    this.get.the();
                } else {
                    if (!this.recoveredField_219152d0461c && this.who >= 0) {
                        --this.who;
                        this.get.the();
                    }
                }
            }
            if (this.who == this.not().length() && this.recoveredField_219152d0461c) {
                this.recoveredField_219152d0461c = false;
            } else {
                if (this.who == 0 && !this.recoveredField_219152d0461c) {
                    this.recoveredField_219152d0461c = true;
                }
            }
            final String not = this.not();

            final int who = this.who;

            if (not == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            final String substring = not.substring(0, who);
            Intrinsics.checkExpressionValueIsNotNull(substring, "");
            this.can = substring;
        }
        final Module be = LiquidBounce.INSTANCE.getModuleManager().getModule(HUD.class);
        if (be == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.HUD");
        }
        final HUD hud = (HUD) be;
        final int rgb = new Color(((Number) CustomColor.the.get()).intValue(), ((Number) CustomColor.be.get()).intValue(), ((Number) CustomColor.and.get()).intValue()).getRGB();
        final int rgb2 = new Color(((Number) CustomColor.of.get()).intValue(), ((Number) CustomColor.a.get()).intValue(), ((Number) CustomColor.in.get()).intValue()).getRGB();
        if (this.borderModeValue.get().equals("Top")) {
            final String s2 = (String) this.topShadowValue.get();
            switch (s2) {
                case "Basic":
                    {
                        RenderUtilities.be(-2.5F, -2.5F, (float)(fontRenderer.getStringWidth(this.can) + 2), (float) fontRenderer.getFontHeight());
                        break;
                    }
                case "Thick":
                    {
                        RenderUtilities.be(intBitsToFloat, intBitsToFloat, (float)(fontRenderer.getStringWidth(this.can) + 2), (float) fontRenderer.getFontHeight());
                        RenderUtilities.be(intBitsToFloat, intBitsToFloat, (float)(fontRenderer.getStringWidth(this.can) + 2), (float) fontRenderer.getFontHeight());
                        break;
                    }
            }

            if ((boolean) this.topBlurValue.get()) {
                GL11.glTranslated(-this.of(), -this.a(), 0.0);
                GL11.glPushMatrix();
                PrimitiveRenderUtils.the(
                        (float) this.of(),
                        (float) this.a(),
                        (float) (fontRenderer.getStringWidth(this.can) + 2),
                        (float) fontRenderer.getFontHeight(),
                        (int) ((Number) this.topRadiusValue.get()).floatValue());
                GL11.glPopMatrix();
                GL11.glTranslated(this.of(), this.a(), 0.0);
            }
            ShapeRenderer.the(
                    intBitsToFloat,
                    intBitsToFloat,
                    (float) (fontRenderer.getStringWidth(this.can) + 2),
                    (float) fontRenderer.getFontHeight(),
                    0.0f,
                    new Color(0, 0, 0, 100));
            RenderUtilities.of(-3.0D, -3.0D, fontRenderer.getStringWidth(this.can) + 2, -2.0D, rgb, rgb2);
        }
        if (this.borderModeValue.get().equals("Onetap")) {
            Gui.func_73734_a(-2, -5, fontRenderer.getStringWidth(this.can) + 2, fontRenderer.getFontHeight(), new Color(0, 0, 0, 90).getRGB());
            RenderUtilities.of(-1.0D, -2.0D, fontRenderer.getStringWidth(this.can) + 1, -4.0D, rgb, rgb2);
        }
        final String $this$equals = (String) this.textColorValue.get();
        final int rgb3 = new Color(((Number) this.textRValue.get()).intValue(), ((Number) this.textGValue.get()).intValue(), ((Number) this.textBValue.get()).intValue()).getRGB();
        final boolean equals = StringsKt__StringsJVMKt.equals($this$equals, "Rainbow", true);

        if ((boolean) this.borderValue.get()) {
            if (Intrinsics.areEqual(this.borderModeValue.get(), "Skeet")) {
                RenderUtilities.the(-4.0D, -5.2D, intBitsToFloat2, fontRenderer.getFontHeight() + 1.5D, 1.0);
                final double intBitsToFloat22 = intBitsToFloat2;
                int intValue = 0;
                final int intValue2 = ((Number) this.amountValue.get()).intValue() - 1;
                if (intValue <= intValue2) {
                    while (true) {
                        final double doubleValue = intValue / (double)((Number) this.amountValue.get()).intValue() * intBitsToFloat22;
                        final double doubleValue2 = (intValue + 1) / (double)((Number) this.amountValue.get()).intValue() * intBitsToFloat22;
                        final double doubleValue3 = -1.4D + doubleValue;
                        final double longBitsToDouble = -2.7D;
                        final double doubleValue4 = -1.4D + doubleValue2;
                        final double longBitsToDouble2 = -2.0D;
                        int rgb4;
                        if (!equals) {
                            if (StringsKt__StringsJVMKt.equals($this$equals, "Fade", true)) {
                                final Color be2 =
                                        Palette.be(
                                                new Color(
                                                        ((Number) this.textRValue.get()).intValue(),
                                                        ((Number) this.textGValue.get()).intValue(),
                                                        ((Number) this.textBValue.get()).intValue()),
                                                intValue
                                                        * ((Number) this.distanceValue.get()).intValue(),
                                                this.can.length() * 200);
                                Intrinsics.checkExpressionValueIsNotNull(be2, "");
                                rgb4 = be2.getRGB();
                            } else {
                                if (!StringsKt__StringsJVMKt.equals($this$equals, "Astolfo", true)) {
                                    if (!StringsKt__StringsJVMKt.equals($this$equals, "Gident", true)) {
                                        rgb4 =
                                                StringsKt__StringsJVMKt.equals($this$equals, "NewRainbow", true)
                                                        ? RenderUtilities.be(
                                                                intValue
                                                                        * ((Number) this.distanceValue.get()).intValue(),
                                                                ((Number) this.newRainbowOffsetValue.get()).intValue(),
                                                                ((Number) this.saturationValue.get()).floatValue(),
                                                                ((Number) this.brightnessValue.get()).floatValue())
                                                        : rgb3;
                                    } else {
                                        final Color be3 =
                                                RenderUtilities.be(
                                                        new Color(
                                                                ((Number) this.textRValue.get()).intValue(),
                                                                ((Number) this.textGValue.get()).intValue(),
                                                                ((Number) this.textBValue.get()).intValue()),
                                                        new Color(
                                                                ((Number) this.textR2Value.get()).intValue(),
                                                                ((Number) this.textG2Value.get()).intValue(),
                                                                ((Number) this.textB2Value.get()).intValue(),
                                                                1),
                                                        Math.abs(
                                                                        System.currentTimeMillis()
                                                                                        / (double)
                                                                                                ((Number) this.gidentSpeedValue.get()).intValue()
                                                                                + intValue
                                                                                        * ((Number) this.distanceValue.get()).intValue())
                                                                / 10);
                                        Intrinsics.checkExpressionValueIsNotNull(be3, "");
                                        rgb4 = be3.getRGB();
                                    }
                                } else {
                                    rgb4 =
                                            RenderUtilities.the(
                                                    intValue
                                                            * ((Number) this.distanceValue.get()).intValue(),
                                                    ((Number) this.saturationValue.get()).floatValue(),
                                                    ((Number) this.brightnessValue.get()).floatValue(),
                                                    ((Number) this.astolfoOffsetValue.get()).intValue(),
                                                    ((Number) this.astolfoIndexValue.get()).intValue(),
                                                    (float)
                                                            ((Number) this.astolfoRangeValue.get()).intValue());
                                }
                            }
                        } else {
                            rgb4 = 0;
                        }
                        int rgb5;

                        if (!StringsKt__StringsJVMKt.equals($this$equals, "Fade", true)) {
                            if (!StringsKt__StringsJVMKt.equals($this$equals, "Astolfo", true)) {
                                if (!StringsKt__StringsJVMKt.equals($this$equals, "Gident", true)) {
                                    rgb5 =
                                            StringsKt__StringsJVMKt.equals($this$equals, "NewRainbow", true)
                                                    ? RenderUtilities.be(
                                                            intValue
                                                                    * ((Number) this.distanceValue.get()).intValue(),
                                                            ((Number) this.newRainbowOffsetValue.get()).intValue(),
                                                            ((Number) this.saturationValue.get()).floatValue(),
                                                            ((Number) this.brightnessValue.get()).floatValue())
                                                    : rgb3;
                                } else {
                                    final Color be4 =
                                            RenderUtilities.be(
                                                    new Color(
                                                            ((Number) this.textRValue.get()).intValue(),
                                                            ((Number) this.textGValue.get()).intValue(),
                                                            ((Number) this.textBValue.get()).intValue()),
                                                    new Color(
                                                            ((Number) this.textR2Value.get()).intValue(),
                                                            ((Number) this.textG2Value.get()).intValue(),
                                                            ((Number) this.textB2Value.get()).intValue(),
                                                            1),
                                                    Math.abs(
                                                                    System.currentTimeMillis()
                                                                                    / (double)
                                                                                            ((Number) this.gidentSpeedValue.get()).intValue()
                                                                            + intValue
                                                                                    * ((Number) this.distanceValue.get()).intValue())
                                                            / 10);
                                    Intrinsics.checkExpressionValueIsNotNull(be4, "");
                                    rgb5 = be4.getRGB();
                                }
                            } else {
                                rgb5 =
                                        RenderUtilities.the(
                                                intValue
                                                        * ((Number) this.distanceValue.get()).intValue(),
                                                ((Number) this.saturationValue.get()).floatValue(),
                                                ((Number) this.brightnessValue.get()).floatValue(),
                                                ((Number) this.astolfoOffsetValue.get()).intValue(),
                                                ((Number) this.astolfoIndexValue.get()).intValue(),
                                                (float)
                                                        ((Number) this.astolfoRangeValue.get()).intValue());
                            }
                        } else {
                            final Color be5 =
                                    Palette.be(
                                            new Color(
                                                    ((Number) this.textRValue.get()).intValue(),
                                                    ((Number) this.textGValue.get()).intValue(),
                                                    ((Number) this.textBValue.get()).intValue()),
                                            intValue
                                                    * ((Number) this.distanceValue.get()).intValue(),
                                            this.can.length() * 200);
                            Intrinsics.checkExpressionValueIsNotNull(be5, "");
                            rgb5 = be5.getRGB();
                        }

                        RenderUtilities.of(doubleValue3, longBitsToDouble, doubleValue4, longBitsToDouble2, rgb4, rgb5);
                        if (intValue == intValue2) {
                            break;
                        }
                        ++intValue;
                    }
                }
            }
            if (Intrinsics.areEqual(this.borderModeValue.get(), "Slide")) {
                RenderUtilities.of(
                        -4.0F,
                        -4.5F,
                        intBitsToFloat2,
                        (float) fontRenderer.getFontHeight(),
                        new Color(0, 0, 0, ((Number) this.bordAlphaValue.get()).intValue()).getRGB());
                final double doubleValue5 = intBitsToFloat2 + 1;
                int intValue3 = 0;
                final int intValue4 = ((Number) this.amountValue.get()).intValue() - 1;
                if (intValue3 <= intValue4) {
                    while (true) {
                        final double doubleValue6 = intValue3 / (double)((Number) this.amountValue.get()).intValue() * doubleValue5;
                        final double doubleValue7 = (intValue3 + 1) / (double)((Number) this.amountValue.get()).intValue() * doubleValue5;
                        final double doubleValue8 = -4.0D + doubleValue6;
                        final double longBitsToDouble3 = -4.2D;
                        final double doubleValue9 = -1.0D + doubleValue7;
                        final double longBitsToDouble4 = -3.0D;
                        int rgb6;
                        if (!equals) {
                            if (!StringsKt__StringsJVMKt.equals($this$equals, "Fade", true)) {
                                if (StringsKt__StringsJVMKt.equals($this$equals, "Astolfo", true)) {
                                    rgb6 =
                                            RenderUtilities.the(
                                                    intValue3
                                                            * ((Number) this.distanceValue.get()).intValue(),
                                                    ((Number) this.saturationValue.get()).floatValue(),
                                                    ((Number) this.brightnessValue.get()).floatValue(),
                                                    ((Number) this.astolfoOffsetValue.get()).intValue(),
                                                    ((Number) this.astolfoIndexValue.get()).intValue(),
                                                    (float)
                                                            ((Number) this.astolfoRangeValue.get()).intValue());
                                } else {
                                    if (!StringsKt__StringsJVMKt.equals($this$equals, "Gident", true)) {
                                        rgb6 =
                                                StringsKt__StringsJVMKt.equals($this$equals, "NewRainbow", true)
                                                        ? RenderUtilities.be(
                                                                intValue3
                                                                        * ((Number) this.distanceValue.get()).intValue(),
                                                                ((Number) this.newRainbowOffsetValue.get()).intValue(),
                                                                ((Number) this.saturationValue.get()).floatValue(),
                                                                ((Number) this.brightnessValue.get()).floatValue())
                                                        : rgb3;
                                    } else {
                                        final Color be6 =
                                                RenderUtilities.be(
                                                        new Color(
                                                                ((Number) this.textRValue.get()).intValue(),
                                                                ((Number) this.textGValue.get()).intValue(),
                                                                ((Number) this.textBValue.get()).intValue()),
                                                        new Color(
                                                                ((Number) this.textR2Value.get()).intValue(),
                                                                ((Number) this.textG2Value.get()).intValue(),
                                                                ((Number) this.textB2Value.get()).intValue(),
                                                                1),
                                                        Math.abs(
                                                                        System.currentTimeMillis()
                                                                                        / (double)
                                                                                                ((Number) this.gidentSpeedValue.get()).intValue()
                                                                                + intValue3
                                                                                        * ((Number) this.distanceValue.get()).intValue())
                                                                / 10);
                                        Intrinsics.checkExpressionValueIsNotNull(be6, "");
                                        rgb6 = be6.getRGB();
                                    }
                                }
                            } else {
                                final Color be7 =
                                        Palette.be(
                                                new Color(
                                                        ((Number) this.textRValue.get()).intValue(),
                                                        ((Number) this.textGValue.get()).intValue(),
                                                        ((Number) this.textBValue.get()).intValue()),
                                                intValue3
                                                        * ((Number) this.distanceValue.get()).intValue(),
                                                this.can.length() * 200);
                                Intrinsics.checkExpressionValueIsNotNull(be7, "");
                                rgb6 = be7.getRGB();
                            }
                        } else {
                            rgb6 = 0;
                        }
                        int rgb7;

                        if (!StringsKt__StringsJVMKt.equals($this$equals, "Fade", true)) {
                            if (!StringsKt__StringsJVMKt.equals($this$equals, "Astolfo", true)) {
                                if (!StringsKt__StringsJVMKt.equals($this$equals, "Gident", true)) {
                                    rgb7 =
                                            StringsKt__StringsJVMKt.equals($this$equals, "NewRainbow", true)
                                                    ? RenderUtilities.be(
                                                            intValue3
                                                                    * ((Number) this.distanceValue.get()).intValue(),
                                                            ((Number) this.newRainbowOffsetValue.get()).intValue(),
                                                            ((Number) this.saturationValue.get()).floatValue(),
                                                            ((Number) this.brightnessValue.get()).floatValue())
                                                    : rgb3;
                                } else {
                                    final Color be8 =
                                            RenderUtilities.be(
                                                    new Color(
                                                            ((Number) this.textRValue.get()).intValue(),
                                                            ((Number) this.textGValue.get()).intValue(),
                                                            ((Number) this.textBValue.get()).intValue()),
                                                    new Color(
                                                            ((Number) this.textR2Value.get()).intValue(),
                                                            ((Number) this.textG2Value.get()).intValue(),
                                                            ((Number) this.textB2Value.get()).intValue(),
                                                            1),
                                                    Math.abs(
                                                                    System.currentTimeMillis()
                                                                                    / (double)
                                                                                            ((Number) this.gidentSpeedValue.get()).intValue()
                                                                            + intValue3
                                                                                    * ((Number) this.distanceValue.get()).intValue())
                                                            / 10);
                                    Intrinsics.checkExpressionValueIsNotNull(be8, "");
                                    rgb7 = be8.getRGB();
                                }
                            } else {
                                rgb7 =
                                        RenderUtilities.the(
                                                intValue3
                                                        * ((Number) this.distanceValue.get()).intValue(),
                                                ((Number) this.saturationValue.get()).floatValue(),
                                                ((Number) this.brightnessValue.get()).floatValue(),
                                                ((Number) this.astolfoOffsetValue.get()).intValue(),
                                                ((Number) this.astolfoIndexValue.get()).intValue(),
                                                (float)
                                                        ((Number) this.astolfoRangeValue.get()).intValue());
                            }
                        } else {
                            final Color be9 =
                                    Palette.be(
                                            new Color(
                                                    ((Number) this.textRValue.get()).intValue(),
                                                    ((Number) this.textGValue.get()).intValue(),
                                                    ((Number) this.textBValue.get()).intValue()),
                                            intValue3
                                                    * ((Number) this.distanceValue.get()).intValue(),
                                            this.can.length() * 200);
                            Intrinsics.checkExpressionValueIsNotNull(be9, "");
                            rgb7 = be9.getRGB();
                        }

                        RenderUtilities.of(doubleValue8, longBitsToDouble3, doubleValue9, longBitsToDouble4, rgb6, rgb7);
                        if (intValue3 == intValue4) {
                            break;
                        }
                        ++intValue3;
                    }
                }
            }
        }

        final int[] characterIndex = {0};
        if (!((Boolean) this.notCharValue.get()).booleanValue()) {
            final Closeable shader = beginTextShader(equals);
            Throwable failure = null;
            try {
                int textX = 0;
                for (char character : charArray) {
                    final boolean characterRainbow = StringsKt__StringsJVMKt.equals($this$equals, "Rainbow", true);
                    fontRenderer.drawString(
                            String.valueOf(character),
                            (float) textX,
                            0.0f,
                            textColorAt($this$equals, characterRainbow, characterIndex[0], rgb3),
                            ((Boolean) this.shadowValue.get()).booleanValue());
                    ++characterIndex[0];
                    characterIndex[0] = RangesKt___RangesKt.coerceIn(characterIndex[0], 0, this.can.length());
                    textX += fontRenderer.getStringWidth(String.valueOf(character));
                }
                if (this.as
                        && MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())
                        && this.what <= 40) {
                    fontRenderer.drawString(
                            "_",
                            intBitsToFloat2,
                            0.0f,
                            textColorAt($this$equals, equals, characterIndex[0], rgb3),
                            ((Boolean) this.shadowValue.get()).booleanValue());
                }
                final Unit unit = Unit.INSTANCE;
            } catch (Throwable error) {
                failure = error;
                throw Throwables.rethrow(error);
            } finally {
                CloseableKt.closeFinally(shader, failure);
            }
        } else {
            final boolean wholeTextRainbow = StringsKt__StringsJVMKt.equals($this$equals, "Rainbow", true);
            final Closeable shader = beginTextShader(wholeTextRainbow);
            Throwable failure = null;
            try {
                fontRenderer.drawString(
                        this.can,
                        0.0f,
                        0.0f,
                        textColorAt($this$equals, wholeTextRainbow, characterIndex[0], rgb3),
                        ((Boolean) this.shadowValue.get()).booleanValue());
                if (this.as
                        && MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())
                        && this.what <= 40) {
                    fontRenderer.drawString(
                            "_",
                            (float) fontRenderer.getStringWidth(this.can),
                            0.0f,
                            textColorAt($this$equals, wholeTextRainbow, characterIndex[0], rgb3),
                            ((Boolean) this.shadowValue.get()).booleanValue());
                }
                ++characterIndex[0];
                final Unit unit = Unit.INSTANCE;
            } catch (Throwable error) {
                failure = error;
                throw Throwables.rethrow(error);
            } finally {
                CloseableKt.closeFinally(shader, failure);
            }
        }
        if (this.as
                && !MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) {
            this.as = false;
            this.with();
        }
        return new Border(intBitsToFloat, intBitsToFloat, intBitsToFloat2, (float) fontRenderer.getFontHeight());
    }

    private Closeable beginTextShader(boolean rainbow) {
        final float shaderX = ((Number) this.rainbowXValue.get()).floatValue() != 0.0f ? 1.0f / ((Number) this.rainbowXValue.get()).floatValue() : 0.0f;
        final float shaderY = ((Number) this.but.get()).floatValue() != 0.0f ? 1.0f / ((Number) this.but.get()).floatValue() : 0.0f;
        final float shaderTime = System.currentTimeMillis() % 10000L / 10000.0F;
        if (rainbow) {
            RainbowFontShader.the.the(shaderX);
            RainbowFontShader.the.be(shaderY);
            RainbowFontShader.the.and(shaderTime);
            RainbowFontShader.the.the();
        }
        return (Closeable) RainbowFontShader.the;
    }

    private int textColorAt(String mode, boolean rainbow, int index, int customColor) {
        if (rainbow) return 0;
        if (StringsKt__StringsJVMKt.equals(mode, "Fade", true)) {
            final Color faded =
                    Palette.be(
                            new Color(((Number) this.textRValue.get()).intValue(), ((Number) this.textGValue.get()).intValue(), ((Number) this.textBValue.get()).intValue()),
                            index * 100,
                            this.can.length() * 200);
            Intrinsics.checkExpressionValueIsNotNull(faded, "");
            return faded.getRGB();
        }
        if (StringsKt__StringsJVMKt.equals(mode, "Astolfo", true)) {
            return RenderUtilities.the(
                    index * 100,
                    ((Number) this.saturationValue.get()).floatValue(),
                    ((Number) this.brightnessValue.get()).floatValue(),
                    ((Number) this.astolfoOffsetValue.get()).intValue(),
                    ((Number) this.astolfoIndexValue.get()).intValue(),
                    (float) ((Number) this.astolfoRangeValue.get()).intValue());
        }
        if (StringsKt__StringsJVMKt.equals(mode, "NewRainbow", true)) {
            return RenderUtilities.be(
                    index * 100,
                    ((Number) this.newRainbowOffsetValue.get()).intValue(),
                    ((Number) this.saturationValue.get()).floatValue(),
                    ((Number) this.brightnessValue.get()).floatValue());
        }
        if (StringsKt__StringsJVMKt.equals(mode, "Gident", true)) {
            final Color gradient =
                    RenderUtilities.be(
                            new Color(((Number) this.textRValue.get()).intValue(), ((Number) this.textGValue.get()).intValue(), ((Number) this.textBValue.get()).intValue()),
                            new Color(((Number) this.textR2Value.get()).intValue(), ((Number) this.textG2Value.get()).intValue(), ((Number) this.textB2Value.get()).intValue(), 1),
                            Math.abs(System.currentTimeMillis() / (double)((Number) this.gidentSpeedValue.get()).intValue() + index)
                                    / 10);
            Intrinsics.checkExpressionValueIsNotNull(gradient, "");
            return gradient.getRGB();
        }
        return customColor;
    }

    @Override
    public void with() {
        String displayText;

        this.what = this.what + 5;

        if (this.what > 80) {
            this.what = 0;
        }

        if (this.as) {
            displayText = (String) ((Value) this.displayTextValue).get();
        } else {
            displayText = this.not();
        }

        this.can = displayText;
    }

    @Override
    public void the(double d, double doubleValue, int intValue) {
        if (((AbstractHudElement) this).the(d, doubleValue) && intValue == 0) {
            if (System.currentTimeMillis() - this.go <= 250L) {
                this.as = true;
            }

            this.go = System.currentTimeMillis();
            return;
        }

        this.as = false;
    }

    @Override
    public void the(char character, int keyCode) {
        if (!this.as) return;
        if (!MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) return;
        if (keyCode == 14) {
            if (((CharSequence) ((Value) this.displayTextValue).get()).length() > 0) {
                Value destination = this.displayTextValue;
                String text = (String) ((Value) this.displayTextValue).get();
                int end = ((CharSequence)(String)((Value) this.displayTextValue).get()).length() - 1;
                if (text == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String shortened = text.substring(0, end);
                Intrinsics.checkExpressionValueIsNotNull(shortened, "");
                destination.set(shortened);
            }
            ((AbstractHudElement) this).with();
            return;
        }
        if (ChatAllowedCharacters.func_71566_a(character) || character == '§') {
            Value destination = this.displayTextValue;
            destination.set("" + (String) ((Value) this.displayTextValue).get() + character);
        }
        ((AbstractHudElement) this).with();
    }

    @NotNull
    public final Text the(@NotNull Color color) {
        Intrinsics.checkParameterIsNotNull(color, "");

        Integer red = color.getRed();

        ((Value) this.textRValue).set(red);

        Integer green = color.getGreen();

        ((Value) this.textGValue).set(green);

        Integer blue = color.getBlue();

        ((Value) this.textBValue).set(blue);
        return this;
    }

    public final void the(
            float f, float floatValue, float floatValue2, float floatValue3, int intValue) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);

        this.be(intValue);
        GL11.glBegin(7);
        GL11.glVertex2d(floatValue2, floatValue);
        GL11.glVertex2d(f, floatValue);
        GL11.glVertex2d(f, floatValue3);
        GL11.glVertex2d(floatValue2, floatValue3);
        GL11.glEnd();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
    }

    public final void the(
            double d, double doubleValue, double doubleValue2, double doubleValue3, int intValue) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);

        this.be(intValue);
        GL11.glBegin(7);
        GL11.glVertex2d(doubleValue2, doubleValue);
        GL11.glVertex2d(d, doubleValue);
        GL11.glVertex2d(d, doubleValue3);
        GL11.glVertex2d(doubleValue2, doubleValue3);
        GL11.glEnd();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
    }

    public final void the(int intValue, int intValue2, int intValue3, int intValue4) {
        GlStateManager.func_179131_c((float) intValue / 255.0F, (float) intValue2 / 255.0F, (float) intValue3 / 255.0F, (float) intValue4 / 255.0F);
    }

    public final void be(@NotNull Color color) {
        Intrinsics.checkParameterIsNotNull(color, "");

        GlStateManager.func_179131_c((float) color.getRed() / 255.0F, (float) color.getGreen() / 255.0F, (float) color.getBlue() / 255.0F, (float) color.getAlpha() / 255.0F);
    }

    public final void be(int intValue) {
        float f = (float) (intValue >> 24 & 0xFF) / 255.0F;

        GlStateManager.func_179131_c((float)(intValue >> 16 & 0xFF) / 255.0F, (float)(intValue >> 8 & 0xFF) / 255.0F, (float)(intValue & 0xFF) / 255.0F, f);
    }

    private static HudAnchor checkedEverything(HudAnchor value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        return value;
    }

    public Text(double d, double doubleValue, float f, @NotNull HudAnchor everything2) {
        super(d, doubleValue, f, checkedEverything(everything2));

        String[] stringArray = new String[] {"Custom", "Rainbow", "Fade", "Astolfo", "NewRainbow", "Gident"};

        this.textColorValue = new ListValue("Text-Color", stringArray, "Custom");
        this.brightnessValue = new FloatValue("Brightness", 1.0f, 0.0f, 1.0f);
        this.displayTextValue = new TextValue("DisplayText", "");
        this.textRValue = new IntegerValue("Text-R", 255, 0, 255);
        this.textGValue = new IntegerValue("Text-G", 255, 0, 255);
        this.textBValue = new IntegerValue("Text-B", 255, 0, 255);
        this.textR2Value = new IntegerValue("Text-R2", 0, 0, 255);
        this.textG2Value = new IntegerValue("Text-G2", 111, 0, 255);
        this.textB2Value = new IntegerValue("Text-B2", 255, 0, 255);
        this.topBlurValue = new BoolValue("Top-Blur", true);
        this.topShadowValue = new ListValue("Top-Shadow", new String[] {"None", "Basic", "Thick"}, "Thick");
        this.topRadiusValue = new FloatValue("Top-Radius", 4.25F, 0.0f, 10.0F);
        this.gidentSpeedValue = new IntegerValue("GidentSpeed", 100, 1, 1000);
        this.newRainbowOffsetValue = new IntegerValue("NewRainbowOffset", 1, 1, 50);
        this.astolfoOffsetValue = new IntegerValue("AstolfoOffset", 5, 1, 20);
        this.astolfoRangeValue = new IntegerValue("AstolfoRange", 109, 1, 765);
        this.astolfoIndexValue = new IntegerValue("AstolfoIndex", 109, 1, 300);
        this.saturationValue = new FloatValue("Saturation", 0.9F, 0.0f, 1.0f);
        String[] stringArray2 = new String[] {"Slide", "Skeet", "Top", "Onetap"};

        this.borderModeValue = new ListValue("Border-Mode", stringArray2, "Top");
        this.rainbowXValue = new FloatValue("Rainbow-X", (-1000.0F), (-2000.0F), 2000.0F);
        this.but = new FloatValue("Rainbow-Y", (-1000.0F), (-2000.0F), 2000.0F);
        this.shadowValue = new BoolValue("Shadow", true);
        this.borderValue = new BoolValue("Border", true);
        this.slideValue = new BoolValue("Slide", false);
        this.notCharValue = new BoolValue("NotChar", false);
        this.n = new IntegerValue("SlideDelay", 100, 0, 1000);
        this.bordAlphaValue = new IntegerValue("BordAlpha", 255, 0, 255);
        this.distanceValue = new IntegerValue("Distance", 0, 0, 400);
        this.amountValue = new IntegerValue("Amount", 25, 1, 50);
        IFontRenderer iFontRenderer = FontCatalog.it;
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "");
        this.or = new FontValue("Font", iFontRenderer);
        this.their = "";
        this.can = "";
        this.get = new Stopwatch();
        this.recoveredField_219152d0461c = true;
    }

    public Text(
            double d,
            double doubleValue,
            float f,
            HudAnchor everything2,
            int intValue,
            DefaultConstructorMarker defaultConstructorMarker) {
        this((intValue & 1) != 0 ? 10.0D : d, (intValue & 2) != 0 ? 10.0D : doubleValue, (intValue & 4) != 0 ? 1.0f : f, (intValue & 8) != 0 ? HudAnchor.the.the() : everything2);
    }

    public Text() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }

    static {
        the = new TextFormatCompanion(null);
        would = new SimpleDateFormat("yyyy-MM-dd");
        her = new SimpleDateFormat("HH:mm");
        all = new DecimalFormat("0.00");
        my = new DecimalFormat("0");
    }

    public static final SimpleDateFormat but() {
        return would;
    }

    public static final SimpleDateFormat we() {
        return her;
    }

    public static final DecimalFormat his() {
        return all;
    }

    public static final DecimalFormat from() {
        return my;
    }

    public static final TextValue the(Text oh2) {
        return oh2.displayTextValue;
    }

    public static final BoolValue be(Text oh2) {
        return oh2.shadowValue;
    }

    public static final FontValue and(Text oh2) {
        return oh2.or;
    }

    public static final void the(Text oh2, FontValue chance2) {
        oh2.or = chance2;
    }
}
