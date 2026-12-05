package net.ccbluex.liquidbounce.features.command.commands;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.file.configs.FileManager;
import net.ccbluex.liquidbounce.ui.client.hud.HUD;
import net.ccbluex.liquidbounce.ui.client.hud.designer.config.HudLayoutSerializer;
import net.ccbluex.liquidbounce.utils.Throwables;
import org.apache.commons.io.FileUtils;
import org.jetbrains.annotations.NotNull;

public final class HudConfigCommand extends Command {
    @Override
    public void execute(@NotNull String[] stringArray) {
        int index;
        index = 2;
        Intrinsics.checkParameterIsNotNull(stringArray, "");
        if (stringArray.length < index) {
            ((Command) this).chatSyntax("hudconfig < list / save <name> / load <name> / delete <name> >");
            return;
        }
        String text = stringArray[1];
        File file = LiquidBounce.INSTANCE.to().a;
        if (file == null) {
            Intrinsics.throwNpe();
        }
        switch (text) {
            case "load":
                {
                    if (stringArray.length != 3) {
                        ((Command) this).chatSyntax("hudconfig < list / save <name> / load <name> / delete <name> >");
                        return;
                    }

                    FileManager must5 = LiquidBounce.INSTANCE.to();

                    if (!new File(must5.be, stringArray[index]).exists()) {
                        String text5 = "Hud " + stringArray[index] + " not found.";

                        ((Command) this).chat(text5);
                        return;
                    }

                    LiquidBounce.INSTANCE.getHud().a();

                    FileManager must6 = LiquidBounce.INSTANCE.to();
                    String text6;
                    try {
                        text6 = FileUtils.readFileToString(new File(must6.a, stringArray[index]));
                    } catch (IOException failure2) {
                        throw Throwables.rethrow(failure2);
                    }
                    Intrinsics.checkExpressionValueIsNotNull(text6, "");

                    HUD hUD2 = new HudLayoutSerializer(text6).reconstructHud();

                    LiquidBounce.INSTANCE.setHud(hUD2);

                    String text7 = "Loaded hud: " + stringArray[index];

                    ((Command) this).chat(text7);
                    return;
                }
            case "save":
                {
                    if (stringArray.length == 3) {
                        FileManager must7 = LiquidBounce.INSTANCE.to();
                        PrintWriter printWriter;
                        try {
                            printWriter = new PrintWriter(new FileWriter(new File(must7.a, stringArray[index])));
                        } catch (IOException failure3) {
                            throw Throwables.rethrow(failure3);
                        }
                        LiquidBounce he10 = LiquidBounce.INSTANCE;

                        printWriter.println(new HudLayoutSerializer(he10.getHud()).serializeHudElements());
                        printWriter.close();

                        String text8 = "Saved hud " + stringArray[index];

                        ((Command) this).chat(text8);
                        return;
                    }
                    ((Command) this).chatSyntax("hudconfig < list / save <name> / load <name> / delete <name> >");
                    return;
                }
            case "list":
                {
                    break;
                }
            case "delete":
                {
                    if (stringArray.length != 3) {
                        ((Command) this).chatSyntax("hudconfig < list / save <name> / load <name> / delete <name> >");
                        return;
                    }

                    FileManager must3 = LiquidBounce.INSTANCE.to();

                    if (!new File(must3.be, stringArray[index]).exists()) {
                        String text2 = "Hud " + stringArray[index] + " not found.";

                        ((Command) this).chat(text2);
                        return;
                    }
                    try {
                        FileManager must4 = LiquidBounce.INSTANCE.to();
                        FileUtils.forceDelete(new File(must4.a, stringArray[index]));

                        String text3 = "Deleted hud: " + stringArray[index];

                        ((Command) this).chat(text3);
                        return;
                    } catch (Exception exception) {
                        Exception exception2 = exception;

                        String text4 = "Failed to delete hud: " + stringArray[index];

                        ((Command) this).chat(text4);
                        return;
                    }
                }
            default:
                {
                    if (text.hashCode() == 3327206 || text.hashCode() == 3522941) {

                        return;
                    }
                    if (text.hashCode() == 3322014) {

                        return;
                    }
                    if (text.hashCode() == -1335458389) {

                        return;
                    }
                    break;
                }
        }

        ((Command) this).chat("Huds :");

        File[] fileArray = file.listFiles();
        int length = fileArray.length;
        int index2 = 0;
        for (; (index2 < length); ++index2) {
            File file4 = fileArray[index2];
            Intrinsics.checkExpressionValueIsNotNull(file4, "");
            String name = file4.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "");

            ((Command) this).chat(name);
        }
        return;
    }

    @Override
    @NotNull
    public List tabComplete(@NotNull String[] stringArray) {
        List<String> list;

        Intrinsics.checkParameterIsNotNull(stringArray, "");
        Object stringArray2 = stringArray;

        if (((String[]) stringArray2).length == 0) return CollectionsKt__CollectionsKt.emptyList();
        switch (stringArray.length) {
            case 1:
                {
                    list = ArraysKt___ArraysKt.toList(new String[] {"list", "save", "load", "delete"});
                    return list;
                }
            case 2:
                {
                    stringArray2 = new ArrayList();

                    File file = LiquidBounce.INSTANCE.to().a;
                    if (file == null) {
                        Intrinsics.throwNpe();
                    }

                    File[] fileArray = file.listFiles();
                    int length = fileArray.length;
                    int index = 0;
                    while (true) {
                        if (index >= length) {
                            list = (List<String>) stringArray2;
                            return list;
                        }
                        File file4 = fileArray[index];
                        Intrinsics.checkExpressionValueIsNotNull(file4, "");
                        ((List) stringArray2).add(file4.getName());
                        ++index;
                    }
                }
        }
        list = CollectionsKt__CollectionsKt.emptyList();
        return list;
    }

    public HudConfigCommand() {
        super("hudconfig", new String[0]);
    }
}
