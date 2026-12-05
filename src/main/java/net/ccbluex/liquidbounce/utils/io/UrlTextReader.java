package net.ccbluex.liquidbounce.utils.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAuraRotationComparator;
import net.ccbluex.liquidbounce.utils.Throwables;

public class UrlTextReader {
    protected String and(String text) {
        try {
            URL uRL;

            InputStream inputStream = (uRL = new URL(text)).openStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder textBuilder = new StringBuilder();
            while (true) {
                BufferedReader bufferedReader2;
                String text2;
                if ((text2 = (bufferedReader2 = bufferedReader).readLine()) == null) {
                    return ((Object) textBuilder).toString();
                }

                textBuilder.append(text2).append("\n");
            }
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    public static Throwable B(Throwable throwable) {
        if (KillAuraRotationComparator.E != null) {
            Throwable throwable2;
            KillAuraRotationComparator.E = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable X(Throwable throwable) {
        if (KillAuraRotationComparator.E != null) {
            Throwable throwable2;
            KillAuraRotationComparator.E = throwable2 = throwable;
        }
        return throwable;
    }
}
