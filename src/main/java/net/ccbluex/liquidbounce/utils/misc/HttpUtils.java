package net.ccbluex.liquidbounce.utils.misc;

import com.google.common.io.ByteStreams;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import org.apache.http.message.BasicNameValuePair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@EnableDisableMarker(the = "enable")
public final class HttpUtils {
    private static final String DEFAULT_AGENT;
    public static final HttpUtils the;

    private final HttpURLConnection make(String text, String requestMethod, String text2) {
        try {
            URLConnection uRLConnection = new URL(text).openConnection();
            if (uRLConnection != null) {
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;

                httpURLConnection.setRequestMethod(requestMethod);

                ((URLConnection) httpURLConnection).setConnectTimeout(2000);

                ((URLConnection) httpURLConnection).setReadTimeout(10000);

                ((URLConnection) httpURLConnection).setRequestProperty("User-Agent", text2);

                httpURLConnection.setInstanceFollowRedirects(true);

                ((URLConnection) httpURLConnection).setDoOutput(true);
                return httpURLConnection;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.net.HttpURLConnection");
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    static HttpURLConnection the(
            HttpUtils httpUtils,
            String text,
            String text2,
            String text3,
            int intValue,
            Object value) {
        if ((intValue & 4) == 0) {
            return httpUtils.make(text, text2, text3);
        }
        text3 = "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0";
        return httpUtils.make(text, text2, text3);
    }

    @JvmStatic
    @NotNull
    public static final BasicNameValuePair bend(@Nullable String text, @Nullable String text2) {
        return new BasicNameValuePair(text, text2);
    }

    @NotNull
    public final String request(
            @NotNull String text, @NotNull String text2, @NotNull String text3) {
        Intrinsics.checkParameterIsNotNull(text, "");
        Intrinsics.checkParameterIsNotNull(text2, "");
        Intrinsics.checkParameterIsNotNull(text3, "");
        HttpURLConnection httpURLConnection = this.make(text, text2, text3);
        InputStream inputStream;
        try {
            inputStream = ((URLConnection) httpURLConnection).getInputStream();
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
        Intrinsics.checkExpressionValueIsNotNull(inputStream, "");
        InputStream inputStream2 = inputStream;
        Charset charset = Charsets.UTF_8;
        return TextStreamsKt.readText(new InputStreamReader(inputStream2, charset));
    }

    public static String be(
            HttpUtils httpUtils,
            String text,
            String text2,
            String text3,
            int intValue,
            Object value) {
        if ((intValue & 4) != 0) {
            text3 = "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0";
        }

        return httpUtils.request(text, text2, text3);
    }

    @Nullable
    public final InputStream requestStream(
            @NotNull String text, @NotNull String text2, @NotNull String text3) {
        Intrinsics.checkParameterIsNotNull(text, "");
        Intrinsics.checkParameterIsNotNull(text2, "");
        Intrinsics.checkParameterIsNotNull(text3, "");
        HttpURLConnection httpURLConnection = this.make(text, text2, text3);
        try {
            return ((URLConnection) httpURLConnection).getInputStream();
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    public static InputStream and(
            HttpUtils httpUtils,
            String text,
            String text2,
            String text3,
            int intValue,
            Object value) {
        if ((intValue & 4) != 0) {
            text3 = "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0";
        }

        return httpUtils.requestStream(text, text2, text3);
    }

    @JvmStatic
    @NotNull
    public static final String get(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return HttpUtils.be(the, text, "GET", null, 4, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @JvmStatic
    public static final long download(@NotNull String text, @NotNull File file) {
        Intrinsics.checkParameterIsNotNull(text, "");
        Intrinsics.checkParameterIsNotNull(file, "");
        Closeable output;
        try {
            output = new FileOutputStream(file);
        } catch (FileNotFoundException failure) {
            throw Throwables.rethrow(failure);
        }
        Throwable primaryFailure = null;
        try {
            return ByteStreams.copy(((URLConnection) HttpUtils.the(the, text, "GET", null, 4, null)).getInputStream(), (FileOutputStream) output);
        } catch (Throwable failure) {
            primaryFailure = failure;
            throw Throwables.rethrow(failure);
        } finally {
            CloseableKt.closeFinally(output, primaryFailure);
        }
    }

    @JvmStatic
    public static final void download2(
            @NotNull String text, @NotNull FileOutputStream fileOutputStream) {
        Intrinsics.checkParameterIsNotNull(text, "");
        Intrinsics.checkParameterIsNotNull(fileOutputStream, "");
        try {
            URL uRL;
            byte[] byArray = new byte[1024];
            Ref.IntRef intRef = new Ref.IntRef();

            URLConnection uRLConnection = (uRL = new URL(text)).openConnection();
            if (uRLConnection == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.net.HttpURLConnection");
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;

            ((URLConnection) httpURLConnection).setReadTimeout(60000);

            ((URLConnection) httpURLConnection).setConnectTimeout(60000);

            ((URLConnection) httpURLConnection).connect();

            BufferedInputStream bufferedInputStream = new BufferedInputStream(((URLConnection) httpURLConnection).getInputStream());
            while (true) {
                int intValue = ((InputStream) bufferedInputStream).read(byArray);

                intRef.element = intValue;
                if (intValue == -1) {
                    fileOutputStream.close();
                    bufferedInputStream.close();
                    return;
                }

                int element = intRef.element;

                ((OutputStream) fileOutputStream).write(byArray, 0, element);
            }
        } catch (IOException iOException) {
            IOException iOException2 = iOException;
            throw new RuntimeException(iOException2);
        }
    }

    @JvmStatic
    @NotNull
    public static final String doPost(@NotNull String text, @NotNull Map map) {
        Intrinsics.checkParameterIsNotNull(text, "");
        Intrinsics.checkParameterIsNotNull(map, "");
        StringBuilder textBuilder = new StringBuilder();
        Object value = map;

        Iterator iterator2 = ((Map) value).entrySet().iterator();
        while (true) {
            Map.Entry entry;
            int intValue;
            if ((intValue = iterator2.hasNext() ? 1 : 0) == 0 && intValue == 0) {
                return HttpUtils.get("" + text + ((Object) textBuilder).toString());
            }
            Map.Entry entry2 = entry = (Map.Entry) iterator2.next();

            value = (String) entry2.getKey();
            entry2 = entry;

            String value2 = (String) entry2.getValue();

            Object value3 = value;

            textBuilder.append("&").append((String) value3).append("=").append(value2);
        }
    }

    private HttpUtils() {}

    static {
        DEFAULT_AGENT = "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0";

        HttpUtils httpUtils = new HttpUtils();
        the = httpUtils;
        HttpURLConnection.setFollowRedirects(true);
    }
}
