package net.ccbluex.liquidbounce.file.configs;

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
import java.util.Iterator;
import java.util.Map;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.misc.AutoReconnectSettings;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.Module$AutoDisableMode;
import net.ccbluex.liquidbounce.features.module.modules.misc.HandshakeAddressSpoofer;
import net.ccbluex.liquidbounce.features.network.CustomPayloadBrandListener;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.value.Value;

public class ModuleValuesConfig extends FileConfigBase {
    public ModuleValuesConfig(File file) {
        super(file);
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    @Override
    protected void the() {
        JsonElement jsonElement;
        try {
            jsonElement = new JsonParser().parse(new BufferedReader(new FileReader(((FileConfigBase) this).getConfigFile())));
        } catch (IOException failure) {
            throw Throwables.rethrow(failure);
        }
        if (jsonElement instanceof JsonNull) {
            return;
        }

        Iterator<Map.Entry<String, JsonElement>> entries = ((JsonObject) jsonElement).entrySet().iterator();
        while (entries.hasNext()) {
            Map.Entry<String, JsonElement> entry = entries.next();
            String key = entry.getKey();
            if (key.equalsIgnoreCase("CommandPrefix")) {
                char prefix = entry.getValue().getAsCharacter();

                LiquidBounce.commandManager.setPrefix(prefix);
                continue;
            }
            if (key.equalsIgnoreCase("targets")) {
                JsonObject targets = (JsonObject) entry.getValue();
                if (targets.has("TargetPlayer"))
                    EntityTargetingUtils.be = targets.get("TargetPlayer").getAsBoolean();
                if (targets.has("TargetMobs"))
                    EntityTargetingUtils.and = targets.get("TargetMobs").getAsBoolean();
                if (targets.has("TargetAnimals"))
                    EntityTargetingUtils.of = targets.get("TargetAnimals").getAsBoolean();
                if (targets.has("TargetInvisible"))
                    EntityTargetingUtils.the = targets.get("TargetInvisible").getAsBoolean();
                if (targets.has("TargetDead"))
                    EntityTargetingUtils.a = targets.get("TargetDead").getAsBoolean();
                continue;
            }
            if (key.equalsIgnoreCase("features")) {
                JsonObject features = (JsonObject) entry.getValue();
                if (features.has("AntiForge"))
                    CustomPayloadBrandListener.the = features.get("AntiForge").getAsBoolean();
                if (features.has("AntiForgeFML"))
                    CustomPayloadBrandListener.be = features.get("AntiForgeFML").getAsBoolean();
                if (features.has("AntiForgeProxy"))
                    CustomPayloadBrandListener.and = features.get("AntiForgeProxy").getAsBoolean();
                if (features.has("AntiForgePayloads"))
                    CustomPayloadBrandListener.of = features.get("AntiForgePayloads").getAsBoolean();
                if (features.has("BungeeSpoof"))
                    HandshakeAddressSpoofer.the = features.get("BungeeSpoof").getAsBoolean();
                if (features.has("AutoReconnectDelay")) {
                    int delay = features.get("AutoReconnectDelay").getAsInt();

                    AutoReconnectSettings.and.the(delay);
                }
                continue;
            }
            if (key.equalsIgnoreCase("thealtening")) {
                // Raw v4 performs this cast even though the legacy object is not consumed.
                JsonObject ignoredLegacyValue = (JsonObject) entry.getValue();
                continue;
            }
            Module module2 = LiquidBounce.moduleManager.getModule(key);
            if (module2 == null) {
                continue;
            }
            JsonObject moduleJson = (JsonObject) entry.getValue();
            module2.setState(moduleJson.get("State").getAsBoolean());
            module2.setKeyBind(moduleJson.get("KeyBind").getAsInt());
            if (moduleJson.has("Array")) {
                module2.setArray(moduleJson.get("Array").getAsBoolean());
            }
            if (moduleJson.has("AutoDisabled")) {
                module2.setAutoDisableMode(Module$AutoDisableMode.valueOf(moduleJson.get("AutoDisabled").getAsString()));
            }
            for (Value value : module2.getValues()) {
                JsonElement valueJson = moduleJson.get(value.getName());
                if (valueJson != null) {
                    value.fromJson(valueJson);
                }
            }
        }
    }

    @Override
    protected void be() {
        JsonObject jsonObject = new JsonObject();

        jsonObject.addProperty("CommandPrefix", Character.valueOf(LiquidBounce.commandManager.getPrefix()));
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

        LiquidBounce.moduleManager.getModules().forEach(
                        module -> {
                            JsonObject moduleJsonObject = new JsonObject();
                            Module module2 = module;
                            moduleJsonObject.addProperty("State", module2.getState());
                            Module module3 = module;
                            moduleJsonObject.addProperty("KeyBind", module3.getKeyBind());
                            Module module4 = module;
                            moduleJsonObject.addProperty("Array", module4.getArray());
                            Module module5 = module;
                            moduleJsonObject.addProperty("AutoDisabled", ((Object)((Object) module5.getAutoDisableMode())).toString());
                            Module module6 = module;
                            module6.getValues().forEach(
                                            value2 -> {
                                                Value value3 = value2;
                                                Value value4 = value2;
                                                moduleJsonObject.add(value3.getName(), value4.toJson());
                                            });
                            Module module7 = module;
                            jsonObject.add(module7.getName(), moduleJsonObject);
                        });

        PrintWriter printWriter;
        try {
            printWriter = new PrintWriter(new FileWriter(((FileConfigBase) this).getConfigFile()));
        } catch (IOException failure) {
            throw Throwables.rethrow(failure);
        }

        printWriter.println(FileManager.you.toJson(jsonObject));
        printWriter.close();
    }
}
