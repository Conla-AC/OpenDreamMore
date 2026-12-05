package net.ccbluex.liquidbounce.file.configs;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ccbluex.liquidbounce.features.account.AccountCredential;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.Throwables;

public class AccountsConfig extends FileConfigBase {
    private final List<AccountCredential> accounts;

    public AccountsConfig(File file) {
        super(file);
        this.accounts = new ArrayList<AccountCredential>();
    }

    @Override
    protected void the() {
        List list;

        this.clearAccounts();
        try {
            JsonParser parser0 = new JsonParser();
            File file0 = ((FileConfigBase) this).getConfigFile();
            JsonElement jsonElement;
            try {
                jsonElement = parser0.parse(new BufferedReader(new FileReader(file0)));
            } catch (FileNotFoundException exception) {
                throw Throwables.rethrow(exception);
            }
            if (jsonElement instanceof JsonNull) {
                return;
            }
            Iterator<JsonElement> iterator2 = jsonElement.getAsJsonArray().iterator();
            while (true) {
                JsonElement jsonElement2;
                JsonObject jsonObject;

                JsonElement jsonElement3;
                if (!iterator2.hasNext()) {
                    return;
                }
                jsonObject = iterator2.next().getAsJsonObject();
                jsonElement2 = jsonObject.get("name");
                jsonElement3 = jsonObject.get("password");
                JsonElement jsonElement5 = jsonObject.get("inGameName");
                if (!(jsonElement5 == null || jsonElement5.isJsonNull())) {
                    if (jsonElement5.isJsonNull() && jsonElement3.isJsonNull()) {
                        this.addAccountNameOnly(jsonElement2.getAsString());

                        continue;
                    }
                } else {

                    String asString = jsonElement3.getAsString();
                    this.addAccountCredentials(jsonElement2.getAsString(), asString);
                    continue;
                }

                String asString2 = jsonObject.get("inGameName").getAsString();
                String asString3 = jsonObject.get("password").getAsString();

                this.addAccountWithInGameName(jsonElement2.getAsString(), asString3, asString2);
            }
        } catch (JsonSyntaxException | IllegalStateException runtimeException) {
            ClientUtils.getLogger().info("[FileManager] Try to load old Accounts config...");

            Gson gson0 = new Gson();
            File file1 = ((FileConfigBase) this).getConfigFile();
            try {
                list = gson0.fromJson((Reader) new BufferedReader(new FileReader(file1)), List.class);
            } catch (FileNotFoundException exception) {
                throw Throwables.rethrow(exception);
            }
            if (list == null) {
                return;
            }

            this.accounts.clear();
        }
        Iterator iterator3 = list.iterator();
        while (true) {
            boolean hasNext;
            if (!(hasNext = iterator3.hasNext())) {
                if (!hasNext) {
                    ClientUtils.getLogger().info("[FileManager] Loaded old Accounts config...");

                    ((FileConfigBase) this).be();
                    ClientUtils.getLogger().info("[FileManager] Saved Accounts to new config...");
                    return;
                }
                hasNext = false;
            }

            String[] stringArray = ((String) iterator3.next()).split(":");
            if (stringArray.length >= 3) {
                this.accounts.add(new AccountCredential(stringArray[0], stringArray[1], stringArray[2]));
                continue;
            }
            if (stringArray.length == 2) {
                this.accounts.add(new AccountCredential(stringArray[0], stringArray[1]));
                continue;
            }

            this.accounts.add(new AccountCredential(stringArray[0]));
        }
    }

    @Override
    protected void be() {
        JsonArray jsonArray = new JsonArray();
        Iterator iterator = this.accounts.iterator();
        while (iterator.hasNext()) {
            AccountCredential accountCredential = (AccountCredential) iterator.next();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("name", accountCredential.be());
            jsonObject.addProperty("password", accountCredential.and());
            jsonObject.addProperty("inGameName", accountCredential.of());
            jsonArray.add(jsonObject);
        }
        PrintWriter printWriter;
        try {
            printWriter = new PrintWriter(new FileWriter(this.getConfigFile()));
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }

        printWriter.println(FileManager.you.toJson((JsonElement) jsonArray));
        printWriter.close();
    }

    public void addAccountNameOnly(String text) {
        if (!this.containsUsername(text)) {
            this.accounts.add(new AccountCredential(text));
        }
    }

    public void addAccountCredentials(String text, String text2) {
        if (!this.containsUsername(text)) {
            this.accounts.add(new AccountCredential(text, text2));
            return;
        }
    }

    public void addAccountWithInGameName(String text, String text2, String text3) {
        if (!this.containsUsername(text)) {
            this.accounts.add(new AccountCredential(text, text2, text3));
            return;
        }
    }

    public void removeAccountAt(int intValue) {
        this.accounts.remove(intValue);
    }

    public void removeAccount(AccountCredential couple2) {
        this.accounts.remove(couple2);
    }

    public boolean containsUsername(String text) {
        Iterator iterator2 = this.accounts.iterator();
        while (iterator2.hasNext()) {
            if (((AccountCredential) iterator2.next()).be().equals(text)) return true;
        }
        return false;
    }

    public void clearAccounts() {
        this.accounts.clear();
    }

    public List getAccounts() {
        return this.accounts;
    }
}
