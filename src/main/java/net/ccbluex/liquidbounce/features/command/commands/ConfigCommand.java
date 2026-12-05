package net.ccbluex.liquidbounce.features.command.commands;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.command.CommandManager;
import net.ccbluex.liquidbounce.features.misc.AutoReconnectSettings;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.misc.HandshakeAddressSpoofer;
import net.ccbluex.liquidbounce.features.network.CustomPayloadBrandListener;
import net.ccbluex.liquidbounce.file.configs.FileManager;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.value.Value;
import org.apache.commons.io.FileUtils;
import org.jetbrains.annotations.NotNull;

public final class ConfigCommand extends Command {
    @Override
    public void execute(@NotNull String[] strings) {
        byte index = 2;
        Intrinsics.checkParameterIsNotNull(strings, "");
        if (strings.length >= index) {
            String text = strings[1];

            FileManager fileManager = LiquidBounce.INSTANCE.to();
            if (fileManager.be == null) {
                Intrinsics.throwNpe();
            }

            File file = fileManager.be;
            int length = text.hashCode();
            String name = "47";

            switch (length) {
                case 3522941:
                    if (text.equals("save")) {
                        length = strings.length;

                        if (length == 3) {
                            JsonObject jsonObject = new JsonObject();

                            jsonObject.addProperty("CommandPrefix", LiquidBounce.INSTANCE.getCommandManager().getPrefix());
                            JsonObject jsonObject2 = new JsonObject();
                            jsonObject2.addProperty("TargetPlayer", EntityTargetingUtils.be);
                            jsonObject2.addProperty("TargetMobs", EntityTargetingUtils.and);
                            jsonObject2.addProperty("TargetAnimals", EntityTargetingUtils.of);
                            jsonObject2.addProperty("TargetInvisible", EntityTargetingUtils.the);
                            jsonObject2.addProperty("TargetDead", EntityTargetingUtils.a);
                            jsonObject.add("targets", jsonObject2);
                            JsonObject jsonObject3 = new JsonObject();
                            jsonObject3.addProperty("AntiForge", CustomPayloadBrandListener.the);
                            jsonObject3.addProperty("AntiForgeFML", CustomPayloadBrandListener.be);
                            jsonObject3.addProperty("AntiForgeProxy", CustomPayloadBrandListener.and);
                            jsonObject3.addProperty("AntiForgePayloads", CustomPayloadBrandListener.of);
                            jsonObject3.addProperty("BungeeSpoof", HandshakeAddressSpoofer.the);

                            jsonObject3.addProperty("AutoReconnectDelay", AutoReconnectSettings.and.be());
                            jsonObject.add("features", jsonObject3);

                            LiquidBounce.INSTANCE.getModuleManager().getModules().stream().forEach(new ModuleConfigSerializer(jsonObject));

                            FileManager fileManager2 = LiquidBounce.INSTANCE.to();
                            PrintWriter printWriter;
                            try {
                                printWriter = new PrintWriter(new FileWriter(new File(fileManager2.be, strings[index])));
                            } catch (IOException exception) {
                                throw Throwables.rethrow(exception);
                            }

                            printWriter.println(FileManager.you.toJson(jsonObject));
                            printWriter.close();

                            this.chat("Saved config " + strings[index]);
                        } else {
                            this.chatSyntax(".config < list / save <name> / load <name> / delete <name> >");
                        }
                    }
                    break;
                case 3322014:
                    if (text.equals("list")) {
                        this.chat("Configs :");

                        for (File file2 : file.listFiles()) {
                            Intrinsics.checkExpressionValueIsNotNull(file2, "");
                            name = file2.getName();
                            Intrinsics.checkExpressionValueIsNotNull(name, "");

                            this.chat(name);
                        }
                    }
                    break;
                case 3327206:
                    int length2 = text.equals("load") ? 1 : 0;
                    if (length2 == 0) {
                        if (length2 == 0) {
                            break;
                        }

                        length2 = (byte) -1;
                    }

                    length2 = strings.length;
                    name = "51";
                    short shortValue = 3072;
                    ;
                    int intValue = 287965184;
                    String text2 = "33";
                    if (length2 == 3) {
                        boolean flag = false /* VF: Semaphore variable */;

                        try {
                            flag = true;
                            JsonParser jsonParser = new JsonParser();

                            FileManager fileManager3 = LiquidBounce.INSTANCE.to();
                            JsonElement jsonElement;
                            try {
                                jsonElement = jsonParser.parse(new BufferedReader(new FileReader(new File(fileManager3.be, strings[index]))));
                            } catch (IOException exception) {
                                throw Throwables.rethrow(exception);
                            }
                            if (jsonElement instanceof JsonNull) {
                                this.chatSyntax("Config " + strings[index] + " not found.");
                                return;
                            }

                            if (jsonElement == null) {
                                throw new TypeCastException("null cannot be cast to non-null type com.google.gson.JsonObject");
                            }

                            JsonObject jsonObject4 = (JsonObject) jsonElement;

                            for (Entry entry : jsonObject4.entrySet()) {
                                String key = (String) entry.getKey();
                                JsonElement value = (JsonElement) entry.getValue();
                                if (!StringsKt__StringsJVMKt.equals(key, "CommandPrefix", true)) {
                                    boolean flag2 = StringsKt__StringsJVMKt.equals(key, "targets", true);
                                    if (!flag2) {
                                        if (!flag2) {
                                            if (StringsKt__StringsJVMKt.equals(key, "features", true)) {
                                                if (value == null) {
                                                    throw new TypeCastException("null cannot be cast to non-null type com.google.gson.JsonObject");
                                                }

                                                JsonObject jsonObject5 = (JsonObject) value;
                                                if (jsonObject5.has("AntiForge")) {
                                                    JsonElement jsonElement2 = jsonObject5.get("AntiForge");
                                                    Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "");
                                                    CustomPayloadBrandListener.the = jsonElement2.getAsBoolean();
                                                }

                                                if (jsonObject5.has("AntiForgeFML")) {
                                                    JsonElement jsonElement3 = jsonObject5.get("AntiForgeFML");
                                                    Intrinsics.checkExpressionValueIsNotNull(jsonElement3, "");
                                                    CustomPayloadBrandListener.be = jsonElement3.getAsBoolean();
                                                }

                                                if (jsonObject5.has("AntiForgeProxy")) {
                                                    JsonElement jsonElement4 = jsonObject5.get("AntiForgeProxy");
                                                    Intrinsics.checkExpressionValueIsNotNull(jsonElement4, "");
                                                    CustomPayloadBrandListener.and = jsonElement4.getAsBoolean();
                                                }

                                                flag2 = jsonObject5.has("AntiForgePayloads");
                                                if (!flag2) {
                                                    if (flag2) {
                                                        flag2 = false;
                                                        JsonElement jsonElement5 = jsonObject5.get("AntiForgePayloads");
                                                        Intrinsics.checkExpressionValueIsNotNull(jsonElement5, "");
                                                        CustomPayloadBrandListener.of = jsonElement5.getAsBoolean();
                                                    }
                                                } else {
                                                    JsonElement jsonElement6 = jsonObject5.get("AntiForgePayloads");
                                                    Intrinsics.checkExpressionValueIsNotNull(jsonElement6, "");
                                                    CustomPayloadBrandListener.of = jsonElement6.getAsBoolean();
                                                }

                                                if (jsonObject5.has("BungeeSpoof")) {
                                                    JsonElement jsonElement7 = jsonObject5.get("BungeeSpoof");
                                                    Intrinsics.checkExpressionValueIsNotNull(jsonElement7, "");
                                                    HandshakeAddressSpoofer.the = jsonElement7.getAsBoolean();
                                                }

                                                if (jsonObject5.has("AutoReconnectDelay")) {
                                                    AutoReconnectSettings autoReconnectSettings = AutoReconnectSettings.and;
                                                    JsonElement jsonElement8 = jsonObject5.get("AutoReconnectDelay");
                                                    Intrinsics.checkExpressionValueIsNotNull(jsonElement8, "");

                                                    autoReconnectSettings.the(jsonElement8.getAsInt());
                                                }
                                                continue;
                                            }

                                            if (StringsKt__StringsJVMKt.equals(key, "thealtening", true)) {
                                                if (value == null) {
                                                    throw new TypeCastException("null cannot be cast to non-null type com.google.gson.JsonObject");
                                                }

                                                JsonObject jsonObject6 = (JsonObject) value;
                                            } else {
                                                Module module = LiquidBounce.INSTANCE.getModuleManager().getModule(key);
                                                if (module != null) {
                                                    if (value == null) {
                                                        throw new TypeCastException("null cannot be cast to non-null type com.google.gson.JsonObject");
                                                    }

                                                    JsonObject jsonObject7 = (JsonObject) value;
                                                    JsonElement jsonElement9 = jsonObject7.get("State");
                                                    Intrinsics.checkExpressionValueIsNotNull(jsonElement9, "");

                                                    module.setState(jsonElement9.getAsBoolean());
                                                    JsonElement jsonElement10 = jsonObject7.get("KeyBind");
                                                    Intrinsics.checkExpressionValueIsNotNull(jsonElement10, "");

                                                    module.setKeyBind(jsonElement10.getAsInt());
                                                    if (jsonObject7.has("Array")) {
                                                        JsonElement jsonElement11 = jsonObject7.get("Array");
                                                        Intrinsics.checkExpressionValueIsNotNull(jsonElement11, "");

                                                        module.setArray(jsonElement11.getAsBoolean());
                                                    }

                                                    for (Value value2 : module.getValues()) {
                                                        JsonElement jsonElement12 = jsonObject7.get(value2.getName());
                                                        if (jsonElement12 != null) {
                                                            value2.fromJson(jsonElement12);
                                                        }
                                                    }
                                                }
                                            }
                                            continue;
                                        }

                                        flag2 = true;
                                    }

                                    if (value == null) {
                                        throw new TypeCastException("null cannot be cast to non-null type com.google.gson.JsonObject");
                                    }

                                    JsonObject jsonObject8 = (JsonObject) value;
                                    if (jsonObject8.has("TargetPlayer")) {
                                        JsonElement jsonElement13 = jsonObject8.get("TargetPlayer");
                                        Intrinsics.checkExpressionValueIsNotNull(jsonElement13, "");
                                        EntityTargetingUtils.be = jsonElement13.getAsBoolean();
                                    }

                                    if (jsonObject8.has("TargetMobs")) {
                                        JsonElement jsonElement14 = jsonObject8.get("TargetMobs");
                                        Intrinsics.checkExpressionValueIsNotNull(jsonElement14, "");
                                        EntityTargetingUtils.and = jsonElement14.getAsBoolean();
                                    }

                                    if (jsonObject8.has("TargetAnimals")) {
                                        JsonElement jsonElement15 = jsonObject8.get("TargetAnimals");
                                        Intrinsics.checkExpressionValueIsNotNull(jsonElement15, "");
                                        EntityTargetingUtils.of = jsonElement15.getAsBoolean();
                                    }

                                    if (jsonObject8.has("TargetInvisible")) {
                                        JsonElement jsonElement16 = jsonObject8.get("TargetInvisible");
                                        Intrinsics.checkExpressionValueIsNotNull(jsonElement16, "");
                                        EntityTargetingUtils.the = jsonElement16.getAsBoolean();
                                    }

                                    if (jsonObject8.has("TargetDead")) {
                                        JsonElement jsonElement17 = jsonObject8.get("TargetDead");
                                        Intrinsics.checkExpressionValueIsNotNull(jsonElement17, "");
                                        EntityTargetingUtils.a = jsonElement17.getAsBoolean();
                                    }
                                } else {
                                    CommandManager commandManager = LiquidBounce.INSTANCE.getCommandManager();
                                    Intrinsics.checkExpressionValueIsNotNull(value, "");

                                    commandManager.setPrefix(value.getAsCharacter());
                                }
                            }

                            this.chat("Loaded config: " + strings[index]);
                            flag = false;
                            break;
                        } finally {
                            if (flag) {
                                this.chat("Failed to load config: " + strings[index]);
                                break;
                            }
                        }
                    }

                    String text3 = ".config < list / save <name> / load <name> / delete <name> >";
                    this.chatSyntax(text3);
                    break;
                case -1335458389:
                    if (text.equals("delete")) {
                        length = strings.length;

                        if (length == 3) {
                            FileManager fileManager4 = LiquidBounce.INSTANCE.to();

                            if (!new File(fileManager4.be, strings[index]).exists()) {
                                this.chat("Config " + strings[index] + " not found.");
                            } else {
                                try {
                                    FileManager fileManager5 = LiquidBounce.INSTANCE.to();
                                    FileUtils.forceDelete(new File(fileManager5.be, strings[index]));

                                    this.chat("Deleted config: " + strings[index]);
                                } catch (Exception exception2) {
                                    this.chat("Failed to delete config: " + strings[index]);
                                }
                            }
                        } else {
                            this.chatSyntax(".config < list / save <name> / load <name> / delete <name> >");
                        }
                    }
            }
        } else {
            this.chatSyntax(".config < list / save <name> / load <name> / delete <name> >");
        }
    }

    @NotNull
    @Override
    public List tabComplete(@NotNull String[] strings) {
        int length;

        Intrinsics.checkParameterIsNotNull(strings, "");
        length = strings.length;
        int length2 = strings.length;
        if (length != 0 && length2 != 0) {
            length = 0;
        } else {
            length = 1;
        }

        if (length != 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }

        length = strings.length;

        List valueList;
        switch (length) {
            case 1:
                String text = "7i";
                byte byteValue = 34;
                short shortValue = 256;
                String text2 = "gcp";
                byte byteValue2 = 27;
                String[] strings2 = new String[] {"list", "save", null, null};
                boolean flag = true;
                String text3 = "52";
                strings2[2] = "load";
                strings2[3] = "delete";
                valueList = ArraysKt___ArraysKt.toList(strings2);
                break;
            case 2:
                ArrayList valueList2 = new ArrayList();
                LiquidBounce liquidBounce = LiquidBounce.INSTANCE;
                FileManager fileManager = liquidBounce.to();
                if (fileManager.be == null) {
                    Intrinsics.throwNpe();
                }

                File file = fileManager.be;

                for (File file2 : file.listFiles()) {
                    Intrinsics.checkExpressionValueIsNotNull(file2, "");
                    valueList2.add(file2.getName());
                }

                valueList = valueList2;
                break;
            default:
                valueList = CollectionsKt__CollectionsKt.emptyList();
        }

        return valueList;
    }

    public ConfigCommand() {
        super("config", new String[0]);
    }
}
