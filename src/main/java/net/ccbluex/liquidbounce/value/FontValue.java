package net.ccbluex.liquidbounce.value;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.ui.font.managed.FontMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FontValue extends Value {
    @Override
    @Nullable
    public JsonElement toJson() {
        FontMetadata sometimes$the = FontCatalog.the((IFontRenderer) ((Value) this).getValue());
        if (sometimes$the != null) {
            JsonObject jsonObject = new JsonObject();

            jsonObject.addProperty("fontName", sometimes$the.the());

            jsonObject.addProperty("fontSize", sometimes$the.be());
            return jsonObject;
        }
        return null;
    }

    @Override
    public void fromJson(@NotNull JsonElement jsonElement) {
        Intrinsics.checkParameterIsNotNull(jsonElement, "");
        if (!jsonElement.isJsonObject()) {
            return;
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        JsonElement jsonElement2 = jsonObject.get("fontName");
        Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "");
        String asString = jsonElement2.getAsString();
        JsonElement jsonElement3 = jsonObject.get("fontSize");
        Intrinsics.checkExpressionValueIsNotNull(jsonElement3, "");
        IFontRenderer iFontRenderer = FontCatalog.getFontRenderer(asString, jsonElement3.getAsInt());
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "");

        ((Value) this).setValue(iFontRenderer);
    }

    private static String checkedChanceName(String name, IFontRenderer renderer) {
        Intrinsics.checkParameterIsNotNull(name, "");
        Intrinsics.checkParameterIsNotNull(renderer, "");
        return name;
    }

    public FontValue(@NotNull String name, @NotNull IFontRenderer iFontRenderer) {
        super(checkedChanceName(name, iFontRenderer), iFontRenderer);
    }
}
