package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotion;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.ccbluex.liquidbounce.ui.animation.FloatPairInterpolator;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;

@HudElementInfo(the = "NewEffects")
public final class NewEffects extends AbstractHudElement {
    private final Map<IPotion, PotionEffectEntry> be;
    @NotNull private Stopwatch and;
    private float of;
    private float a;
    private float in;
    private float to;
    private static final BoolValue blurValue;
    public static final NewEffectsCompanion the;

    @NotNull
    public final Stopwatch recoveredMethod_c1bd905fb4a9() {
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

        int amplifier = 65280;

        short shortValue = 255;
        amplifier = 474521251;

        amplifier = 1094923059;

        float floatValue = -7.32F;

        float fontHeight = FontCatalog.n.getFontHeight();

        ShapeRenderer.the(12.2F, floatValue, 100.0F, fontHeight + 5.0F, 2.0F, new Color(0, 0, 0, shortValue));

        amplifier = -2105121178;

        amplifier = -2105121178;

        ShapeRenderer.the(12.2F, -7.32F, 100.0F, this.in + 0.0F, 2.0F, new Color(0, 0, 0, shortValue));
        GlStateManager.func_179094_E();

        float floatValue2 = 0.0F;
        float floatValue3 = 0.0F;
        byte byteValue = 0;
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
                    PotionEffectEntry potionEffectEntry3 = new PotionEffectEntry(potionById, new FloatPairInterpolator(0.0F, -40.0F + byteValue), potionEffect.getAmplifier());

                    potionEffectEntry = potionEffectEntry3;
                    entries2.put(potionById, potionEffectEntry3);
                }
            } else {

                Map entries3 = this.be;
                PotionEffectEntry potionEffectEntry4 = new PotionEffectEntry(potionById, new FloatPairInterpolator(0.0F, -40.0F + byteValue), potionEffect.getAmplifier());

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

            int intValue = 0;
            int intValue2 = 0;

            try {
                intValue = Integer.parseInt(net.ccbluex.liquidbounce.utils.text.DelimitedText.splitDroppingTrailingEmpty(potionEffect.getDurationString(), ":")[0]);
                intValue2 = Integer.parseInt(net.ccbluex.liquidbounce.utils.text.DelimitedText.splitDroppingTrailingEmpty(potionEffect.getDurationString(), ":")[1]);
            } catch (Exception failure) {
                intValue = 100;
                intValue2 = 1000;
            }

            int intValue3 = intValue * 60 + intValue2;
            if (potionEffectEntry == null) {
                Intrinsics.throwNpe();
            }

            if (potionEffectEntry.and() == 0 || intValue3 > potionEffectEntry.and()) {
                potionEffectEntry.be = intValue3;
            }

            float floatValue4 = 0.0F;
            if (intValue3 >= 0.0) {
                floatValue4 = (float) ((double) intValue3 / potionEffectEntry.and() * 100.0D);
            }

            FloatPairInterpolator floatPairInterpolator = potionEffectEntry.of;
            Intrinsics.checkExpressionValueIsNotNull(potionEffectEntry.of, "");

            Math.round(floatPairInterpolator.be() / 1.4F - 7.22F);
            floatValue4 = Math.max(floatValue4, 2.0F);
            FloatPairInterpolator floatPairInterpolator2 = potionEffectEntry.of;
            float floatValue5 = byteValue;

            floatPairInterpolator2.the(0.0F, floatValue5, 0.1D);
            double doubleValue = potionEffectEntry.the();

            double doubleValue2 = 1.2F * floatValue4;

            float floatValue6 =
                    (float)
                            RenderUtilities.be(doubleValue, doubleValue2, (double)(Math.max(10.0F, Math.abs(potionEffectEntry.and - 1.2F * floatValue4) * 15.0F) * 0.3F));
            potionEffectEntry.and = floatValue6;

            int stringWidth = FontCatalog.n.getStringWidth("" + text + " " + this.the(potionEffect.getAmplifier() + 1));

            FontCatalog.n.getStringWidth("" + text + " " + this.the(potionEffect.getAmplifier() + 1));
            if (stringWidth > floatValue2) {
                floatValue2 = stringWidth;
            }

            FloatPairInterpolator floatPairInterpolator3 = potionEffectEntry.of;
            Intrinsics.checkExpressionValueIsNotNull(potionEffectEntry.of, "");

            float floatValue7 = floatPairInterpolator3.be() / 2.5F - 3.0F;
            FloatPairInterpolator floatPairInterpolator4 = potionEffectEntry.of;
            Intrinsics.checkExpressionValueIsNotNull(potionEffectEntry.of, "");

            floatValue3 = floatPairInterpolator4.be() / 2.5F - 8.0F;

            FontCatalog.n.drawString("" + text + " " + this.the(potionEffect.getAmplifier() + 1), 15.0F, -(floatValue7 - FontCatalog.n.getFontHeight()), -1);

            FontCatalog.n.drawString(potionEffect.getDurationString(), 93.0F, -(floatValue7 - 9.76F), new Color(0, 157, 0, 210).getRGB());
            byteValue -= 35;
        }

        this.have(floatValue2 * 0.98F + 42.68F);

        this.it(-floatValue3 * 1.1F + 14.63F);
        GlStateManager.func_179121_F();

        FontCatalog.from.drawString("q", 34, -2, new Color((int) shortValue, (int) shortValue, (int) shortValue).getRGB());

        FontCatalog.t.drawString("Potions", 48, -3, new Color((int) shortValue, (int) shortValue, (int) shortValue, (int) shortValue).getRGB());

        float floatValue8 = -7.32F;

        return new Border(12.2F, floatValue8, 100.0F, this.in + 2.0F);
    }

    public final void have(float f) {
        float floatValue = f - this.of;

        this.of = this.of + floatValue / (float) Math.pow(2.0f, 6.5F) * (float) RenderUtilities.the;

        if (this.and.the(2L)) {
            this.a = this.a + 1.0f;

            this.and.the();
            return;
        }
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

    public NewEffects(double d, double doubleValue, float f) {
        super(0.0, 0.0, 0.0f, null, 15, null);
        this.be = new HashMap();
        this.and = new Stopwatch();
    }

    public NewEffects(
            double d,
            double doubleValue,
            float f,
            int intValue,
            DefaultConstructorMarker defaultConstructorMarker) {
        this((intValue & 1) != 0 ? 97.0D : d, (intValue & 2) != 0 ? 141.0D : doubleValue, (intValue & 4) != 0 ? 1.0f : f);
    }

    public NewEffects() {
        this(0.0, 0.0, 0.0f, 7, null);
    }

    static {
        the = new NewEffectsCompanion(null);
        blurValue = new BoolValue("Blur", true);
    }

    public static final IExtractedFunctions his() {
        return MinecraftInstance.functions;
    }
}
