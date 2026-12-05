package net.ccbluex.liquidbounce.utils.text;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex;

/** Kotlin regex split with trailing empty fields removed, as used by legacy text parsers. */
public final class DelimitedText {
    private DelimitedText() {}

    public static String[] splitDroppingTrailingEmpty(CharSequence text, String delimiter) {
        List<String> parts = new Regex(delimiter).split(text, 0);
        ListIterator<String> iterator = parts.listIterator(parts.size());
        while (iterator.hasPrevious()) {
            if (!iterator.previous().isEmpty()) {
                Collection<String> result = CollectionsKt___CollectionsKt.take(parts, iterator.nextIndex() + 1);
                return result.toArray(new String[0]);
            }
        }
        Collection<String> empty = CollectionsKt__CollectionsKt.emptyList();
        return empty.toArray(new String[0]);
    }
}
