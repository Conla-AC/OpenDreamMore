package net.ccbluex.liquidbounce.value;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public class IntegerValue extends Value<Integer> {
    private final int the;
    private final int be;

    public final void the(@NotNull Number number) {
        Intrinsics.checkParameterIsNotNull(number, "");

        Integer intValue = number.intValue();

        ((Value) this).set(intValue);
    }

    @Override
    @NotNull
    public JsonPrimitive toJson() {
        return new JsonPrimitive((Number) ((Value) this).getValue());
    }

    @Override
    public void fromJson(@NotNull JsonElement jsonElement) {
        Intrinsics.checkParameterIsNotNull(jsonElement, "");
        if (jsonElement.isJsonPrimitive()) {
            Integer asInt = jsonElement.getAsInt();

            ((Value) this).setValue(asInt);
        }
    }

    public final int be() {
        return this.the;
    }

    public final int and() {
        return this.be;
    }

    public IntegerValue(@NotNull String text, int intValue, int intValue2, int intValue3) {
        super(text, intValue);
        this.the = intValue2;
        this.be = intValue3;
    }

    public IntegerValue(
            String text,
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(text, intValue, (intValue4 & 4) != 0 ? 0 : intValue2, (intValue4 & 8) != 0 ? Integer.MAX_VALUE : intValue3);
    }
}
