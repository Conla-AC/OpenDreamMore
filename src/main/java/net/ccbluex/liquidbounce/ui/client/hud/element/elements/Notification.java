package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.math.BigDecimal;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomColor;
import net.ccbluex.liquidbounce.internal.synthetic.EnumSwitchMappingsForNotificationState;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.NotificationStatus;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.render.EaseUtils;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

public final class Notification {
    private String the;
    private int be;
    private int and;
    private final float of;
    private final int a;
    @NotNull private NotificationTransition in;
    private int to;
    private float have;
    private long it;
    private long I;
    private long that;
    @NotNull private final String recoveredField_4afaa21fd2f4;
    @NotNull private final String you;
    @NotNull private final NotificationStatus he;
    private final int with;
    private final int on;

    public final int the() {
        return this.be;
    }

    public final void the(int intValue) {
        this.be = intValue;
    }

    public final int be() {
        return this.and;
    }

    public final void be(int intValue) {
        this.and = intValue;
    }

    public final float and() {
        return this.of;
    }

    public final int of() {
        return this.a;
    }

    @NotNull
    public final NotificationTransition a() {
        return this.in;
    }

    public final void the(@NotNull NotificationTransition consider2) {
        Intrinsics.checkParameterIsNotNull((Object) consider2, "");

        this.in = consider2;
    }

    public final int in() {
        return this.to;
    }

    public final void and(int intValue) {
        this.to = intValue;
    }

    public final float to() {
        return this.have;
    }

    public final void setX(float f) {
        this.have = f;
    }

    public final long have() {
        return this.it;
    }

    public final void the(long l) {
        this.it = l;
    }

    public final long it() {
        return this.I;
    }

    public final void be(long l) {
        this.I = l;
    }

    public final long I() {
        return this.that;
    }

    public final void and(long l) {
        this.that = l;
    }

    public final boolean the(
            int intValue,
            float f,
            float floatValue,
            float floatValue2,
            @NotNull Notifications market2) {
        long l;
        int intValue2;
        int intValue3;

        double d;
        intValue3 = 255;
        intValue2 = 240;
        Intrinsics.checkParameterIsNotNull(market2, "");

        ((AbstractHudElement) market2).of();

        ((AbstractHudElement) market2).a();

        int intValue4 = -(intValue + 1) * (this.a + 2);
        l = System.currentTimeMillis();

        double doubleValue = this.to;

        if (this.to != intValue4) {
            d = (double) (l - this.that) / (double) this.on;
            if (!(d > 1.0)) {
                d = EaseUtils.easeOutQuart(d);
            } else {
                this.to = intValue4;
                d = 1.0;
            }

            GL11.glTranslated(0.0, (double) (intValue4 - this.to) * d, 0.0);
        } else {
            this.that = l;
        }

        GL11.glTranslated(1.0, this.to, 0.0);

        d = (double) (l - this.I) / (double) this.on;

        NotificationTransition consider2 = this.in;
        switch (EnumSwitchMappingsForNotificationState.the[((Enum) consider2).ordinal()]) {
            case 1:
                {
                    if (d > 1.0) {
                        this.in = NotificationTransition.STAY;

                        this.I = l;
                        d = 1.0;
                    }
                    d = EaseUtils.easeOutQuart(d);

                    doubleValue += (double) (intValue4 - this.to) * d;
                    break;
                }
            case 2:
                {
                    d = 1.0;

                    if (l - this.I <= (long) this.with) {
                        break;
                    }

                    this.in = NotificationTransition.OUT;

                    this.I = l;
                    break;
                }
            case 3:
                {
                    if (d > 1.0) {
                        this.in = NotificationTransition.END;

                        this.I = l;
                        d = 2.0D;
                    }
                    double doubleValue2 = d;

                    d = 1.0 - EaseUtils.the.I(doubleValue2);
                    break;
                }
            case 4:
                {
                    return true;
                }
        }

        GL11.glTranslated((double) this.of - (double) this.of * d, 0.0, 0.0);

        GL11.glTranslatef(-this.of, 0.0f, 0.0f);

        if (this.he == NotificationStatus.SUCCESS) {
            this.the = "SUCCESS";
        } else {
            if (this.he == NotificationStatus.ERROR) {
                this.the = "ERROR";
            } else {
                if (this.he == NotificationStatus.WARNING) {
                    this.the = "WARNING";
                } else {
                    if (this.he == NotificationStatus.INFO) {
                        this.the = "INFO";
                    }
                }
            }
        }

        if (Intrinsics.areEqual(this.the, "INFO")) {
            Number number = (Number) ((Value) CustomColor.it).get();
            ShapeRenderer.the(14.0F, -2.0F, this.of - 15.0F, 28.0F, number.floatValue(), new Color(0, 0, 0, 150));
            Color color = new Color(224, 194, 30, intValue3);
            FontCatalog.you.drawString("C", 23.0F, 5.0F, color.getRGB());

            Color color2 = new Color(intValue3, intValue3, intValue3, intValue2);
            FontCatalog.recoveredField_671dcaf468e2.drawString(this.recoveredField_4afaa21fd2f4, 62.0F, 3.0F, color2.getRGB());

            String you = this.you;

            StringBuilder textBuilder = new StringBuilder().append(you);

            String text =
                    ((Object)
                                    new BigDecimal(((float) this.with - (float) this.with * ((float)(l - this.it) / ((float) this.on * 2.0f + (float) this.with))) / 1000.0F).setScale(1, 4)).toString();

            StringBuilder textBuilder2 = textBuilder.append(" (").append(text);
            Color color3 = new Color(intValue3, intValue3, intValue3, intValue3);
            FontCatalog.n.drawString(((Object) textBuilder2.append("s)")).toString(), 48.0F, 16.0F, color3.getRGB());
        }

        if (Intrinsics.areEqual(this.the, "WARNING")) {
            Number number = (Number) ((Value) CustomColor.it).get();
            ShapeRenderer.the(14.0F, -2.0F, this.of - 15.0F, 28.0F, number.floatValue(), new Color(0, 0, 0, 150));
            Color color = new Color(224, 194, 30, intValue3);
            FontCatalog.you.drawString("D", 23.0F, 5.0F, color.getRGB());

            Color color4 = new Color(intValue3, intValue3, intValue3, intValue2);
            FontCatalog.recoveredField_671dcaf468e2.drawString(this.recoveredField_4afaa21fd2f4, 62.0F, 3.0F, color4.getRGB());

            String you2 = this.you;

            StringBuilder textBuilder3 = new StringBuilder().append(you2);

            String text2 =
                    ((Object)
                                    new BigDecimal(((float) this.with - (float) this.with * ((float)(l - this.it) / ((float) this.on * 2.0f + (float) this.with))) / 1000.0F).setScale(1, 4)).toString();

            StringBuilder textBuilder4 = textBuilder3.append(" (").append(text2);
            Color color5 = new Color(intValue3, intValue3, intValue3, intValue3);
            FontCatalog.n.drawString(((Object) textBuilder4.append("s)")).toString(), 48.0F, 16.0F, color5.getRGB());
        }

        if (Intrinsics.areEqual(this.the, "SUCCESS")) {
            Number number = (Number) ((Value) CustomColor.it).get();
            ShapeRenderer.the(14.0F, -2.0F, this.of - 15.0F, 28.0F, number.floatValue(), new Color(0, 0, 0, 150));
            Color color = new Color(0, 215, 248, 200);
            FontCatalog.you.drawString("A", 23.0F, 5.0F, color.getRGB());

            Color color6 = new Color(intValue3, intValue3, intValue3, intValue2);
            FontCatalog.recoveredField_671dcaf468e2.drawString(this.recoveredField_4afaa21fd2f4, 62.0F, 3.0F, color6.getRGB());

            String you3 = this.you;

            StringBuilder textBuilder5 = new StringBuilder().append(you3);

            String text3 =
                    ((Object)
                                    new BigDecimal(((float) this.with - (float) this.with * ((float)(l - this.it) / ((float) this.on * 2.0f + (float) this.with))) / 1000.0F).setScale(1, 4)).toString();

            StringBuilder textBuilder6 = textBuilder5.append(" (").append(text3);
            Color color7 = new Color(intValue3, intValue3, intValue3, intValue3);
            FontCatalog.n.drawString(((Object) textBuilder6.append("s)")).toString(), 48.0F, 16.0F, color7.getRGB());
        }

        if (!Intrinsics.areEqual(this.the, "ERROR")) {
            return false;
        }

        Number number = (Number) ((Value) CustomColor.it).get();
        ShapeRenderer.the(14.0F, -2.0F, this.of - 15.0F, 28.0F, number.floatValue(), new Color(0, 0, 0, 150));
        Color color = new Color(206, 33, 33, intValue2);
        FontCatalog.you.drawString("B", 23.0F, 5.0F, color.getRGB());

        Color color8 = new Color(intValue3, intValue3, intValue3, intValue2);
        FontCatalog.recoveredField_671dcaf468e2.drawString(this.recoveredField_4afaa21fd2f4, 62.0F, 3.0F, color8.getRGB());

        String you4 = this.you;

        StringBuilder textBuilder7 = new StringBuilder().append(you4);

        String text4 =
                ((Object)
                                new BigDecimal(((float) this.with - (float) this.with * ((float)(l - this.it) / ((float) this.on * 2.0f + (float) this.with))) / 1000.0F).setScale(1, 4)).toString();

        StringBuilder textBuilder8 = textBuilder7.append(" (").append(text4);
        Color color9 = new Color(intValue3, intValue3, intValue3, intValue3);
        FontCatalog.n.drawString(((Object) textBuilder8.append("s)")).toString(), 48.0F, 16.0F, color9.getRGB());
        return false;
    }

    @NotNull
    public final String that() {
        return this.recoveredField_4afaa21fd2f4;
    }

    @NotNull
    public final String recoveredMethod_b4a884709053() {
        return this.you;
    }

    @NotNull
    public final NotificationStatus you() {
        return this.he;
    }

    public final int he() {
        return this.with;
    }

    public final int with() {
        return this.on;
    }

    public Notification(
            @NotNull String text,
            @NotNull String text2,
            @NotNull NotificationStatus die2,
            int intValue,
            int intValue2) {
        Intrinsics.checkParameterIsNotNull(text, "");
        Intrinsics.checkParameterIsNotNull(text2, "");
        Intrinsics.checkParameterIsNotNull((Object) die2, "");
        this.recoveredField_4afaa21fd2f4 = text;
        this.you = text2;
        this.he = die2;
        this.with = intValue;
        this.on = intValue2;

        this.be = FontCatalog.recoveredField_671dcaf468e2.getStringWidth(this.you);

        this.and = Math.max(this.be, 0);

        this.of = (float) this.and + 80.0F;
        this.a = 30;
        this.in = NotificationTransition.IN;

        this.to = -this.a;
        this.it = System.currentTimeMillis();
        this.I = System.currentTimeMillis();
        this.that = System.currentTimeMillis();
    }

    public Notification(
            String text,
            String text2,
            NotificationStatus die2,
            int intValue,
            int intValue2,
            int intValue3,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(text, text2, die2, (intValue3 & 8) != 0 ? 1000 : intValue, (intValue3 & 0x10) != 0 ? 350 : intValue2);
    }
}
