package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import com.google.common.base.Predicate;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.IScore;
import org.jetbrains.annotations.Nullable;

final class ScoreboardEntryFilter implements Predicate {
    public static final ScoreboardEntryFilter the;

    public boolean apply(Object value) {
        return this.the((IScore) value);
    }

    public final boolean the(@Nullable IScore iScore) {
        if (iScore == null) return false;

        if (iScore.getPlayerName() == null) return false;
        return !StringsKt__StringsJVMKt.startsWith(iScore.getPlayerName(), "#", false);
    }

    ScoreboardEntryFilter() {}

    static {
        the = new ScoreboardEntryFilter();
    }
}
