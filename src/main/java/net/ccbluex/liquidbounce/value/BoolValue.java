package net.ccbluex.liquidbounce.value;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;

public class BoolValue extends Value<Boolean> {
    private float tempX;

    public final float getTempX() {
        return this.tempX;
    }

    public final void setTempX(float f) {
        this.tempX = f;
    }

    public final void toggle() {
        String text = String.valueOf(((Boolean) ((Value) this).getValue()).booleanValue());
        Intrinsics.checkExpressionValueIsNotNull(text, "");

        Boolean value = Boolean.parseBoolean(text);

        ((Value) this).setValue(value);
    }

    @Override
    @NotNull
    public JsonPrimitive toJson() {
        return new JsonPrimitive((Boolean) ((Value) this).getValue());
    }

    @Override
    public void fromJson(@NotNull JsonElement jsonElement) {
        Intrinsics.checkParameterIsNotNull(jsonElement, "");
        if (!jsonElement.isJsonPrimitive()) {
            return;
        }
        Boolean value = jsonElement.getAsBoolean() || StringsKt__StringsJVMKt.equals(jsonElement.getAsString(), "true", true);

        ((Value) this).setValue(value);
    }

    public BoolValue(@NotNull String text, boolean flag) {
        super(text, flag);
        this.tempX = 35.0F;
    }
}
