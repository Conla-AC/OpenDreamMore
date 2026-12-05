package net.ccbluex.liquidbounce.value;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Arrays;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.utils.predicate.CaseInsensitiveStringEqualsPredicate;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ListValue extends Value<String> {
    private float the;
    private float of;
    @JvmField public boolean be;
    @JvmField public boolean and;
    @NotNull private final String[] values;

    public final float the() {
        return this.the;
    }

    public final void the(float f) {
        this.the = f;
    }

    public final float be() {
        return this.of;
    }

    public final void be(float f) {
        this.of = f;
    }

    public final int getModeListNumber(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        int index = 0;

        int length = this.values.length;
        for (; (index < length); ++index) {
            if (Intrinsics.areEqual(this.values[index], text)) {
                return index;
            }
        }
        return 0;
    }

    public final boolean equals(@Nullable String text, boolean flag) {
        return StringsKt__StringsJVMKt.equals((String) ((Value) this).getValue(), text, flag);
    }

    public static boolean the(
            ListValue listValue, String text, boolean flag, int intValue, Object value) {
        if (value != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: equals");
        }
        if ((intValue & 2) != 0) {
            flag = false;
        }

        return listValue.equals(text, flag);
    }

    @NotNull
    public final String getModeGet(int index) {
        return this.values[index];
    }

    public final boolean contains(@Nullable String text) {
        return Arrays.stream(this.values).anyMatch(new CaseInsensitiveStringEqualsPredicate(text));
    }

    public void changeValue(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");

        String[] stringArray = this.values;
        int length = stringArray.length;
        int index = 0;
        for (; (index < length); ++index) {
            String value = stringArray[index];
            if (StringsKt__StringsJVMKt.equals(value, text, true)) {
                ((Value) this).setValue(value);
                return;
            }
        }
    }

    @Override
    public void changeValue(Object value) {
        this.changeValue((String) value);
    }

    @Override
    @NotNull
    public JsonPrimitive toJson() {
        return new JsonPrimitive((String) ((Value) this).getValue());
    }

    @Override
    public void fromJson(@NotNull JsonElement jsonElement) {
        Intrinsics.checkParameterIsNotNull(jsonElement, "");

        if (jsonElement.isJsonPrimitive()) {
            String asString = jsonElement.getAsString();
            Intrinsics.checkExpressionValueIsNotNull(asString, "");

            this.changeValue(asString);
        }
    }

    @NotNull
    public final String[] getValues() {
        return this.values;
    }

    private static String requireListValueArgs(String text, String[] stringArray, String text2) {
        Intrinsics.checkParameterIsNotNull(text, "");
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        Intrinsics.checkParameterIsNotNull(text2, "");
        return text;
    }

    public ListValue(@NotNull String text, @NotNull String[] stringArray, @NotNull String value) {
        super(requireListValueArgs(text, stringArray, value), value);
        this.values = stringArray;
        this.the = 15.0F;

        ((Value) this).setValue(value);
    }
}
