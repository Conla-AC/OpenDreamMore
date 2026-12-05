package net.ccbluex.liquidbounce.file.configs;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.features.module.modules.render.XRay;
import net.ccbluex.liquidbounce.ui.animation.QuadraticEaseInOutValue;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.Throwables;

public class XrayBlocksConfig extends FileConfigBase {
    public XrayBlocksConfig(File file) {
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
        XRay xRay = (XRay) LiquidBounce.moduleManager.requireModule(XRay.class);
        if (xRay == null) {
            ClientUtils.getLogger().error("[FileManager] Failed to find xray module.");
            return;
        }

        JsonArray jsonArray;
        try {
            jsonArray = new JsonParser().parse(new BufferedReader(new FileReader(((FileConfigBase) this).getConfigFile()))).getAsJsonArray();
        } catch (IOException failure) {
            throw Throwables.rethrow(failure);
        }
        xRay.getXrayBlocks().clear();
        Iterator<JsonElement> iterator = jsonArray.iterator();
        while (iterator.hasNext()) {
            JsonElement jsonElement = iterator.next();
            try {
                IBlock block = LiquidBounce.wrapper.getFunctions().getBlockFromName(jsonElement.getAsString());
                if (xRay.getXrayBlocks().contains(block)) {
                    String message = "[FileManager] Skipped xray block '" + block.getRegistryName() + "' because the block is already added.";
                    ClientUtils.getLogger().error(message);
                } else {
                    xRay.getXrayBlocks().add(block);
                }
            } catch (Throwable failure) {
                ClientUtils.getLogger().error("[FileManager] Failed to add block to xray.", failure);
            }
        }
    }

    @Override
    protected void be() {
        XRay xRay = (XRay) LiquidBounce.moduleManager.requireModule(XRay.class);
        if (xRay == null) {
            ClientUtils.getLogger().error("[FileManager] Failed to find xray module.");
            return;
        }
        JsonArray jsonArray = new JsonArray();

        Object value = xRay.getXrayBlocks().iterator();
        while (true) {
            if (!((Iterator<?>) value).hasNext()) {
                try {
                    value = new PrintWriter(new FileWriter(((FileConfigBase) this).getConfigFile()));
                } catch (IOException failure) {
                    throw Throwables.rethrow(failure);
                }
                String text = FileManager.you.toJson(jsonArray);

                ((PrintWriter) value).println(text);
                ((PrintWriter) value).close();
                return;
            }
            IBlock block = (IBlock) ((Iterator<?>) value).next();
            jsonArray.add(FileManager.you.toJsonTree(LiquidBounce.wrapper.getFunctions().getIdFromBlock(block)));
        }
    }

    public static Throwable in(Throwable throwable) {
        if (QuadraticEaseInOutValue.xn == null) {
            Throwable throwable2;
            QuadraticEaseInOutValue.xn = throwable2 = throwable;
        }
        return throwable;
    }
}
