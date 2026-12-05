package net.ccbluex.liquidbounce.features.command;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.features.command.commands.AutoDisableCommand;
import net.ccbluex.liquidbounce.features.command.commands.BindCommand;
import net.ccbluex.liquidbounce.features.command.commands.BindsCommand;
import net.ccbluex.liquidbounce.features.command.commands.ConfigCommand;
import net.ccbluex.liquidbounce.features.command.commands.FriendCommand;
import net.ccbluex.liquidbounce.features.command.commands.HClipCommand;
import net.ccbluex.liquidbounce.features.command.commands.HelpCommand;
import net.ccbluex.liquidbounce.features.command.commands.HideCommand;
import net.ccbluex.liquidbounce.features.command.commands.HudConfigCommand;
import net.ccbluex.liquidbounce.features.command.commands.IRCCommand;
import net.ccbluex.liquidbounce.features.command.commands.PingCommand;
import net.ccbluex.liquidbounce.features.command.commands.PrefixCommand;
import net.ccbluex.liquidbounce.features.command.commands.ReloadCommand;
import net.ccbluex.liquidbounce.features.command.commands.RemoteViewCommand;
import net.ccbluex.liquidbounce.features.command.commands.RenameCommand;
import net.ccbluex.liquidbounce.features.command.commands.SayCommand;
import net.ccbluex.liquidbounce.features.command.commands.ScriptManagerCommand;
import net.ccbluex.liquidbounce.features.command.commands.ServerInfoCommand;
import net.ccbluex.liquidbounce.features.command.commands.TargetCommand;
import net.ccbluex.liquidbounce.features.command.commands.ToggleCommand;
import net.ccbluex.liquidbounce.features.command.commands.VClipCommand;
import net.ccbluex.liquidbounce.ui.client.ListSwitcher;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CommandManager {
    @NotNull private final List<Command> commands;
    @Nullable private ListSwitcher switcher;
    @NotNull private String[] latestAutoComplete;
    private char prefix;

    @NotNull
    public final List getCommands() {
        return this.commands;
    }

    @Nullable
    public final ListSwitcher getSwitcher() {
        return this.switcher;
    }

    public final void setSwitcher(@Nullable ListSwitcher listSwitcher) {
        this.switcher = listSwitcher;
    }

    @NotNull
    public final String[] getLatestAutoComplete() {
        return this.latestAutoComplete;
    }

    public final void setLatestAutoComplete(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");

        this.latestAutoComplete = stringArray;
    }

    public final char getPrefix() {
        return this.prefix;
    }

    public final void setPrefix(char c) {
        this.prefix = c;
    }

    public final void a() {
        Command command = new BindCommand();

        this.the(command);
        Command command2 = new VClipCommand();

        this.the(command2);
        Command command3 = new HClipCommand();

        this.the(command3);
        Command command4 = new HelpCommand();

        this.the(command4);
        Command command5 = new SayCommand();

        this.the(command5);
        Command command6 = new FriendCommand();

        this.the(command6);
        Command command7 = new ServerInfoCommand();

        this.the(command7);
        Command command8 = new ToggleCommand();

        this.the(command8);
        Command command9 = new TargetCommand();

        this.the(command9);
        Command command10 = new IRCCommand();

        this.the(command10);
        Command command11 = new AutoDisableCommand();

        this.the(command11);
        Command command12 = new BindsCommand();

        this.the(command12);
        Command command13 = new PingCommand();

        this.the(command13);
        Command command14 = new RenameCommand();

        this.the(command14);
        Command command15 = new ReloadCommand();

        this.the(command15);
        Command command16 = new ScriptManagerCommand();

        this.the(command16);
        Command command17 = new RemoteViewCommand();

        this.the(command17);
        Command command18 = new PrefixCommand();

        this.the(command18);
        Command command19 = new HideCommand();

        this.the(command19);
        Command command20 = new ConfigCommand();

        this.the(command20);
        Command command21 = new HudConfigCommand();

        this.the(command21);
    }

    public final void executeCommands(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");

        for (Command command : this.commands) {
            String[] stringArray = StringsKt__StringsKt.split((CharSequence) text, new String[] {" "}, false, 0).toArray(new String[0]);

            String text2 = String.valueOf(this.prefix);
            StringBuilder textBuilder = new StringBuilder();

            String command2 = command.getCommand();
            StringBuilder textBuilder2 = textBuilder.append(text2);
            if (StringsKt__StringsJVMKt.equals(stringArray[0], ((Object) textBuilder2.append(command2)).toString(), true)) {
                command.execute(stringArray);
                return;
            }

            for (String text3 : command.getAlias()) {
                String text4 = String.valueOf(this.prefix);

                if (!StringsKt__StringsJVMKt.equals(stringArray[0], "" + text4 + text3, true))
                    continue;

                command.execute(stringArray);
                return;
            }
        }

        ClientUtils.displayChatMessage("§cCommand not found. Type " + this.prefix + "help to view all commands.");
    }

    public final boolean autoComplete(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        CommandManager commandManager = this;
        String[] stringArray = this.getCompletions(text);
        if (stringArray == null) {
            CommandManager commandManager2 = commandManager;
            String[] stringArray2 = new String[] {};
            commandManager = commandManager2;
            stringArray = stringArray2;
        }
        String[] stringArray3 = stringArray;
        CommandManager commandManager3 = commandManager;
        commandManager3.latestAutoComplete = stringArray3;

        if (StringsKt__StringsKt.startsWith((CharSequence) text, this.prefix, false)) {
            return this.latestAutoComplete.length != 0;
        }
        return false;
    }

    private final String[] getCompletions(String text) {

        CharSequence text2 = text;

        if (text2.length() > 0) {
            if (text == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            char[] characterArray = text.toCharArray();
            Intrinsics.checkExpressionValueIsNotNull(characterArray, "");
            if (characterArray[0] == this.prefix) {
                CharSequence text3 = text;

                List valueList = StringsKt__StringsKt.split(text3, new String[] {" "}, false, 0);
                String[] strings;
                if (valueList.size() > 1) {
                    String text4 = (String) valueList.get(0);
                    byte byteValue = 1;

                    if (text4 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }

                    String text5 = text4.substring(byteValue);
                    Intrinsics.checkExpressionValueIsNotNull(text5, "");

                    Command command = this.getCommand(text5);
                    List valueList2;
                    if (command != null) {
                        Collection valueList3 = CollectionsKt___CollectionsKt.drop(valueList, 1);

                        Object[] valueArray = valueList3.toArray(new String[0]);
                        if (valueArray == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                        }

                        valueList2 = command.tabComplete((String[]) valueArray);
                    } else {
                        valueList2 = null;
                    }

                    List valueList4 = valueList2;
                    if (valueList4 != null) {
                        Collection valueList5 = valueList4;

                        Object[] valueArray2 = valueList5.toArray(new String[0]);
                        if (valueArray2 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                        }

                        strings = (String[]) valueArray2;
                    } else {
                        strings = null;
                    }
                } else {
                    byte byteValue2 = 1;

                    if (text == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }

                    String text6 = text.substring(byteValue2);
                    Intrinsics.checkExpressionValueIsNotNull(text6, "");

                    Iterable commands = this.commands;

                    ArrayList valueList6 = new ArrayList();

                    for (Object value : commands) {
                        if (matchesCommandPrefix((Command) value, text6)) {
                            valueList6.add(value);
                        }
                    }

                    commands = valueList6;

                    valueList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(commands, 10));

                    for (Object value2 : commands) {
                        Command command3 = (Command) value2;

                        String command4;
                        if (!StringsKt__StringsJVMKt.startsWith(command3.getCommand(), text6, true)) {
                            String[] alias2 = command3.getAlias();

                            int length2 = alias2.length;
                            int index2 = 0;

                            while (true) {
                                if (index2 >= length2) {
                                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                                }

                                String text7 = alias2[index2];

                                if (StringsKt__StringsJVMKt.startsWith(text7, text6, true)) {
                                    command4 = text7;
                                    break;
                                }

                                index2++;
                            }
                        } else {
                            command4 = command3.getCommand();
                        }

                        String text8 = command4;

                        valueList6.add("" + String.valueOf(this.prefix) + text8);
                    }

                    Object[] valueArray3 = valueList6.toArray(new String[0]);
                    if (valueArray3 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                    }

                    strings = (String[]) valueArray3;
                }

                return strings;
            }
        }

        return null;
    }

    @Nullable
    public final Command getCommand(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        Iterable commands = this.commands;

        Iterator iterator = commands.iterator();

        Object value;
        while (true) {
            if (!iterator.hasNext()) {
                value = null;
                break;
            }

            Object value2;
            boolean flag;

            value2 = iterator.next();
            Command command = (Command) value2;
            if (!StringsKt__StringsJVMKt.equals(command.getCommand(), text, true)) {
                String[] alias = command.getAlias();
                int length = alias.length;
                int index = 0;
                boolean flag2;
                while (true) {
                    if (index >= length) {
                        flag2 = false;
                        break;
                    }

                    if (StringsKt__StringsJVMKt.equals(alias[index], text, true)) {
                        flag2 = true;
                        break;
                    }

                    index++;
                }
                if (!flag2) {
                    flag = false;

                } else {
                    flag = true;
                }
            } else {
                flag = true;
            }

            if (flag) {
                value = value2;
                break;
            }
        }

        return (Command) value;
    }

    public final boolean the(@NotNull Command command) {
        Intrinsics.checkParameterIsNotNull(command, "");

        return this.commands.add(command);
    }

    public final boolean be(@Nullable Command command) {
        Collection collection = this.commands;

        if (collection != null) {
            return TypeIntrinsics.asMutableCollection(collection).remove(command);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
    }

    public CommandManager() {
        this.commands = new ArrayList<Command>();
        this.latestAutoComplete = new String[0];
        this.prefix = (char) 46;
    }

    private static boolean matchesCommandPrefix(Command command, String prefix) {
        if (StringsKt__StringsJVMKt.startsWith(command.getCommand(), prefix, true)) {
            return true;
        }
        for (String alias : command.getAlias()) {
            if (StringsKt__StringsJVMKt.startsWith(alias, prefix, true)) {
                return true;
            }
        }
        return false;
    }
}
