package net.ccbluex.liquidbounce.features.command.commands;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.file.configs.FileConfigBase;
import net.ccbluex.liquidbounce.file.configs.FileManager;
import net.ccbluex.liquidbounce.file.configs.FriendAliasEntry;
import net.ccbluex.liquidbounce.file.configs.FriendsConfig;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.text.StringUtils;
import org.jetbrains.annotations.NotNull;

public final class FriendCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        FriendsConfig water2;
        int index;

        boolean flag;
        int intValue;
        intValue = 3;
        index = 2;
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        if (stringArray.length > 1) {
            water2 = LiquidBounce.INSTANCE.to().it;
            if (!StringsKt__StringsJVMKt.equals(stringArray[1], "add", true)) {
                if (!StringsKt__StringsJVMKt.equals(stringArray[1], "remove", true)) {
                    if (StringsKt__StringsJVMKt.equals(stringArray[1], "clear", true)) {
                        FriendsConfig water5 = water2;
                        Intrinsics.checkExpressionValueIsNotNull(water5, "");

                        int intValue2 = water5.getFriends().size();

                        water2.in();
                        LiquidBounce he4 = LiquidBounce.INSTANCE;
                        FileConfigBase million3 = water2;

                        he4.to().be(million3);

                        String text3 = "Removed " + intValue2 + " friend(s).";

                        ((Command) this).chat(text3);
                        return;
                    }
                    if (StringsKt__StringsJVMKt.equals(stringArray[1], "list", true)) {
                        ((Command) this).chat("Your Friends:");
                        FriendsConfig water8 = water2;
                        Intrinsics.checkExpressionValueIsNotNull(water8, "");

                        Iterator iterator2 = water8.getFriends().iterator();
                        while (true) {
                            int intValue3;
                            if ((intValue3 = iterator2.hasNext() ? 1 : 0) == 0 && intValue3 == 0) {
                                String text4 = "You have §c" + water2.getFriends().size() + "§3 friends.";

                                ((Command) this).chat(text4);
                                return;
                            }
                            FriendAliasEntry water$the2 = (FriendAliasEntry) iterator2.next();

                            StringBuilder textBuilder = new StringBuilder().append("§7> §a§l");
                            Intrinsics.checkExpressionValueIsNotNull(water$the2, "");

                            StringBuilder textBuilder2 = textBuilder.append(water$the2.the());

                            String text5 = water$the2.be();

                            String text6 = ((Object) textBuilder2.append(" §c(§7§l").append(text5).append("§c)")).toString();

                            ((Command) this).chat(text6);
                        }
                    }
                    ((Command) this).chatSyntax("friend <add/remove/list/clear>");
                    return;
                }
            } else {

                if (stringArray.length <= index) {
                    ((Command) this).chatSyntax("friend add <name> [alias]");
                    return;
                }
                String text = stringArray[index];
                CharSequence charSequence = text;
                if (charSequence.length() == 0) {
                    ((Command) this).chat("The name is empty.");
                    return;
                }
                if (stringArray.length > intValue) {
                    flag = water2.addFriendWithAlias(text, StringUtils.the(stringArray, intValue));
                } else {
                    flag = water2.addFriendWithoutAlias(text);
                }
                if (!flag) {
                    ((Command) this).chat("The name is already in the list.");
                    return;
                }
                LiquidBounce he3 = LiquidBounce.INSTANCE;
                FileConfigBase million2 = water2;
                he3.to().be(million2);
                String text2 = "§a§l" + text + "§3 was added to your friend list.";
                ((Command) this).chat(text2);
                ((Command) this).playEdit();
                return;
            }
        } else {
            ((Command) this).chatSyntax("friend <add/remove/list/clear>");
            return;
        }

        if (stringArray.length <= index) {
            ((Command) this).chatSyntax("friend remove <name>");
            return;
        }
        FriendsConfig water11 = water2;
        String text7 = stringArray[index];

        if (!water11.removeFriend(text7)) {
            ((Command) this).chat("This name is not in the list.");
            return;
        }
        LiquidBounce he5 = LiquidBounce.INSTANCE;
        FileConfigBase million4 = water2;

        he5.to().be(million4);

        String text8 = "§a§l" + text7 + "§3 was removed from your friend list.";

        ((Command) this).chat(text8);

        ((Command) this).playEdit();
    }

    @NotNull
    @Override
    public List tabComplete(@NotNull String[] strings) {
        int length;

        byte index = 3;
        Intrinsics.checkParameterIsNotNull(strings, "");

        if (strings.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }

        length = strings.length;

        List valueList;
        switch (length) {
            case 2:
                String text = strings[0];
                ;
                if (text == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }

                String text2 = text.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(text2, "");
                text = text2;
                length = text.hashCode();
                int intValue = -1405469369;
                ;;
                switch (length) {
                    case -934610812:
                        if (text.equals("remove")) {
                            FileManager fileManager = LiquidBounce.INSTANCE.to();
                            FriendsConfig friendsConfig = fileManager.it;
                            Intrinsics.checkExpressionValueIsNotNull(fileManager.it, "");

                            List friends = friendsConfig.getFriends();
                            Intrinsics.checkExpressionValueIsNotNull(friends, "");
                            Iterable iterable = friends;

                            ArrayList valueList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));

                            for (Object value : iterable) {
                                FriendAliasEntry friendAliasEntry = (FriendAliasEntry) value;

                                Intrinsics.checkExpressionValueIsNotNull(friendAliasEntry, "");

                                valueList2.add(friendAliasEntry.the());
                            }

                            ArrayList valueList3 = valueList2;

                            valueList2 = new ArrayList();

                            for (Object value2 : valueList3) {
                                String text3 = (String) value2;

                                Intrinsics.checkExpressionValueIsNotNull(text3, "");
                                if (StringsKt__StringsJVMKt.startsWith(text3, strings[1], true)) {
                                    valueList2.add(value2);
                                }
                            }

                            return valueList2;
                        }
                        break;
                    case 96417:
                        if (text.equals("add")) {
                            IWorldClient world = MinecraftInstance.mc.getTheWorld();
                            if (world == null) {
                                Intrinsics.throwNpe();
                            }

                            Iterable playerEntities = world.getPlayerEntities();

                            ArrayList valueList4 = new ArrayList();

                            for (Object value3 : playerEntities) {
                                String name = ((IEntityPlayer) value3).getName();
                                if (name != null
                                        ? StringsKt__StringsJVMKt.startsWith(name, strings[1], true)
                                        : false) {
                                    valueList4.add(value3);
                                }
                            }

                            ArrayList valueList5 = valueList4;

                            valueList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(valueList5, 10));

                            for (Object value4 : valueList5) {
                                String name2 = ((IEntityPlayer) value4).getName();
                                if (name2 == null) {
                                    Intrinsics.throwNpe();
                                }

                                valueList4.add(name2);
                            }

                            return valueList4;
                        }
                }

                return CollectionsKt__CollectionsKt.emptyList();
            case 1:
                String[] strings2 = new String[] {"add", "remove", "list", null};
                strings2[index] = "clear";
                Iterable iterable2 = CollectionsKt__CollectionsKt.listOf(strings2);
                ;
                ArrayList valueList6 = new ArrayList();
                boolean flag = false;

                for (Object value5 : iterable2) {
                    if (StringsKt__StringsJVMKt.startsWith((String) value5, strings[0], true)) {
                        valueList6.add(value5);
                    }
                }

                valueList = valueList6;
                break;
            default:
                valueList = CollectionsKt__CollectionsKt.emptyList();
        }

        return valueList;
    }

    public FriendCommand() {
        super("friend", "friends");
    }
}
