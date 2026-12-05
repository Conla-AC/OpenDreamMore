package net.ccbluex.liquidbounce.ui.client.cape;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.utils.Throwables;
import org.apache.http.StatusLine;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicHeader;

final class CapeToggleRequest extends Lambda implements Function0 {
    final CapeSettingsScreen the;

    public Object invoke() {
        this.the();
        return Unit.INSTANCE;
    }

    public final void the() {
        String text;
        CloseableHttpResponse closeableHttpResponse;

        CloseableHttpClient closeableHttpClient = HttpClients.createDefault();

        BasicHeader[] basicHeaderArray2 =
                new BasicHeader[] {
                    new BasicHeader("Content-Type", "application/json"),
                    new BasicHeader("Authorization", CapeSettingsScreen.the(this.the).getText())
                };

        HttpRequestBase httpRequestBase =
                !CapeSettingsScreen.the.be()
                        ? (HttpRequestBase)
                                new HttpPut("http://capes.liquidbounce.net/api/v1/cape/self")
                        : (HttpRequestBase)
                                new HttpDelete("http://capes.liquidbounce.net/api/v1/cape/self");
        httpRequestBase.setHeaders(basicHeaderArray2);
        CloseableHttpResponse closeableHttpResponse2;
        try {
            closeableHttpResponse2 = closeableHttpResponse = closeableHttpClient.execute(httpRequestBase);
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
        Intrinsics.checkExpressionValueIsNotNull(closeableHttpResponse2, "");
        StatusLine statusLine = closeableHttpResponse2.getStatusLine();
        Intrinsics.checkExpressionValueIsNotNull(statusLine, "");
        int statusCode = statusLine.getStatusCode();

        CapeSettingsScreen history2 = this.the;
        if (statusCode == 204) {
            boolean flag = !CapeSettingsScreen.the.be();

            CapeSettingsScreen.the.the(flag);

            text = CapeSettingsScreen.the.be() ? "§aSuccessfully enabled cape" : "§aSuccessfully disabled cape";
        } else {
            text = "§cFailed to toggle cape (" + statusCode + ')';
        }
        CapeSettingsScreen.the(history2, text);

        CapeSettingsScreen.and(this.the).setEnabled(true);
    }

    CapeToggleRequest(CapeSettingsScreen history2) {
        super(0);
        this.the = history2;
    }
}
