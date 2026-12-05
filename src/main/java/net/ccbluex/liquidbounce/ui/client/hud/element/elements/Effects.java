package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotion;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomColor;
import net.ccbluex.liquidbounce.ui.animation.FloatPairInterpolator;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.ui.font.UiFontCatalog;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorBlendUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@HudElementInfo(the = "Effects")
public final class Effects extends AbstractHudElement {
    private final Map<IPotion, PotionEffectEntry> be;
    @NotNull private Stopwatch and;
    private float of;
    private float a;
    private float in;
    private float to;
    private static final BoolValue blurValue;
    public static final EffectsCompanion the;

    @NotNull
    public final Stopwatch recoveredMethod_5e7885386051() {
        return this.and;
    }

    public final void the(@NotNull Stopwatch evidence2) {
        Intrinsics.checkParameterIsNotNull(evidence2, "");

        this.and = evidence2;
    }

    public final float they() {
        return this.of;
    }

    public final void of(float f) {
        this.of = f;
    }

    public final float at() {
        return this.a;
    }

    public final void a(float f) {
        this.a = f;
    }

    public final float but() {
        return this.in;
    }

    public final void in(float f) {
        this.in = f;
    }

    public final float we() {
        return this.to;
    }

    public final void to(float f) {
        this.to = f;
    }

    @NotNull
    @Override
    public Border you() {

        int amplifier = -1;
        String durationString = "26";
        byte byteValue = -1;
        GlStateManager.func_179094_E();
        float stringWidth = 0.0F;
        float floatValue = 0.0F;
        float floatValue2 = 0.0F;
        byte byteValue2 = 0;

        int intValue = ((Number) CustomColor.the.get()).intValue();

        int intValue2 = ((Number) CustomColor.be.get()).intValue();

        int intValue3 = ((Number) CustomColor.and.get()).intValue();

        Number number = (Number) CustomColor.to.get();
        Color color2 = new Color(intValue, intValue2, intValue3, number.intValue());

        intValue = ((Number) CustomColor.the.get()).intValue();

        intValue2 = ((Number) CustomColor.be.get()).intValue();

        intValue3 = ((Number) CustomColor.and.get()).intValue();

        Number number2 = (Number) CustomColor.to.get();
        Color color4 = new Color(intValue, intValue2, intValue3, number2.intValue());

        intValue = ((Number) CustomColor.of.get()).intValue();

        intValue2 = ((Number) CustomColor.a.get()).intValue();

        intValue3 = ((Number) CustomColor.in.get()).intValue();

        Number number3 = (Number) CustomColor.have.get();
        Color color3 = new Color(intValue, intValue2, intValue3, number3.intValue());

        intValue = ((Number) CustomColor.of.get()).intValue();

        intValue2 = ((Number) CustomColor.a.get()).intValue();

        intValue3 = ((Number) CustomColor.in.get()).intValue();

        Number number4 = (Number) CustomColor.have.get();
        Color color = new Color(intValue, intValue2, intValue3, number4.intValue());
        Object value = Objects.requireNonNull(MinecraftInstance.mc.getThePlayer());
        if (value == null) {
            Intrinsics.throwNpe();
        }

        for (IPotionEffect potionEffect : ((IEntityPlayerSP) value).getActivePotionEffects()) {
            IPotion potionById;
            String text;
            PotionEffectEntry potionEffectEntry;

            potionById = his().getPotionById(potionEffect.getPotionID());
            text = his().formatI18n(potionById.getName());
            potionEffectEntry = null;
            if ((this.be.containsKey(potionById))) {
                Object value2 = this.be.get(potionById);
                if (value2 == null) {
                    Intrinsics.throwNpe();
                }
                if ((((PotionEffectEntry) value2).a == potionEffect.getAmplifier())) {
                    potionEffectEntry = this.be.get(potionById);
                } else {

                    Map entries2 = this.be;
                    PotionEffectEntry potionEffectEntry3 = new PotionEffectEntry(potionById, new FloatPairInterpolator(0.0F, -40.0F + byteValue2), potionEffect.getAmplifier());

                    potionEffectEntry = potionEffectEntry3;
                    entries2.put(potionById, potionEffectEntry3);
                }
            } else {

                Map entries3 = this.be;
                PotionEffectEntry potionEffectEntry4 = new PotionEffectEntry(potionById, new FloatPairInterpolator(0.0F, -40.0F + byteValue2), potionEffect.getAmplifier());

                potionEffectEntry = potionEffectEntry4;
                entries3.put(potionById, potionEffectEntry4);
            }

            boolean flag = true;
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }

            for (IPotionEffect potionEffect2 : player.getActivePotionEffects()) {
                amplifier = potionEffect2.getAmplifier();
                if (potionEffectEntry == null) {
                    Intrinsics.throwNpe();
                }

                if (amplifier == potionEffectEntry.a) {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                this.be.remove(potionById);
            }

            int intValue4 = 0;
            int intValue5 = 0;

            try {
                intValue4 = Integer.parseInt(net.ccbluex.liquidbounce.utils.text.DelimitedText.splitDroppingTrailingEmpty(potionEffect.getDurationString(), ":")[0]);
                intValue5 = Integer.parseInt(net.ccbluex.liquidbounce.utils.text.DelimitedText.splitDroppingTrailingEmpty(potionEffect.getDurationString(), ":")[1]);
            } catch (Exception failure) {
                intValue4 = 100;
                intValue5 = 1000;
            }

            intValue = -647416730;

            int intValue6 = intValue4 * 60 + intValue5;
            if (potionEffectEntry == null) {
                Intrinsics.throwNpe();
            }

            if (potionEffectEntry.and() == 0 || intValue6 > potionEffectEntry.and()) {
                potionEffectEntry.be = intValue6;
            }

            float floatValue3 = 0.0F;
            if (intValue6 >= 0.0) {
                floatValue3 = (float) ((double) intValue6 / potionEffectEntry.and() * 100.0D);
            }

            FloatPairInterpolator floatPairInterpolator = potionEffectEntry.of;
            Intrinsics.checkExpressionValueIsNotNull(potionEffectEntry.of, "");

            float floatValue4 = floatPairInterpolator.be();

            intValue = -1823213131;

            intValue = 1179695234;

            float floatValue5 = floatValue4 / 1.4F;

            intValue = 1211104755;

            intValue = -1487105635;

            int intValue7 = Math.round(floatValue5 - 7.22F);
            floatValue3 = Math.max(floatValue3, 2.0F);
            FloatPairInterpolator floatPairInterpolator2 = potionEffectEntry.of;
            float floatValue6 = byteValue2;

            floatPairInterpolator2.the(0.0F, floatValue6, 0.1D);
            double doubleValue = potionEffectEntry.the();
            double doubleValue2 = 1.2F * floatValue3;

            float floatValue7 =
                    (float)
                            RenderUtilities.be(doubleValue, doubleValue2, (double)(Math.max(10.0F, Math.abs(potionEffectEntry.and - 1.2F * floatValue3) * 15.0F) * 0.3F));
            potionEffectEntry.and = floatValue7;

            float stringWidth2 = FontCatalog.t.getStringWidth("" + text + " " + this.the(potionEffect.getAmplifier() + 1));

            stringWidth = FontCatalog.t.getStringWidth("" + text + " " + this.the(potionEffect.getAmplifier() + 1));
            if (stringWidth2 > floatValue) {
                floatValue = stringWidth2;
            }

            FloatPairInterpolator floatPairInterpolator3 = potionEffectEntry.of;
            Intrinsics.checkExpressionValueIsNotNull(potionEffectEntry.of, "");

            float floatValue8 = floatPairInterpolator3.be();

            intValue = 1200530562;

            intValue = 600265281;

            float floatValue9 = floatValue8 / 2.5F;
            FloatPairInterpolator floatPairInterpolator4 = potionEffectEntry.of;
            Intrinsics.checkExpressionValueIsNotNull(potionEffectEntry.of, "");

            float floatValue10 = floatPairInterpolator4.be() / 2.5F;

            intValue = -778977345;

            floatValue2 = floatValue10 - 8.0F;
            IFontRenderer fontRenderer = FontCatalog.t;
            durationString = "" + text + " " + this.the(potionEffect.getAmplifier() + 1);
            intValue = -1853920956;

            intValue = -1853920956;

            intValue = -1853920956;

            fontRenderer.drawString(durationString, 29.0F, -(floatValue9 - MinecraftInstance.mc.getFontRendererObj().getFontHeight()), byteValue);
            IFontRenderer fontRenderer2 = FontCatalog.t;
            durationString = potionEffect.getDurationString();

            fontRenderer2.drawString(durationString, stringWidth + 32, -(floatValue9 - 9.76F), byteValue);
            if (potionById.getHasStatusIcon()) {
                GlStateManager.func_179094_E();
                amplifier = 296075148;

                GL11.glDisable(2929);
                amplifier = -946740856;

                GL11.glEnable(3042);
                GL11.glDepthMask(false);

                durationString = "1fp4f4n";

                OpenGlHelper.func_148821_a(770, 771, 1, 0);
                GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                int statusIconIndex = potionById.getStatusIconIndex();
                MinecraftInstance.mc.getTextureManager().bindTexture(MinecraftInstance.classProvider.createResourceLocation("textures/gui/container/inventory.png"));
                GL11.glPushMatrix();

                durationString = "794973f";

                long longValue = -6071439299465707520L >>> 24484;

                int intValue8 = 22;
                double doubleValue3 = Double.longBitsToDouble(longValue ^ -34227357601948448L >>> 30210);

                intValue8 = 26957141;

                GL11.glScaled(doubleValue3, Double.longBitsToDouble(4603129180692580608L - (778598323L << 30529)), 1.0);
                GuiIngame field_71456_v = MinecraftInstance.mc2.field_71456_v;

                float floatValue11 = intValue7;
                intValue8 = 818884756;

                intValue8 = 379549929;

                float floatValue12 = floatValue11 + 15.85F;

                intValue8 = 1088568689;

                intValue8 = -2117829918;

                intValue8 = 1088568689;

                float floatValue13 = -(floatValue12 + 7.07F);

                intValue8 = statusIconIndex % 8;

                intValue8 *= 18;
                int intValue9 = 99;

                intValue9 = (byte) 99;

                intValue9 = 198 + statusIconIndex / 8 * 18;

                field_71456_v.func_175174_a(25.0F, floatValue13, intValue8, intValue9, 18, 18);
                GL11.glPopMatrix();
                GL11.glDepthMask(true);

                durationString = "-2c9jhgm";

                GL11.glDisable(3042);
                GL11.glEnable(2929);
                GlStateManager.func_179121_F();
            }

            durationString = "77";

            byteValue2 -= 35;
        }

        intValue = -561765351;
        intValue2 = -1472479672;

        this.have(floatValue * 0.98F + 42.68F);
        float floatValue14 = -floatValue2;
        intValue = -30198988;

        float floatValue15 = floatValue14 * 1.1F;

        intValue = 1381310403;

        this.it(floatValue15 + 14.63F);

        intValue = -738145115;

        ShapeRenderer.the(12.2F, -7.32F, this.of, this.in, ((Number) CustomColor.it.get()).floatValue(), ColorBlendUtils.the(color, 0.85F), color2, color3, color4);
        GlStateManager.func_179121_F();

        UiFontCatalog.and.be("Effects", 17.07D, Double.longBitsToDouble(3459699010743220306L >>> 22017 << 17219), new Color(255, 255, 255, 255).getRGB());

        return new Border(0.0F, 0.0F, 120.0F, 30.0F);
    }

    public final void have(float f) {
        float floatValue = f - this.of;

        this.of = this.of + floatValue / (float) Math.pow(2.0f, 6.5F) * (float) RenderUtilities.the;

        if (!this.and.the(2L)) {
            return;
        }

        this.a = this.a + 1.0f;

        this.and.the();
    }

    public final void it(float f) {
        float floatValue = f - this.in;

        this.in = this.in + floatValue / (float) Math.pow(2.0f, 6.5F) * (float) RenderUtilities.the;

        if (!this.and.the(2L)) {
            return;
        }

        this.to = this.to + 1.0f;

        this.and.the();
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    private final String the(int intValue) {

        int intValue2 = intValue;

        int[] nArray2 = new int[] {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};

        String[] stringArray2 = new String[] { "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I" };
        StringBuilder textBuilder = new StringBuilder();
        for (int index = 0; index < nArray2.length && intValue2 >= 0; index++) {
            while (nArray2[index] <= intValue2) {
                intValue2 -= nArray2[index];
                textBuilder.append(stringArray2[index]);
            }
        }
        String text = textBuilder.toString();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    public Effects(double d, double doubleValue, float f) {
        super(0.0, 0.0, 0.0f, null, 15, null);
        this.be = new HashMap();
        this.and = new Stopwatch();
    }

    public Effects(
            double d,
            double doubleValue,
            float f,
            int intValue,
            DefaultConstructorMarker defaultConstructorMarker) {
        this((intValue & 1) != 0 ? 97.0D : d, (intValue & 2) != 0 ? 141.0D : doubleValue, (intValue & 4) != 0 ? 1.0f : f);
    }

    public Effects() {
        this(0.0, 0.0, 0.0f, 7, null);
    }

    static {
        the = new EffectsCompanion(null);
        blurValue = new BoolValue("Blur", true);
    }

    public static final IExtractedFunctions his() {
        return MinecraftInstance.functions;
    }
}
