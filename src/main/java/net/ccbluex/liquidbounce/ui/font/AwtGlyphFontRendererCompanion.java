package net.ccbluex.liquidbounce.ui.font;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class AwtGlyphFontRendererCompanion {
    public final boolean the() {
        return AwtGlyphFontRenderer.and();
    }

    public final void the(boolean flag) {
        AwtGlyphFontRenderer.the(flag);
    }

    @NotNull
    public final ArrayList be() {
        return AwtGlyphFontRenderer.of();
    }

    public final void and() {
        int intValue = AwtGlyphFontRenderer.a();
        AwtGlyphFontRenderer.the(intValue + 1);
        if (intValue <= 600) return;

        Iterable iterable = this.be();

        Iterator iterator2 = iterable.iterator();
        while (true) {
            if (!iterator2.hasNext()) {
                AwtGlyphFontRenderer.the(0);
                return;
            }

            AwtGlyphFontRenderer.the((AwtGlyphFontRenderer) iterator2.next());
        }
    }

    private AwtGlyphFontRendererCompanion() {}

    public AwtGlyphFontRendererCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
