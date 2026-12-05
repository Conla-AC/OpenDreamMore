package net.ccbluex.liquidbounce.ui.client.hud.designer.config;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.file.configs.FileConfigBase;
import net.ccbluex.liquidbounce.ui.client.hud.HUD;
import net.ccbluex.liquidbounce.utils.Throwables;
import org.apache.commons.io.FileUtils;

public class HudLayoutConfig extends FileConfigBase {
    public HudLayoutConfig(File file) {
        super(file);
    }

    @Override
    protected void the() {
        HUD hUD;

        LiquidBounce.hud.a();

        HudLayoutSerializer remember2;
        try {
            remember2 = new HudLayoutSerializer(FileUtils.readFileToString(((FileConfigBase) this).getConfigFile()));
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
        LiquidBounce.hud = hUD = remember2.reconstructHud();
    }

    @Override
    protected void be() {
        PrintWriter printWriter;
        try {
            printWriter = new PrintWriter(new FileWriter(((FileConfigBase) this).getConfigFile()));
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }

        printWriter.println(new HudLayoutSerializer(LiquidBounce.hud).serializeHudElements());
        printWriter.close();
    }
}
