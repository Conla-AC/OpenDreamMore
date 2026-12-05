package net.ccbluex.liquidbounce.value;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public class FloatValue extends Value<Float> {
    private final float the;
    private final float be;

    public final void the(@NotNull Number number) {
        Intrinsics.checkParameterIsNotNull(number, "");

        Float f = Float.valueOf(number.floatValue());

        ((Value) this).set(f);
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
            Float f = Float.valueOf(jsonElement.getAsFloat());

            ((Value) this).setValue(f);
        }
    }

    public final float be() {
        return this.the;
    }

    public final float and() {
        return this.be;
    }

    public FloatValue(@NotNull String text, float f, float floatValue, float floatValue2) {
        super(text, Float.valueOf(f));
        this.the = floatValue;
        this.be = floatValue2;
    }

    public FloatValue(
            String text,
            float f,
            float floatValue,
            float floatValue2,
            int intValue,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(text, f, (intValue & 4) != 0 ? 0.0f : floatValue, (intValue & 8) != 0 ? FloatCompanionObject.INSTANCE.getMAX_VALUE() : floatValue2);
    }
}
