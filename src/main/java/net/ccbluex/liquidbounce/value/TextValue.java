package net.ccbluex.liquidbounce.value;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public class TextValue extends Value<String> {
    @NotNull
    public final TextValue append(@NotNull Object value) {
        Intrinsics.checkParameterIsNotNull(value, "");

        String text = "" + (String) ((Value) this).get() + value;

        ((Value) this).set(text);
        return this;
    }

    @Override
    @NotNull
    public JsonPrimitive toJson() {
        return new JsonPrimitive((String) ((Value) this).getValue());
    }

    @Override
    public void fromJson(@NotNull JsonElement jsonElement) {
        Intrinsics.checkParameterIsNotNull(jsonElement, "");
        if (!jsonElement.isJsonPrimitive()) {
            return;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.checkExpressionValueIsNotNull(asString, "");

        ((Value) this).setValue(asString);
    }

    private static String requireTextArgs(String text, String text2) {
        Intrinsics.checkParameterIsNotNull(text, "");
        Intrinsics.checkParameterIsNotNull(text2, "");
        return text;
    }

    public TextValue(@NotNull String text, @NotNull String text2) {
        super(requireTextArgs(text, text2), text2);
    }
}
