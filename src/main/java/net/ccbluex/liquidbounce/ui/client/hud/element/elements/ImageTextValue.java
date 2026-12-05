package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import com.google.gson.JsonElement;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.value.TextValue;
import org.jetbrains.annotations.NotNull;

public final class ImageTextValue extends TextValue {
    final Image the;

    @Override
    public void fromJson(@NotNull JsonElement jsonElement) {
        Intrinsics.checkParameterIsNotNull(jsonElement, "");
        super.fromJson(jsonElement);

        if (((CharSequence) this.get()).length() != 0) {
            Image.the(this.the, (String) this.get());
        }
    }

    protected void the(@NotNull String text, @NotNull String text2) {
        Intrinsics.checkParameterIsNotNull(text, "");
        Intrinsics.checkParameterIsNotNull(text2, "");

        if (((CharSequence) this.get()).length() != 0) {
            Image.the(this.the, (String) this.get());
        }
    }

    @Override
    public void onChanged(Object value, Object value2) {
        String text = (String) value2;

        this.the((String) value, text);
    }

    ImageTextValue(Image appear2, String text, String text2) {
        super(text, text2);
        this.the = appear2;
    }
}
