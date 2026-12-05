package net.ccbluex.liquidbounce.file.configs;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.Throwables;

public class FriendsConfig extends FileConfigBase {
    private final List<FriendAliasEntry> friends;

    public FriendsConfig(File file) {
        super(file);
        this.friends = new ArrayList<FriendAliasEntry>();
    }

    @Override
    protected void the() {
        Iterator<JsonElement> iterator2;

        this.in();
        try {
            JsonElement jsonElement;
            try {
                jsonElement = new JsonParser().parse(new BufferedReader(new FileReader(((FileConfigBase) this).getConfigFile())));
            } catch (IOException exception) {
                throw Throwables.rethrow(exception);
            }
            if (jsonElement instanceof JsonNull) {
                return;
            }
            iterator2 = jsonElement.getAsJsonArray().iterator();
        } catch (JsonSyntaxException | IllegalStateException runtimeException) {
            RuntimeException runtimeException2 = runtimeException;
            ClientUtils.getLogger().info("[FileManager] Try to load old Friends config...");

            BufferedReader bufferedReader;
            try {
                bufferedReader = new BufferedReader(new FileReader(((FileConfigBase) this).getConfigFile()));
            } catch (IOException exception) {
                throw Throwables.rethrow(exception);
            }
            while (true) {
                String text;

                String text2;
                String text3;
                String text4;
                BufferedReader bufferedReader2;
                try {
                    text = (bufferedReader2 = bufferedReader).readLine();
                } catch (IOException exception) {
                    throw Throwables.rethrow(exception);
                }
                if (text == null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException exception) {
                        throw Throwables.rethrow(exception);
                    }
                    ClientUtils.getLogger().info("[FileManager] Loaded old Friends config...");

                    ((FileConfigBase) this).be();
                    ClientUtils.getLogger().info("[FileManager] Saved Friends to new config...");
                    return;
                }

                if (text.contains("{") || (text4 = text).contains(text3 = "}")) {
                    continue;
                }

                text = text.replace(" ", "").replace("\"", "").replace(",", "");

                if (text.contains(text2 = ":")) {
                    String[] stringArray = text.split(":");
                    String text5 = stringArray[1];

                    this.addFriendWithAlias(stringArray[0], text5);
                    continue;
                }

                this.addFriendWithoutAlias(text);
            }
        }
        while (iterator2.hasNext()) {
            JsonObject jsonObject = iterator2.next().getAsJsonObject();
            String asString = jsonObject.get("alias").getAsString();

            this.addFriendWithAlias(jsonObject.get("playerName").getAsString(), asString);
        }
        return;
    }

    @Override
    protected void be() {
        JsonArray jsonArray = new JsonArray();

        Iterator iterator = this.getFriends().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                PrintWriter printWriter;
                try {
                    printWriter = new PrintWriter(new FileWriter(((FileConfigBase) this).getConfigFile()));
                } catch (IOException exception) {
                    throw Throwables.rethrow(exception);
                }

                printWriter.println(FileManager.you.toJson(jsonArray));
                printWriter.close();
                return;
            }
            FriendAliasEntry water$the = (FriendAliasEntry) iterator.next();
            JsonObject jsonObject = new JsonObject();

            jsonObject.addProperty("playerName", water$the.the());

            jsonObject.addProperty("alias", water$the.be());
            jsonArray.add(jsonObject);
        }
    }

    public boolean addFriendWithoutAlias(String text) {
        return this.addFriendWithAlias(text, text);
    }

    public boolean addFriendWithAlias(String text, String text2) {
        if (!this.containsFriendName(text)) {
            this.friends.add(new FriendAliasEntry(this, text, text2));
            return true;
        }
        return false;
    }

    public boolean removeFriend(String text) {
        if (!this.containsFriendName(text)) {
            return false;
        }

        this.friends.removeIf(
                water$the -> {
                    FriendAliasEntry water$the2 = water$the;
                    return water$the2.the().equals(text);
                });
        return true;
    }

    public boolean containsFriendName(String text) {
        FriendAliasEntry water$the;
        FriendAliasEntry water$the2;

        Iterator iterator2 = this.friends.iterator();
        do {
            if (!iterator2.hasNext()) {
                return false;
            }
            water$the = (FriendAliasEntry) iterator2.next();
        } while (!(water$the2 = water$the).the().equals(text));
        return true;
    }

    public void in() {
        this.friends.clear();
    }

    public List getFriends() {
        return this.friends;
    }
}
