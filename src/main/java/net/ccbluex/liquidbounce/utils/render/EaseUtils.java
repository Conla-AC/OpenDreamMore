package net.ccbluex.liquidbounce.utils.render;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.render.easing.EasingCurve;
import net.ccbluex.liquidbounce.utils.render.easing.EasingMode;
import net.ccbluex.liquidbounce.value.ListValue;
import org.apache.logging.log4j.Level;
import org.jetbrains.annotations.NotNull;

public final class EaseUtils {
    public static final EaseUtils the;

    public final double the(double d) {
        return 1.0 - Math.cos(d * 3.141592653589793D / 2.0D);
    }

    public final double be(double d) {
        return Math.sin(d * 3.141592653589793D / 2.0D);
    }

    public final double and(double d) {
        return -(Math.cos(3.141592653589793D * d) - 1.0) / 2.0D;
    }

    public final double of(double d) {
        return d * d;
    }

    public final double a(double d) {
        return 1.0 - (1.0 - d) * (1.0 - d);
    }

    public final double in(double d) {
        double doubleValue;
        if (!(d < 0.5D)) {
            doubleValue = 1.0 - Math.pow(-2.0D * d + 2.0D, 2) / 2.0D;
            return doubleValue;
        }
        doubleValue = 2.0D * d * d;
        return doubleValue;
    }

    public final double to(double d) {
        return d * d * d;
    }

    public final double have(double d) {
        return 1.0 - Math.pow(1.0 - d, 3);
    }

    public final double it(double d) {
        double doubleValue;
        if (d < 0.5D) {
            doubleValue = 4.0D * d * d * d;
            return doubleValue;
        }

        doubleValue = 1.0 - Math.pow(-2.0D * d + 2.0D, 3) / 2.0D;
        return doubleValue;
    }

    public final double I(double d) {
        return d * d * d * d;
    }

    @JvmStatic
    public static final double easeOutQuart(double d) {
        return 1.0 - Math.pow(1.0 - d, 4);
    }

    public final double recoveredMethod_a8daa3dae0a5(double d) {
        double doubleValue;
        if (!(d < 0.5D)) {
            doubleValue = 1.0 - Math.pow(-2.0D * d + 2.0D, 4) / 2.0D;
            return doubleValue;
        }
        doubleValue = 8.0D * d * d * d * d;
        return doubleValue;
    }

    public final double you(double d) {
        return d * d * d * d * d;
    }

    public final double he(double d) {
        return 1.0 - Math.pow(1.0 - d, 5);
    }

    public final double with(double d) {
        double doubleValue;
        if (d < 0.5D) {
            doubleValue = 16.0D * d * d * d * d * d;
            return doubleValue;
        }

        doubleValue = 1.0 - Math.pow(-2.0D * d + 2.0D, 5) / 2.0D;
        return doubleValue;
    }

    public final double on(double d) {
        if (d == 0.0) return 0.0;

        return Math.pow(2.0D, 10.0D * d - 10.0D);
    }

    public final double recoveredMethod_eb0e532add00(double d) {
        if (d == 1.0) return 1.0;

        return 1.0 - Math.pow(2.0D, -10.0D * d);
    }

    public final double say(double d) {
        double doubleValue;
        if (d == 0.0) {
            return 0.0;
        }
        if (d == 1.0) {
            return 1.0;
        }
        if (!(d < 0.5D)) {
            double doubleValue2 = -20.0D * d + 10.0D;
            double doubleValue3 = 2;

            doubleValue = (doubleValue3 - Math.pow(2.0D, doubleValue2)) / 2.0D;
            return doubleValue;
        }

        doubleValue = Math.pow(2.0D, 20.0D * d - 10.0D) / 2.0D;
        return doubleValue;
    }

    public final double recoveredMethod_2acdfd1fb253(double d) {
        double doubleValue = d;

        double doubleValue2 = 1.0;

        doubleValue = doubleValue2 - Math.pow(doubleValue, 2);

        doubleValue2 = Math.sqrt(doubleValue);
        return 1.0 - doubleValue2;
    }

    public final double they(double d) {
        double doubleValue = d - 1.0;

        doubleValue = 1.0 - Math.pow(doubleValue, 2);

        return Math.sqrt(doubleValue);
    }

    public final double at(double d) {
        double doubleValue;

        if (!(d < 0.5D)) {
            double doubleValue2 = -2.0D * d + (double) 2;

            doubleValue2 = 1.0 - Math.pow(doubleValue2, 2);

            doubleValue = (Math.sqrt(doubleValue2) + 1.0) / (double) 2;
            return doubleValue;
        }
        double doubleValue3 = (double) 2 * d;

        double doubleValue4 = 1.0;

        doubleValue3 = doubleValue4 - Math.pow(doubleValue3, 2);

        doubleValue4 = Math.sqrt(doubleValue3);
        doubleValue = (1.0 - doubleValue4) / (double) 2;
        return doubleValue;
    }

    public final double but(double d) {
        return (1.70158D + 1.0) * d * d * d - 1.70158D * d * d;
    }

    public final double we(double d) {
        double doubleValue = 1.70158D + 1.0;
        double doubleValue2 = d - 1.0;
        int intValue = 3;
        double doubleValue3 = doubleValue;
        double doubleValue4 = 1.0;

        double doubleValue5 = Math.pow(doubleValue2, intValue);
        double doubleValue6 = doubleValue4 + doubleValue3 * doubleValue5;
        doubleValue2 = d - 1.0;
        intValue = 2;
        doubleValue3 = 1.70158D;
        doubleValue4 = doubleValue6;

        doubleValue5 = Math.pow(doubleValue2, intValue);
        return doubleValue4 + doubleValue3 * doubleValue5;
    }

    public final double his(double d) {
        double doubleValue;

        double doubleValue2 = 1.70158D * 1.525D;
        if (!(d < 0.5D)) {
            doubleValue = (Math.pow((double) 2 * d - (double) 2, 2) * ((doubleValue2 + 1.0) * (d * (double) 2 - (double) 2) + doubleValue2) + (double) 2) / (double) 2;
            return doubleValue;
        }

        doubleValue = Math.pow((double) 2 * d, 2) * ((doubleValue2 + 1.0) * (double) 2 * d - doubleValue2) / (double) 2;
        return doubleValue;
    }

    public final double from(double d) {
        if (d == 0.0) {
            return 0.0;
        }
        if (d == 1.0) {
            return 1.0;
        }
        double doubleValue = -2.0D;

        double doubleValue2 = Math.pow(doubleValue, 10.0D * d - 10.0D);
        doubleValue = (d * 10.0D - 10.75D) * 2.0943951023931953D;

        return doubleValue2 * Math.sin(doubleValue);
    }

    public final double not(double d) {
        if (d == 0.0) return 0.0;
        if (d == 1.0) {
            return 1.0;
        }
        double doubleValue = 2.0D;

        double doubleValue2 = Math.pow(doubleValue, -10.0D * d);
        doubleValue = (d * 10.0D - 0.75D) * 2.0943951023931953D;

        return doubleValue2 * Math.sin(doubleValue) + 1.0;
    }

    public final double n(double d) {
        double doubleValue;

        if (d == 0.0) {
            return 0.0;
        }
        if (d == 1.0) {
            return 1.0;
        }
        if (d < 0.5D) {
            double doubleValue2 = 2.0D;

            double doubleValue3 = Math.pow(doubleValue2, 20.0D * d - 10.0D);
            doubleValue2 = (20.0D * d - 11.125D) * 1.3962634015954636D;

            doubleValue = -(doubleValue3 * Math.sin(doubleValue2)) / 2.0D;
            return doubleValue;
        }
        double doubleValue4 = 2.0D;

        double doubleValue5 = Math.pow(doubleValue4, -20.0D * d + 10.0D);
        doubleValue4 = (20.0D * d - 11.125D) * 1.3962634015954636D;

        doubleValue = doubleValue5 * Math.sin(doubleValue4) / 2.0D + 1.0;
        return doubleValue;
    }

    @NotNull
    public final ListValue the(@NotNull String text) {
        Collection<String> collection;
        Intrinsics.checkParameterIsNotNull(text, "");
        EasingCurve[] cover$beArray = EasingCurve.values();

        Collection collection2 = new ArrayList(cover$beArray.length);

        int length = cover$beArray.length;
        for (int i = 0; i < length; ++i) {
            EasingCurve cover$be;
            EasingCurve cover$be2 = cover$be = cover$beArray[i];
            collection = collection2;

            collection.add(((Object) ((Object) cover$be2)).toString());
        }
        collection = (List) collection2;

        String[] stringArray = collection.toArray(new String[0]);
        if (stringArray == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String text2 = ((Object) ((Object) EasingCurve.SINE)).toString();

        return new ListValue(text, stringArray, text2);
    }

    @NotNull
    public final ListValue be(@NotNull String text) {
        Collection<String> collection;
        Intrinsics.checkParameterIsNotNull(text, "");
        EasingMode[] cover$theArray = EasingMode.values();

        Collection collection2 = new ArrayList(cover$theArray.length);

        int length = cover$theArray.length;
        for (int i = 0; i < length; ++i) {
            EasingMode cover$the;
            EasingMode cover$the2 = cover$the = cover$theArray[i];
            collection = collection2;

            collection.add(((Object) ((Object) cover$the2)).toString());
        }
        collection = (List) collection2;

        String[] stringArray = collection.toArray(new String[0]);
        if (stringArray == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String text2 = ((Object) ((Object) EasingMode.FAST_AT_START)).toString();

        return new ListValue(text, stringArray, text2);
    }

    public final double the(
            @NotNull EasingCurve cover$be, @NotNull EasingMode cover$the, double d) {
        double doubleValue;
        Method method;

        Method[] methodArray;
        String text;

        Intrinsics.checkParameterIsNotNull((Object) cover$be, "");
        Intrinsics.checkParameterIsNotNull((Object) cover$the, "");
        if (cover$be == cover$be.NONE) {
            return d;
        }

        text = "ease" + cover$the.the() + cover$be.the();
        Method[] methodArray2 = this.getClass().getDeclaredMethods();
        Intrinsics.checkExpressionValueIsNotNull(methodArray2, "");
        methodArray = methodArray2;

        Method[] methodArray4 = methodArray;
        int length = methodArray4.length;
        method = null;
        for (int i = 0; i < length; ++i) {
            Method method2;

            Method method4 = method2 = methodArray4[i];
            Intrinsics.checkExpressionValueIsNotNull(method4, "");
            if (!method4.getName().equals(text)) {
                continue;
            }
            method = method2;
            break;
        }

        Method selectedMethod = method;

        if (selectedMethod == null) {
            StringBuilder textBuilder = new StringBuilder();
            String text2 = text;
            StringBuilder textBuilder2 = textBuilder.append("Cannot found easing method: ");
            ClientUtils.getLogger().log(Level.ERROR, ((Object) textBuilder2.append(text2)).toString());
            doubleValue = d;
            return doubleValue;
        }
        Object value;
        try {
            value = selectedMethod.invoke((Object) the, d);
        } catch (IllegalAccessException | InvocationTargetException exception) {
            throw Throwables.rethrow(exception);
        }
        if (value != null) {
            doubleValue = ((Number) ((Double) value)).doubleValue();
            return doubleValue;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Double");
    }

    private EaseUtils() {}

    static {
        EaseUtils easeUtils;
        the = easeUtils = new EaseUtils();
    }
}
