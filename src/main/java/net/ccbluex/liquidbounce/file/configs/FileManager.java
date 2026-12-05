package net.ccbluex.liquidbounce.file.configs;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.lang.reflect.Field;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.ui.client.hud.designer.config.HudLayoutConfig;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.Logger;

@SideOnly(value = Side.CLIENT)
public class FileManager extends MinecraftInstance {
    public final File the;
    public final File be;
    public final File and;
    public final File of;
    public final File a;
    public final FileConfigBase in;
    public final FileConfigBase to;
    public final AccountsConfig have;
    public final FriendsConfig it;
    public final FileConfigBase I;
    public final FileConfigBase that;
    public boolean recoveredField_9792060a65c8;
    public static final Gson you;

    public FileManager() {
        this.the = new File(MinecraftInstance.mc.getDataDir(), "More-1.12");

        this.be = new File(this.the, "configs");

        this.and = new File(this.the, "capes");

        this.of = new File(this.the, "sounds");

        this.a = new File(this.the, "huds");

        this.in = new ModuleValuesConfig(new File(this.the, "values.json"));

        this.to = new ClickGuiConfig(new File(this.the, "clickgui.json"));

        this.have = new AccountsConfig(new File(this.the, "accounts.json"));

        this.it = new FriendsConfig(new File(this.the, "friends.json"));

        this.I = new XrayBlocksConfig(new File(this.the, "xray-blocks.json"));

        this.that = new HudLayoutConfig(new File(this.the, "hud.json"));
        this.recoveredField_9792060a65c8 = false;

        this.the();
    }

    public void the() {
        if (!this.the.exists()) {
            this.the.mkdir();

            this.recoveredField_9792060a65c8 = true;
        }

        if (!this.be.exists()) {
            this.be.mkdir();
        }

        if (!this.a.exists()) {
            this.a.mkdir();
        }

        if (!this.and.exists()) {
            this.and.mkdir();
        }

        if (this.of.exists()) return;

        this.of.mkdir();
    }

    public void the(FileConfigBase... millionArray) {
        int length = millionArray.length;
        int index = 0;
        for (; (index < length); ++index) {
            this.the(millionArray[index]);
        }
        return;
    }

    public void the(FileConfigBase million2) {
        if (million2.configFileExists()) {
            try {
                million2.the();

                StringBuilder textBuilder = new StringBuilder();

                String name = million2.getConfigFile().getName();

                StringBuilder textBuilder2 = textBuilder.append("[FileManager] Loaded config: ").append(name);
                ClientUtils.getLogger().info(((Object) textBuilder2.append(".")).toString());
                return;
            } catch (Throwable throwable) {
                StringBuilder textBuilder3 = new StringBuilder();

                String name2 = million2.getConfigFile().getName();

                StringBuilder textBuilder4 = textBuilder3.append("[FileManager] Failed to load config file: ").append(name2);
                ClientUtils.getLogger().error(((Object) textBuilder4.append(".")).toString(), throwable);
            }
            return;
        }

        StringBuilder textBuilder5 = new StringBuilder();

        String name3 = million2.getConfigFile().getName();

        StringBuilder textBuilder6 = textBuilder5.append("[FileManager] Skipped loading config: ").append(name3);
        ClientUtils.getLogger().info(((Object) textBuilder6.append(".")).toString());
        this.the(million2, true);
    }

    public void be() {
        for (Field field : this.getClass().getDeclaredFields()) {
            if (field.getType() == FileConfigBase.class) {
                try {
                    if (!field.isAccessible()) {
                        field.setAccessible(true);
                    }

                    this.be((FileConfigBase) field.get(this));
                } catch (IllegalAccessException illegalAccessException) {
                    Logger logger = ClientUtils.getLogger();
                    StringBuilder textBuilder = new StringBuilder();

                    textBuilder = textBuilder.append("[FileManager] Failed to save config file of field ");

                    textBuilder = textBuilder.append(field.getName());

                    logger.error(textBuilder.append(".").toString(), (Throwable) illegalAccessException);
                }
            }
        }
    }

    public void be(FileConfigBase... millionArray) {
        int length = millionArray.length;
        int index = 0;
        for (; (index < length); ++index) {
            this.be(millionArray[index]);
        }
        return;
    }

    public void be(FileConfigBase million2) {
        this.the(million2, false);
    }

    private void the(FileConfigBase million2, boolean flag) {
        LiquidBounce he2;
        if (!flag && (he2 = LiquidBounce.INSTANCE).the()) {
            return;
        }

        if (!million2.configFileExists()) {
            million2.ensureConfigFileExists();
        }
        try {
            million2.be();

            StringBuilder textBuilder = new StringBuilder();

            String name = million2.getConfigFile().getName();

            StringBuilder textBuilder2 = textBuilder.append("[FileManager] Saved config: ").append(name);
            ClientUtils.getLogger().info(((Object) textBuilder2.append(".")).toString());
            return;
        } catch (Throwable throwable) {
            Throwable throwable2 = throwable;

            StringBuilder textBuilder3 = new StringBuilder();

            String name2 = million2.getConfigFile().getName();

            StringBuilder textBuilder4 = textBuilder3.append("[FileManager] Failed to save config file: ").append(name2);
            ClientUtils.getLogger().error(((Object) textBuilder4.append(".")).toString(), throwable2);
        }
    }

    static {
        you = new GsonBuilder().setPrettyPrinting().create();
    }
}
