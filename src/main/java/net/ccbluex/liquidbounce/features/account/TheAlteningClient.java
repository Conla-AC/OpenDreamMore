package net.ccbluex.liquidbounce.features.account;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.logging.Logger;
import net.ccbluex.liquidbounce.utils.io.UrlTextReader;
import net.ccbluex.liquidbounce.utils.net.ApiException;

public class TheAlteningClient extends UrlTextReader {
    private final String the;
    private final String be;
    private final Logger and;
    private final Gson of;

    public TheAlteningClient(String text) {
        this.be = "http://api.thealtening.com/v1/";
        this.and = Logger.getLogger("TheAltening");
        this.of = new Gson();
        this.the = text;
    }

    public LicenseData the() {
        try {
            String response = this.checkedRequest("http://api.thealtening.com/v1/license?token=" + this.the);
            JsonObject jsonObject = this.of.fromJson(response, JsonObject.class);
            if (jsonObject == null) {
                throw new ApiException("JSON", "Unable to parse JSON data, here's what is in there: \n" + response);
            }
            if (jsonObject.has("error") && jsonObject.has("errorMessage")) {
                throw new ApiException(jsonObject.get("error").getAsString(), jsonObject.get("errorMessage").getAsString());
            }
            return this.of.fromJson((JsonElement) jsonObject, LicenseData.class);
        } catch (IOException exception) {
            throw new ApiException("IOException", "Unable to establish a connection, here's why: \n" + exception.getCause());
        }
    }

    public AccountData be() {
        try {
            String response = this.checkedRequest("http://api.thealtening.com/v1/generate?info=true&token=" + this.the);
            JsonObject jsonObject = this.of.fromJson(response, JsonObject.class);
            if (jsonObject == null) {
                throw new ApiException("JSON", "Unable to parse JSON data, here's what is in there: \n" + response);
            }
            if (jsonObject.has("error") && jsonObject.has("errorMessage")) {
                throw new ApiException(jsonObject.get("error").getAsString(), jsonObject.get("errorMessage").getAsString());
            }
            return this.of.fromJson((JsonElement) jsonObject, AccountData.class);
        } catch (IOException exception) {
            throw new ApiException("IOException", "Unable to establish a connection, here's why: \n" + exception.getCause());
        }
    }

    public boolean the(String text) {
        try {
            String response = this.checkedRequest("http://api.thealtening.com/v1/private?acctoken=" + text + "&token=" + this.the);
            JsonObject jsonObject = this.of.fromJson(response, JsonObject.class);
            if (jsonObject == null) {
                throw new ApiException("JSON", "Unable to parse JSON data, here's what is in there: \n" + response);
            }
            if (jsonObject.has("success")) {
                return jsonObject.get("success").getAsBoolean();
            }
            if (jsonObject.has("error") && jsonObject.has("errorMessage")) {
                throw new ApiException(jsonObject.get("error").getAsString(), jsonObject.get("errorMessage").getAsString());
            }
            return false;
        } catch (IOException exception) {
            throw new ApiException("IOException", "Unable to establish a connection, here's why: \n" + exception.getCause());
        }
    }

    public boolean be(String text) {
        try {
            String response = this.checkedRequest("http://api.thealtening.com/v1/favorite?acctoken=" + text + "&token=" + this.the);
            JsonObject jsonObject = this.of.fromJson(response, JsonObject.class);
            if (jsonObject == null) {
                throw new ApiException("JSON", "Unable to parse JSON data, here's what is in there: \n" + response);
            }
            if (jsonObject.has("success")) {
                return jsonObject.get("success").getAsBoolean();
            }
            if (jsonObject.has("error") && jsonObject.has("errorMessage")) {
                throw new ApiException(jsonObject.get("error").getAsString(), jsonObject.get("errorMessage").getAsString());
            }
            return false;
        } catch (IOException exception) {
            throw new ApiException("IOException", "Unable to establish a connection, here's why: \n" + exception.getCause());
        }
    }

    private String checkedRequest(String url) throws IOException {
        return this.and(url);
    }
}
