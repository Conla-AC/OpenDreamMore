package net.ccbluex.liquidbounce.utils.net;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.io.Closeable;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import kotlin.TypeCastException;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.utils.Throwables;
import org.jetbrains.annotations.NotNull;

public final class MojangProfileResolver {
    public static final MojangProfileResolver the;

    public final boolean the(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return text.length() >= 32;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @NotNull
    public final String be(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        try {
            URLConnection connection = new URL("https://api.mojang.com/users/profiles/minecraft/" + text).openConnection();
            if (connection == null) {
                throw new TypeCastException("null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
            }
            HttpsURLConnection request = (HttpsURLConnection) connection;
            request.setConnectTimeout(2000);
            request.setReadTimeout(2000);
            request.setRequestMethod("GET");
            request.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0");
            HttpURLConnection.setFollowRedirects(true);
            request.setDoOutput(true);
            if (request.getResponseCode() != 200) {
                return "";
            }
            Closeable reader = new InputStreamReader(request.getInputStream());
            Throwable primaryFailure = null;
            try {
                JsonElement profile = new JsonParser().parse((Reader) reader);
                Intrinsics.checkExpressionValueIsNotNull(profile, "");
                if (!profile.isJsonObject()) {
                    return "";
                }
                JsonElement id = profile.getAsJsonObject().get("id");
                Intrinsics.checkExpressionValueIsNotNull(id, "");
                String result = id.getAsString();
                Intrinsics.checkExpressionValueIsNotNull(result, "");
                return result;
            } catch (Throwable failure) {
                primaryFailure = failure;
                throw Throwables.rethrow(failure);
            } finally {
                CloseableKt.closeFinally(reader, primaryFailure);
            }
        } catch (Throwable failure) {
            return "";
        }
    }

    private MojangProfileResolver() {}

    static {
        MojangProfileResolver site2;
        the = site2 = new MojangProfileResolver();
    }
}
