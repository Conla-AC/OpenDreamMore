package net.ccbluex.liquidbounce.features.command.commands;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.utils.CrossVersionUtilsKt;

public final class CommandNameComparator implements Comparator {
    public static Throwable L;

    public final int compare(Object value, Object value2) {
        Command command = (Command) value;

        Command command2 = command;
        command = (Command) value2;

        return ComparisonsKt__ComparisonsKt.compareValues((Comparable)((Object) command2.getCommand()), (Comparable)((Object) command.getCommand()));
    }

    public static Throwable T(Throwable throwable) {
        if (L == null) {
            Throwable throwable2;
            CrossVersionUtilsKt.W = throwable2 = throwable;
        }
        return throwable;
    }
}
