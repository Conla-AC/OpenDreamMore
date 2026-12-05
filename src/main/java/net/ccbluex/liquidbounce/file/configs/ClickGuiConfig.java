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
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAuraRotationComparator;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiElement;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiModuleRow;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.ClickGuiPanelBase;
import net.ccbluex.liquidbounce.ui.client.clickgui.legacy.LegacyClickGuiScreen;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.Throwables;

public class ClickGuiConfig extends FileConfigBase {
    public ClickGuiConfig(File file) {
        super(file);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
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
        JsonObject root = (JsonObject) jsonElement;
        LegacyClickGuiScreen panels = LiquidBounce.with;
        for (ClickGuiPanelBase panel : panels.panels) {
            try {
                if (!root.has(panel.be())) {
                    continue;
                }
                JsonObject panelJson = root.getAsJsonObject(panel.be());
                panel.the(panelJson.get("open").getAsBoolean());
                panel.be(panelJson.get("visible").getAsBoolean());
                panel.be(panelJson.get("posX").getAsInt());
                panel.and(panelJson.get("posY").getAsInt());
                Iterator<?> elements = panel.I().iterator();
                while (elements.hasNext()) {
                    ClickGuiElement elementResult = (ClickGuiElement) elements.next();
                    if (!(elementResult instanceof ClickGuiModuleRow)) {
                        continue;
                    }
                    ClickGuiModuleRow element = (ClickGuiModuleRow) elementResult;
                    if (!panelJson.has(element.have().getName())) {
                        continue;
                    }
                    try {
                        element.be(panelJson.getAsJsonObject(element.have().getName()).get("Settings").getAsBoolean());
                    } catch (Exception failure) {
                        String message = "Error while loading clickgui module element with the name '" + element.have().getName() + "' (Panel Name: " + panel.be() + ").";
                        ClientUtils.getLogger().error(message, failure);
                    }
                }
            } catch (Exception failure) {
                String message = "Error while loading clickgui panel with the name '" + panel.be() + "'.";
                ClientUtils.getLogger().error(message, failure);
            }
        }
    }

    @Override
    protected void be() {
        JsonObject jsonObject = new JsonObject();
        LegacyClickGuiScreen party2 = LiquidBounce.with;
        for (ClickGuiPanelBase within2 : party2.panels) {
            JsonObject jsonObject2 = new JsonObject();

            jsonObject2.addProperty("open", within2.have());

            jsonObject2.addProperty("visible", within2.it());

            jsonObject2.addProperty("posX", within2.and());

            jsonObject2.addProperty("posY", within2.of());

            Iterator iterator2 = within2.I().iterator();
            while (true) {
                ClickGuiElement result2;
                int intValue;
                if ((intValue = iterator2.hasNext() ? 1 : 0) == 0) {
                    if (intValue == 0) break;
                    intValue = 4;
                }
                if (!((result2 = (ClickGuiElement) iterator2.next()) instanceof ClickGuiModuleRow))
                    continue;
                ClickGuiModuleRow open2 = (ClickGuiModuleRow) result2;
                JsonObject jsonObject3 = new JsonObject();

                jsonObject3.addProperty("Settings", open2.it());

                jsonObject2.add(open2.have().getName(), jsonObject3);
            }

            jsonObject.add(within2.be(), jsonObject2);
        }

        PrintWriter printWriter;
        try {
            printWriter = new PrintWriter(new FileWriter(((FileConfigBase) this).getConfigFile()));
        } catch (IOException failure) {
            throw Throwables.rethrow(failure);
        }
        String text = FileManager.you.toJson(jsonObject);
        Object printWriter2 = printWriter;
        ((PrintWriter) printWriter2).println(text);
        printWriter.close();
    }

    public static Throwable Q(Throwable throwable) {
        if (KillAuraRotationComparator.E == null) {
            Throwable throwable2;
            KillAuraRotationComparator.E = throwable2 = throwable;
        }
        return throwable;
    }
}
