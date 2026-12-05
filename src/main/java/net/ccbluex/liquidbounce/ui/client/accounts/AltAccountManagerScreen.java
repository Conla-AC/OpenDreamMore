package net.ccbluex.liquidbounce.ui.client.accounts;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.awt.Toolkit;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.StringSelection;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.swing.JOptionPane;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiSlot;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiTextField;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.api.util.WrappedGuiSlot;
import net.ccbluex.liquidbounce.features.account.AccountCredential;
import net.ccbluex.liquidbounce.features.account.MojangAuthenticationResult;
import net.ccbluex.liquidbounce.features.account.MojangAuthenticator;
import net.ccbluex.liquidbounce.file.configs.AccountsConfig;
import net.ccbluex.liquidbounce.file.configs.FileConfigBase;
import net.ccbluex.liquidbounce.file.configs.FileManager;
import net.ccbluex.liquidbounce.ui.client.cape.CapeSettingsScreen;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.misc.HttpUtils;
import net.ccbluex.liquidbounce.utils.system.SystemTrayNotifier;

public class AltAccountManagerScreen extends WrappedGuiScreen {
    private static final Map<String, Boolean> enabledGenerators;
    private final IGuiScreen returnScreen;
    public String statusMessage;
    private IGuiButton of;
    private IGuiButton a;
    private AccountListWidget accountList;
    private IGuiTextField searchField;

    public AltAccountManagerScreen(IGuiScreen iGuiScreen) {
        this.statusMessage = "§7Idle...";
        this.returnScreen = iGuiScreen;
    }

    public static void the() {
        JsonElement jsonElement;
        try {
            jsonElement = new JsonParser().parse(HttpUtils.get("https://cloud.liquidbounce.net/LiquidBounce/generators.json"));
            if (!jsonElement.isJsonObject()) {
                return;
            }
        } catch (Throwable throwable) {
            Throwable throwable2 = throwable;
            ClientUtils.getLogger().error("Failed to load enabled generators.", throwable2);
            return;
        }

        jsonElement.getAsJsonObject().entrySet().forEach(
                        entry ->
                                AltAccountManagerScreen.enabledGenerators.put((String) entry.getKey(), ((JsonElement) entry.getValue()).getAsBoolean()));
    }

    public static String the(AccountCredential couple2) {
        if (couple2 != null) {
            if (couple2.the()) {
                MojangAuthenticator.the(couple2.be());

                return "§cYour name is now §8" + couple2.be() + "§c.";
            }

            MojangAuthenticationResult center$the = MojangAuthenticator.the(couple2.be(), couple2.and());
            if (center$the == center$the.LOGGED) {
                String username;

                couple2.the(username = MinecraftInstance.mc.getSession().getUsername());

                AccountsConfig home2 = LiquidBounce.it.have;

                LiquidBounce.it.be((FileConfigBase) home2);

                return "§cYour name is now §f§l" + username + "§c.";
            }
            if (center$the == center$the.WRONG_PASSWORD) {
                return "§cWrong password.";
            }
            if (center$the == center$the.NO_CONTACT) {
                return "§cCannot contact authentication server.";
            }
            if (center$the == center$the.INVALID_ACCOUNT_DATA) {
                return "§cInvalid username or password.";
            }
            if (center$the == center$the.MIGRATED) {
                return "§cAccount migrated.";
            }
            return "";
        }
        return "";
    }

    @Override
    public void initGui() {
        byte byteValue = 90;

        byte byteValue2 = 20;
        int width;

        byte byteValue3 = 80;
        byte byteValue4 = 70;
        byte byteValue5 = 5;
        width = this.representedScreen.getWidth();

        int intValue;

        int intValue2 = Math.max(width / 8, byteValue4);
        IClassProvider classProvider = MinecraftInstance.classProvider;

        int height;
        IFontRenderer fontRenderer = FontCatalog.and;
        height = this.representedScreen.getWidth() - intValue2 - 10;

        this.searchField = classProvider.createGuiTextField(2, fontRenderer, height, 10, intValue2, byteValue2);

        this.searchField.setMaxStringLength(Integer.MAX_VALUE);

        this.accountList = new AccountListWidget(this, this.representedScreen);

        this.accountList.represented.registerScrollButtons(7, 8);

        int intValue3 = -1;
        int intValue4 = 0;

        while (intValue4 < LiquidBounce.it.have.getAccounts().size()) {
            AccountCredential accountCredential = (AccountCredential) LiquidBounce.it.have.getAccounts().get(intValue4);
            if (!(accountCredential != null
                    && (!(accountCredential.and() != null && !accountCredential.and().isEmpty())
                                    && accountCredential.be() != null
                                    && accountCredential.be().equals(MinecraftInstance.mc.getSession().getUsername())
                            || accountCredential.of() != null
                                    && accountCredential.of().equals(MinecraftInstance.mc.getSession().getUsername())))) {
                intValue4++;
                continue;
            }

            intValue3 = intValue4;
            break;
        }

        byte byteValue6 = 0;
        byte byteValue7 = 0;

        this.accountList.elementClicked(intValue3, false, byteValue7, byteValue6);
        AccountListWidget accountList = this.accountList;
        AccountListWidget accountList2 = this.accountList;
        accountList.represented.scrollBy(intValue3 * accountList2.represented.getSlotHeight());

        List buttonList = this.representedScreen.getButtonList();
        IClassProvider classProvider2 = MinecraftInstance.classProvider;
        intValue = this.representedScreen.getWidth() - byteValue3;

        buttonList.add(classProvider2.createGuiButton(1, intValue, 46, byteValue4, byteValue2, "Add"));
        List buttonList2 = this.representedScreen.getButtonList();
        IClassProvider classProvider3 = MinecraftInstance.classProvider;
        intValue = this.representedScreen.getWidth() - byteValue3;

        buttonList2.add(classProvider3.createGuiButton(2, intValue, 70, byteValue4, byteValue2, "Remove"));
        List buttonList3 = this.representedScreen.getButtonList();

        buttonList3.add(MinecraftInstance.classProvider.createGuiButton(7, this.representedScreen.getWidth() - byteValue3, 94, byteValue4, byteValue2, "Import"));
        List buttonList4 = this.representedScreen.getButtonList();
        IClassProvider classProvider4 = MinecraftInstance.classProvider;

        intValue = this.representedScreen.getWidth() - byteValue3;

        buttonList4.add(classProvider4.createGuiButton(12, intValue, 118, byteValue4, byteValue2, "Export"));
        List buttonList5 = this.representedScreen.getButtonList();
        IClassProvider classProvider5 = MinecraftInstance.classProvider;

        int intValue5;

        intValue5 = this.representedScreen.getWidth() - byteValue3;

        buttonList5.add(classProvider5.createGuiButton(8, intValue5, 142, byteValue4, byteValue2, "Copy"));
        List buttonList6 = this.representedScreen.getButtonList();
        IClassProvider classProvider6 = MinecraftInstance.classProvider;
        intValue5 = this.representedScreen.getWidth() - byteValue3;
        height = this.representedScreen.getHeight();

        buttonList6.add(classProvider6.createGuiButton(0, intValue5, height - 65, byteValue4, byteValue2, "Back"));
        List buttonList7 = this.representedScreen.getButtonList();
        IGuiButton guiButton;
        IGuiButton guiButton2 = guiButton = MinecraftInstance.classProvider.createGuiButton(3, byteValue5, 46, byteValue, byteValue2, "Login");
        this.of = guiButton;
        buttonList7.add(guiButton2);
        List buttonList8 = this.representedScreen.getButtonList();

        IGuiButton guiButton3;
        IGuiButton guiButton4 = guiButton3 = MinecraftInstance.classProvider.createGuiButton(4, byteValue5, 70, byteValue, byteValue2, "Random");
        this.a = guiButton3;
        buttonList8.add(guiButton4);
        List buttonList9 = this.representedScreen.getButtonList();

        buttonList9.add(MinecraftInstance.classProvider.createGuiButton(6, byteValue5, 94, byteValue, byteValue2, "Direct Login"));
        List buttonList10 = this.representedScreen.getButtonList();

        buttonList10.add(MinecraftInstance.classProvider.createGuiButton(88, byteValue5, 118, byteValue, byteValue2, "Change Name"));

        if (AltAccountManagerScreen.enabledGenerators.getOrDefault("thealtening", true)) {
            List buttonList11 = this.representedScreen.getButtonList();

            buttonList11.add(MinecraftInstance.classProvider.createGuiButton(9, byteValue5, 171, byteValue, byteValue2, "TheAltening"));
        }

        List buttonList12 = this.representedScreen.getButtonList();

        buttonList12.add(MinecraftInstance.classProvider.createGuiButton(11, byteValue5, 224, byteValue, byteValue2, "Cape"));
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float f) {
        int intValue;

        String text;
        intValue = 0xFFFFFF;

        ((WrappedGuiScreen) this).representedScreen.drawBackground(0);

        AccountListWidget person$the = this.accountList;
        ((WrappedGuiSlot) person$the).represented.drawScreen(mouseX, mouseY, f);

        FontCatalog.and.drawCenteredString("AltManager", (float)((WrappedGuiScreen) this).representedScreen.getWidth() / 2.0f, 6.0F, intValue);

        if (!this.searchField.getText().isEmpty()) {
            text = "" + person$the.the(this.accountList).size() + " Search Results";
        } else {
            text = "" + LiquidBounce.it.have.getAccounts().size() + " Alts";
        }

        FontCatalog.be.drawCenteredString(text, (float)((WrappedGuiScreen) this).representedScreen.getWidth() / 2.0f, 18.0F, intValue);

        FontCatalog.be.drawCenteredString(this.statusMessage, (float)((WrappedGuiScreen) this).representedScreen.getWidth() / 2.0f, 32.0F, intValue);

        StringBuilder textBuilder = new StringBuilder();
        String username = MinecraftInstance.mc.getSession().getUsername();
        StringBuilder textBuilder2 = textBuilder.append("§7User: §a");
        FontCatalog.be.drawStringWithShadow(((Object) textBuilder2.append(username)).toString(), 6, 6, intValue);
        FontCatalog.be.drawStringWithShadow("§7Type: §aCracked", 6, 15, intValue);

        this.searchField.drawTextBox();

        if (!(!this.searchField.getText().isEmpty() || this.searchField.isFocused())) {
            FontCatalog.and.drawStringWithShadow("§7Search...", this.searchField.getXPosition() + 4, 17, intValue);
        }
        super.drawScreen(mouseX, mouseY, f);
    }

    @Override
    public void actionPerformed(IGuiButton iGuiButton) {
        if (!iGuiButton.getEnabled()) return;
        switch (iGuiButton.getId()) {
            case 8:
                {
                    AccountListWidget person$the = this.accountList;
                    if (person$the.the() != -1) {
                        AccountListWidget person$the2 = this.accountList;

                        AccountListWidget person$the3 = this.accountList;
                        if (person$the2.the() < ((WrappedGuiSlot) person$the3).getSize()) {
                            AccountListWidget person$the4 = this.accountList;
                            AccountCredential couple2 = (AccountCredential) person$the.the(this.accountList).get(person$the4.the());
                            if (couple2 == null) {
                                return;
                            }
                            Toolkit toolkit = Toolkit.getDefaultToolkit();

                            String text = couple2.be();

                            StringBuilder stringBuilder2 = new StringBuilder().append(text);

                            String text2 = couple2.and();
                            StringBuilder stringBuilder3 = stringBuilder2.append(":");
                            ClipboardOwner clipboardOwner = null;
                            StringSelection stringSelection = new StringSelection(((Object) stringBuilder3.append(text2)).toString());

                            toolkit.getSystemClipboard().setContents(stringSelection, clipboardOwner);

                            this.statusMessage = "§aCopied account into your clipboard.";
                            return;
                        }
                    }

                    this.statusMessage = "§cSelect an account.";
                    return;
                }
            case 88:
                {
                    MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(new ChangeNameScreen(this)));
                    return;
                }
            case 11:
                {
                    MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(new CapeSettingsScreen(this)));
                    return;
                }
            case 12:
                {
                    if (LiquidBounce.it.have.getAccounts().size() == 0) {
                        this.statusMessage = "§cThe list is empty.";
                        return;
                    }
                    File file = SystemTrayNotifier.be();
                    if (file == null) return;

                    if (file.isDirectory()) return;
                    try {
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        FileWriter fileWriter = new FileWriter(file);

                        Iterator iterator2 = LiquidBounce.it.have.getAccounts().iterator();
                        while (true) {
                            if (!iterator2.hasNext()) {
                                fileWriter.flush();
                                fileWriter.close();
                                JOptionPane.showMessageDialog(null, "Exported successfully!", "AltManager", 1);
                                return;
                            }
                            AccountCredential couple5 = (AccountCredential) iterator2.next();

                            if (!couple5.the()) {
                                String text3 = "" + couple5.be() + ":" + couple5.and() + "\r\n";

                                ((Writer) fileWriter).write(text3);
                                continue;
                            }

                            String text4 = "" + couple5.be() + "\r\n";

                            ((Writer) fileWriter).write(text4);
                        }
                    } catch (Exception exception) {
                        Exception exception2;

                        ((Throwable) (exception2 = exception)).printStackTrace();

                        StringBuilder stringBuilder = new StringBuilder();
                        Class<?> type = exception2.getClass();
                        String name = type.getName();

                        StringBuilder stringBuilder9 = stringBuilder.append("Exception class: ").append(name);

                        String message = ((Throwable) exception2).getMessage();

                        SystemTrayNotifier.the("Error", ((Object) stringBuilder9.append("\nMessage: ").append(message)).toString());
                    }
                    return;
                }
            default:
                {
                    return;
                }
            case 0:
                {
                    MinecraftInstance.mc.displayGuiScreen(this.returnScreen);
                    return;
                }
            case 1:
                {
                    MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(new AddAccountScreen(this)));
                    return;
                }
            case 2:
                {
                    AccountListWidget person$the = this.accountList;
                    if (person$the.the() != -1) {
                        AccountListWidget person$the5 = this.accountList;

                        AccountListWidget person$the6 = this.accountList;
                        if (person$the5.the() < ((WrappedGuiSlot) person$the6).getSize()) {
                            FileManager must4 = LiquidBounce.it;

                            AccountListWidget person$the7 = this.accountList;
                            AccountCredential couple10 = (AccountCredential) person$the.the(this.accountList).get(person$the7.the());

                            must4.have.removeAccount(couple10);

                            AccountsConfig home5 = LiquidBounce.it.have;

                            LiquidBounce.it.be((FileConfigBase) home5);

                            this.statusMessage = "§aThe account has been removed.";

                            person$the.the(this.accountList, this.searchField.getText());
                            return;
                        }
                    }

                    this.statusMessage = "§cSelect an account.";
                    return;
                }
            case 3:
                {
                    if (this.accountList.the() != -1) {
                        AccountListWidget person$the8 = this.accountList;

                        AccountListWidget person$the9 = this.accountList;
                        if (person$the8.the() < ((WrappedGuiSlot) person$the9).getSize()) {
                            Thread thread2;

                            this.of.setEnabled(false);

                            this.a.setEnabled(false);

                            (thread2 =
                                            new Thread(
                                                    () -> {
                                                        AltAccountManagerScreen person2 = this;

                                                        AltAccountManagerScreen person4 = this;
                                                        List loginAccounts = AccountListWidget.the(this.accountList);
                                                        AccountListWidget loginAccount = this.accountList;
                                                        AccountCredential couple2 = (AccountCredential) loginAccounts.get(loginAccount.the());
                                                        String text5 = "§aLogging in...";

                                                        this.statusMessage = text5;
                                                        String text6 = AltAccountManagerScreen.the(couple2);

                                                        this.statusMessage = text6;

                                                        this.of.setEnabled(true);

                                                        this.a.setEnabled(true);
                                                    },
                                                    "AltLogin")).start();
                            return;
                        }
                    }

                    this.statusMessage = "§cSelect an account.";
                    return;
                }
            case 4:
                {
                    Thread thread4;

                    if (AccountListWidget.the(this.accountList).size() <= 0) {
                        this.statusMessage = "§cThe list is empty.";
                        return;
                    }

                    int intValue = AccountListWidget.the(this.accountList).size();

                    int intValue2 = new Random().nextInt(intValue);

                    AccountListWidget person$the = this.accountList;
                    if (intValue2 < ((WrappedGuiSlot) person$the).getSize()) {
                        person$the.the(this.accountList, intValue2);
                    }

                    this.of.setEnabled(false);

                    this.a.setEnabled(false);

                    (thread4 =
                                    new Thread(
                                            () -> {
                                                AltAccountManagerScreen person2 = this;

                                                AccountCredential couple2 = (AccountCredential) person$the.the(this.accountList).get(intValue2);
                                                String text7 = "§aLogging in...";

                                                this.statusMessage = text7;
                                                String text8 = AltAccountManagerScreen.the(couple2);

                                                this.statusMessage = text8;

                                                this.of.setEnabled(true);

                                                this.a.setEnabled(true);
                                            },
                                            "AltLogin")).start();
                    return;
                }
            case 6:
                {
                    MinecraftInstance.mc.displayGuiScreen(MinecraftInstance.classProvider.wrapGuiScreen(new DirectLoginScreen(this)));
                    return;
                }
            case 7:
        }
        try {
            File file = SystemTrayNotifier.the();
            if (file == null) {
                return;
            }
            FileReader fileReader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            while (true) {
                BufferedReader bufferedReader2;
                String text9;
                if ((text9 = (bufferedReader2 = bufferedReader).readLine()) == null) {
                    fileReader.close();
                    bufferedReader.close();

                    AccountListWidget.the(this.accountList, this.searchField.getText());

                    AccountsConfig home6 = LiquidBounce.it.have;

                    LiquidBounce.it.be((FileConfigBase) home6);

                    this.statusMessage = "§aThe accounts were imported successfully.";
                    return;
                }

                String[] stringArray = text9.split(":", 2);

                if (LiquidBounce.it.have.containsUsername(stringArray[0])) continue;
                if (stringArray.length > 1) {
                    FileManager must10 = LiquidBounce.it;
                    String text10 = stringArray[1];
                    String text11 = stringArray[0];

                    must10.have.addAccountCredentials(text11, text10);
                    continue;
                }
                FileManager must11 = LiquidBounce.it;
                String text12 = stringArray[0];

                must11.have.addAccountNameOnly(text12);
            }
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    @Override
    public void keyTyped(char character, int intValue) {
        if (this.searchField.isFocused()) {
            this.searchField.textboxKeyTyped(character, intValue);
            AccountListWidget.the(this.accountList, this.searchField.getText());
        }

        int height;

        switch (intValue) {
            case 1:
                MinecraftInstance.mc.displayGuiScreen(this.returnScreen);
                return;
            case 28:
                AccountListWidget accountList;
                AccountListWidget accountListWidget = accountList = this.accountList;
                height = accountList.the();
                byte byteValue = 0;
                byte byteValue2 = 0;
                boolean flag = true;
                int intValue2 = height;
                AccountListWidget accountListWidget2 = accountListWidget;
                accountListWidget2.elementClicked(intValue2, flag, byteValue2, byteValue);
                break;
            case 200:
                AccountListWidget accountList2 = this.accountList;
                int intValue3 = accountList2.the() - 1;
                if (intValue3 < 0) {
                    intValue3 = 0;
                }

                byte byteValue3 = 0;
                byte byteValue4 = 0;
                boolean flag2 = false;
                AccountListWidget accountList3 = this.accountList;
                accountList3.elementClicked(intValue3, flag2, byteValue4, byteValue3);
                break;
            case 201:
                AccountListWidget accountList4 = this.accountList;
                accountList4.represented.scrollBy(-this.representedScreen.getHeight() + 100);
                return;
            case 208:
                AccountListWidget accountList5 = this.accountList;
                int size = accountList5.the() + 1;
                AccountListWidget accountList6 = this.accountList;
                if (size >= accountList6.getSize()) {
                    size = this.accountList.getSize() - 1;
                }

                byte byteValue5 = 0;
                byte byteValue6 = 0;
                boolean flag3 = false;
                AccountListWidget accountList7 = this.accountList;
                accountList7.elementClicked(size, flag3, byteValue6, byteValue5);
                break;
            case 209:
                AccountListWidget accountList8 = this.accountList;
                IGuiSlot represented = accountList8.represented;
                height = this.representedScreen.getHeight();
                short shortValue = 12800;
                ;;
                represented.scrollBy(height - 100);
        }

        this.representedScreen.superKeyTyped(character, intValue);
    }

    @Override
    public void handleMouseInput() {
        ((WrappedGuiScreen) this).representedScreen.superHandleMouseInput();

        ((WrappedGuiSlot) this.accountList).represented.handleMouseInput();
    }

    @Override
    public void mouseClicked(int intValue, int intValue2, int intValue3) {
        this.searchField.mouseClicked(intValue, intValue2, intValue3);

        ((WrappedGuiScreen) this).representedScreen.superMouseClicked(intValue, intValue2, intValue3);
    }

    @Override
    public void updateScreen() {
        this.searchField.updateCursorCounter();
    }

    static AccountListWidget the(AltAccountManagerScreen person2) {
        return person2.accountList;
    }

    static IGuiButton be(AltAccountManagerScreen person2) {
        return person2.of;
    }

    static IGuiButton and(AltAccountManagerScreen person2) {
        return person2.a;
    }

    static {
        enabledGenerators = new HashMap<String, Boolean>();
    }
}
