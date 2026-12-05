package net.ccbluex.liquidbounce.utils.net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import net.ccbluex.liquidbounce.utils.Throwables;

public class HttpTextRequests {
    public static String the(String text) {
        try {
            BufferedReader bufferedReader;
            String text2;

            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(text).openConnection();

            httpURLConnection.setRequestMethod("GET");

            ((URLConnection) httpURLConnection).setRequestProperty("User-Agent", "Mozilla/5.0");

            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(((URLConnection) httpURLConnection).getInputStream()));
            StringBuilder textBuilder = new StringBuilder();
            while ((text2 = (bufferedReader = bufferedReader2).readLine()) != null) {
                textBuilder.append(text2);

                textBuilder.append("\n");
            }
            bufferedReader2.close();
            return ((Object) textBuilder).toString();
        } catch (IOException failure) {
            throw Throwables.rethrow(failure);
        }
    }

    public static String be(String text) {
        try {
            HttpURLConnection httpURLConnection;

            if (!text.toLowerCase().startsWith(("https://"))) {
                httpURLConnection = (HttpURLConnection) new URL(text).openConnection();
            } else {
                httpURLConnection = (HttpURLConnection) new URL(text).openConnection();
            }
            HttpURLConnection httpURLConnection2 = httpURLConnection;

            ((URLConnection) httpURLConnection2).setConnectTimeout(10000);

            ((URLConnection) httpURLConnection2).setReadTimeout(10000);

            httpURLConnection2.setRequestMethod("GET");

            ((URLConnection) httpURLConnection2).setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0");
            HttpURLConnection.setFollowRedirects(true);

            ((URLConnection) httpURLConnection2).setDoOutput(true);

            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(((URLConnection) httpURLConnection2).getInputStream()));
            StringBuilder textBuilder = new StringBuilder();
            while (true) {
                BufferedReader bufferedReader2;
                String text2;
                if ((text2 = (bufferedReader2 = bufferedReader).readLine()) == null) {
                    bufferedReader.close();
                    return ((Object) textBuilder).toString();
                }

                textBuilder.append(text2).append("\n");
            }
        } catch (IOException failure) {
            throw Throwables.rethrow(failure);
        }
    }
}
