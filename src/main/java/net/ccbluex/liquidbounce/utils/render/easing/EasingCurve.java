package net.ccbluex.liquidbounce.utils.render.easing;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public enum EasingCurve {
    NONE,
    SINE,
    QUAD,
    CUBIC,
    QUART,
    QUINT,
    EXPO,
    CIRC,
    BACK,
    ELASTIC;

    private static final EasingCurve[] that;
    @NotNull private final String recoveredField_a1df59931302;

    static {
        EasingCurve[] easingCurveArray = new EasingCurve[] { NONE, SINE, QUAD, CUBIC, QUART, QUINT, EXPO, CIRC, BACK, ELASTIC };

        that = easingCurveArray;
    }

    @NotNull
    public final String the() {
        return this.recoveredField_a1df59931302;
    }

    private EasingCurve() {
        StringBuilder textBuilder = new StringBuilder();
        String text = this.name();
        byte byteValue = 0;
        int intValue = 1;
        StringBuilder textBuilder2 = textBuilder;

        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text2 = text.substring(byteValue, intValue);
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        String text3 = text2;
        byte byteValue2;
        if (text3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        text2 = text3.toUpperCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        text3 = text2;
        textBuilder = textBuilder2.append(text3);
        text = this.name();
        byteValue2 = 1;
        intValue = this.name().length();
        textBuilder2 = textBuilder;

        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        text2 = text.substring(byteValue2, intValue);
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        text3 = text2;

        if (text3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        text2 = text3.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        text3 = text2;
        this.recoveredField_a1df59931302 = textBuilder2.append(text3).toString();
    }
}
