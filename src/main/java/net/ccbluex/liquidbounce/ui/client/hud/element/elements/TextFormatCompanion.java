package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

public final class TextFormatCompanion {
    @NotNull
    public final SimpleDateFormat the() {
        return Text.but();
    }

    @NotNull
    public final SimpleDateFormat be() {
        return Text.we();
    }

    @NotNull
    public final DecimalFormat and() {
        return Text.his();
    }

    @NotNull
    public final DecimalFormat of() {
        return Text.from();
    }

    @NotNull
    public final Text a() {
        Text oh2 = new Text(2.0D, 2.0D, 2.0f, null, 8, null);

        ((Value) Text.the(oh2)).set("More | Fps:%fps% | %serverip%");
        Boolean flag = true;

        ((Value) Text.be(oh2)).set(flag);
        FontValue chance2 = Text.and(oh2);
        IFontRenderer iFontRenderer = FontCatalog.and;
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "");

        ((Value) chance2).set(iFontRenderer);

        oh2.the(new Color(0, 111, 255));
        return oh2;
    }

    private TextFormatCompanion() {}

    public TextFormatCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
