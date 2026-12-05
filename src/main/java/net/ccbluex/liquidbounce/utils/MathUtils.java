package net.ccbluex.liquidbounce.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;

public final class MathUtils {
    public static final double the;
    public static final double be;
    public static final MathUtils and;

    public final double the(double d) {
        return d * 3.141592653589793D / 180.0D;
    }

    public final double getDistance(
            double d, double doubleValue, double doubleValue2, double doubleValue3) {
        double doubleValue4 = d - doubleValue2;
        double doubleValue5 = 2;

        double doubleValue6 = Math.pow(doubleValue4, doubleValue5);
        doubleValue4 = doubleValue - doubleValue3;
        doubleValue5 = 2;

        doubleValue4 = doubleValue6 + Math.pow(doubleValue4, doubleValue5);

        return Math.sqrt(doubleValue4);
    }

    @NotNull
    public final Double[] lerp(
            @NotNull Double[] doubleArray, @NotNull Double[] doubleArray2, double d) {
        Intrinsics.checkParameterIsNotNull(doubleArray, "");
        Intrinsics.checkParameterIsNotNull(doubleArray2, "");
        Double[] doubleArray3 = new Double[2];
        Double doubleValue = doubleArray[0];
        Double doubleValue2 = doubleArray2[0];
        Double doubleValue3 = doubleArray[0];
        doubleArray3[0] = ((Number) doubleValue).doubleValue() + (((Number) doubleValue2).doubleValue() - ((Number) doubleValue3).doubleValue()) * d;
        Double doubleValue4 = doubleArray[1];
        Double doubleValue5 = doubleArray2[1];
        Double doubleValue6 = doubleArray[1];
        doubleArray3[1] = ((Number) doubleValue4).doubleValue() + (((Number) doubleValue5).doubleValue() - ((Number) doubleValue6).doubleValue()) * d;
        return doubleArray3;
    }

    public final double distanceSq(@NotNull Double[] doubleArray, @NotNull Double[] doubleArray2) {
        Intrinsics.checkParameterIsNotNull(doubleArray, "");
        Intrinsics.checkParameterIsNotNull(doubleArray2, "");
        Double d = doubleArray[0];
        Double doubleValue = doubleArray2[0];
        double doubleValue2 = ((Number) d).doubleValue() - ((Number) doubleValue).doubleValue();
        int intValue = 2;

        double doubleValue3 = Math.pow(doubleValue2, intValue);
        Double doubleValue4 = doubleArray[1];
        Double doubleValue5 = doubleArray2[1];
        doubleValue2 = ((Number) doubleValue4).doubleValue() - ((Number) doubleValue5).doubleValue();
        intValue = 2;

        return doubleValue3 + Math.pow(doubleValue2, intValue);
    }

    public final double distanceToSegmentSq(
            @NotNull Double[] doubleArray,
            @NotNull Double[] doubleArray2,
            @NotNull Double[] doubleArray3) {
        Intrinsics.checkParameterIsNotNull(doubleArray, "");
        Intrinsics.checkParameterIsNotNull(doubleArray2, "");
        Intrinsics.checkParameterIsNotNull(doubleArray3, "");

        double d = this.distanceSq(doubleArray2, doubleArray3);
        if (d != 0.0) {
            Double doubleValue = doubleArray[0];
            Double doubleValue2 = doubleArray2[0];
            Double doubleValue3 = doubleArray3[0];
            Double doubleValue4 = doubleArray2[0];
            Double doubleValue5 = doubleArray[1];
            Double doubleValue6 = doubleArray2[1];
            Double doubleValue7 = doubleArray3[1];
            Double doubleValue8 = doubleArray2[1];

            return this.distanceSq(
                    doubleArray,
                    this.lerp(
                            doubleArray2,
                            doubleArray3,
                            RangesKt___RangesKt.coerceAtLeast(
                                    RangesKt___RangesKt.coerceAtMost(
                                            ((((Number) doubleValue).doubleValue()
                                                                            - ((Number) doubleValue2).doubleValue())
                                                                    * (((Number) doubleValue3).doubleValue()
                                                                            - ((Number) doubleValue4).doubleValue())
                                                            + (((Number) doubleValue5).doubleValue()
                                                                            - ((Number) doubleValue6).doubleValue())
                                                                    * (((Number) doubleValue7).doubleValue()
                                                                            - ((Number) doubleValue8).doubleValue()))
                                                    / d,
                                            1.0),
                                    0.0)));
        }

        return this.distanceSq(doubleArray, doubleArray2);
    }

    @JvmStatic
    public static final double roundToHalf(double d) {
        return (double) Math.round(d * 2.0D) / 2.0D;
    }

    @JvmStatic
    public static final double roundToPlace(double d, int intValue) {
        if (intValue < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        BigDecimal bigDecimal = new BigDecimal(d);

        BigDecimal bigDecimal3 = bigDecimal.setScale(intValue, RoundingMode.HALF_UP);
        Intrinsics.checkExpressionValueIsNotNull(bigDecimal3, "");

        return ((Number) (bigDecimal = bigDecimal3)).doubleValue();
    }

    @JvmStatic
    public static final double round(double d, double doubleValue) {
        double doubleValue2;
        if (doubleValue == 0.0) {
            doubleValue2 = d;
            return doubleValue2;
        }
        if (doubleValue == 1.0) {
            doubleValue2 = Math.round(d);
            return doubleValue2;
        }
        double doubleValue3 = doubleValue / 2.0D;
        double doubleValue4 = Math.floor(d / doubleValue) * doubleValue;
        if (!(d >= doubleValue4 + doubleValue3)) {
            doubleValue2 = ((Number) new BigDecimal(doubleValue4)).doubleValue();
            return doubleValue2;
        }

        doubleValue2 = ((Number) new BigDecimal(Math.ceil(d / doubleValue) * doubleValue)).doubleValue();
        return doubleValue2;
    }

    public final boolean inRange(float f, float floatValue, float floatValue2) {
        float floatValue3 = floatValue - floatValue2;
        float floatValue4 = floatValue + floatValue2;

        if (!(f >= floatValue3)) return false;
        return f <= floatValue4;
    }

    public final boolean inRange(int intValue, int intValue2, int intValue3) {
        if (intValue2 - intValue3 <= intValue) {
            return intValue2 + intValue3 >= intValue;
        }
        return false;
    }

    public final boolean inRange(double d, double doubleValue, double doubleValue2) {
        double doubleValue3 = doubleValue - doubleValue2;
        double doubleValue4 = doubleValue + doubleValue2;

        if (!(d >= doubleValue3)) return false;
        return d <= doubleValue4;
    }

    @JvmStatic
    @NotNull
    public static final Double[] calcCurvePoint(@NotNull Double[][] doubleArray, double d) {
        Double[] doubleArray2;
        Intrinsics.checkParameterIsNotNull(doubleArray, "");
        int index;
        List list = new ArrayList();
        int length = ((Object[]) doubleArray).length - 1;
        for (index = 0; index < length; index += 32) {
            Double[] doubleArray3 = doubleArray[index + 1];
            Double[] doubleArray4 = doubleArray[index];

            list.add(and.lerp(doubleArray4, doubleArray3, d));
            index -= 31;
        }
        if (list.size() == 1) {
            doubleArray2 = (Double[]) list.get(0);
            return doubleArray2;
        }
        Collection collection = list;

        Double[][] TArray = (Double[][]) collection.toArray(new Double[0][]);
        if (TArray == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        doubleArray2 = MathUtils.calcCurvePoint((Double[][]) TArray, d);
        return doubleArray2;
    }

    @JvmStatic
    @NotNull
    public static final Double[][] getPointsOnCurve(@NotNull Double[][] doubleArray, int intValue) {
        Intrinsics.checkParameterIsNotNull(doubleArray, "");
        int intValue2;
        List list = new ArrayList();

        for (intValue2 = 0; intValue2 < intValue; ++intValue2) {
            list.add(MathUtils.calcCurvePoint(doubleArray, (double) intValue2 / ((double) intValue - 1.0)));
        }
        Collection collection = list;

        Double[][] TArray = (Double[][]) collection.toArray(new Double[0][]);
        if (TArray == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        return (Double[][]) TArray;
    }

    public final double and(double d) {
        return d * 0.017453292519943295D;
    }

    public final double of(double d) {
        return d * 57.29577951308232D;
    }

    public final float gaussian(int intValue, float f) {
        float floatValue = f * f * 2.0F;
        float floatValue2 = 3.1415927F * floatValue;
        float floatValue3 = 1.0f;

        float floatValue4 = (float) Math.sqrt(floatValue2);
        floatValue2 = (float) (-(intValue * intValue)) / floatValue;
        floatValue3 /= floatValue4;

        floatValue4 = (float) Math.exp(floatValue2);
        return floatValue3 * floatValue4;
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Double[][] simplifyPoints(
            @NotNull Double[][] doubleArray,
            double d,
            int index,
            int intValue,
            @NotNull List list) {
        Intrinsics.checkParameterIsNotNull(doubleArray, "");
        Intrinsics.checkParameterIsNotNull(list, "");
        Double[] doubleArray2 = doubleArray[index];
        Double[] doubleArray3 = doubleArray[intValue - 1];
        double doubleValue = 0.0;
        int intValue2 = 1;
        int intValue3 = intValue - 1;
        for (int i = index + 1; i < intValue3; ++i) {
            double doubleValue2 = and.distanceToSegmentSq(doubleArray[i], doubleArray2, doubleArray3);
            if (!(doubleValue2 > doubleValue)) continue;
            doubleValue = doubleValue2;
            intValue2 = i;
        }
        if (Math.sqrt(doubleValue) > d) {
            MathUtils.simplifyPoints(doubleArray, d, index, intValue2 + 1, list);
            MathUtils.simplifyPoints(doubleArray, d, intValue2, intValue, list);
        } else {
            list.add(doubleArray2);
            list.add(doubleArray3);
        }
        Collection collection = list;

        Double[][] TArray = (Double[][]) collection.toArray(new Double[0][]);
        if (TArray == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        return (Double[][]) TArray;
    }

    public static Double[][] the(
            Double[][] doubleArray,
            double d,
            int intValue,
            int length,
            List list,
            int intValue2,
            Object value) {
        if ((intValue2 & 4) != 0) {
            intValue = 0;
        }
        if ((intValue2 & 8) != 0) {
            length = ((Object[]) doubleArray).length;
        }
        if ((intValue2 & 0x10) != 0) {
            list = new ArrayList();
        }
        return MathUtils.simplifyPoints(doubleArray, d, intValue, length, list);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Double[][] simplifyPoints(
            @NotNull Double[][] doubleArray, double d, int intValue, int intValue2) {
        return MathUtils.the(doubleArray, d, intValue, intValue2, null, 16, null);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Double[][] simplifyPoints(
            @NotNull Double[][] doubleArray, double d, int intValue) {
        return MathUtils.the(doubleArray, d, intValue, 0, null, 24, null);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Double[][] simplifyPoints(@NotNull Double[][] doubleArray, double d) {
        return MathUtils.the(doubleArray, d, 0, 0, null, 28, null);
    }

    private MathUtils() {}

    static {
        MathUtils mathUtils;
        be = 57.29577951308232D;
        the = 0.017453292519943295D;
        and = mathUtils = new MathUtils();
    }
}
