package net.ccbluex.liquidbounce.ui.client.accounts;

import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiTextField;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.features.account.AccountCredential;
import net.ccbluex.liquidbounce.file.configs.AccountsConfig;
import net.ccbluex.liquidbounce.file.configs.FileConfigBase;
import net.ccbluex.liquidbounce.file.configs.FileManager;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import org.lwjgl.input.Keyboard;

public class AddAccountScreen extends WrappedGuiScreen {
    private final AltAccountManagerScreen the;
    private IGuiButton be;
    private IGuiButton and;
    private IGuiTextField usernameField;
    private IGuiTextField passwordField;
    private String statusMessage;

    public AddAccountScreen(AltAccountManagerScreen person2) {
        this.statusMessage = "§7Idle...";
        this.the = person2;
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);

        IGuiButton iGuiButton =
                MinecraftInstance.classProvider.createGuiButton(
                        1,
                        ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 100,
                        ((WrappedGuiScreen) this).representedScreen.getHeight() / 4 + 72,
                        "Add");

        this.be = iGuiButton;
        ((WrappedGuiScreen) this).representedScreen.getButtonList().add(iGuiButton);

        IGuiButton iGuiButton2 =
                MinecraftInstance.classProvider.createGuiButton(
                        2,
                        ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 100,
                        ((WrappedGuiScreen) this).representedScreen.getHeight() / 4 + 96,
                        "Clipboard");

        this.and = iGuiButton2;
        ((WrappedGuiScreen) this).representedScreen.getButtonList().add(iGuiButton2);

        ((WrappedGuiScreen) this).representedScreen.getButtonList().add(
                        MinecraftInstance.classProvider.createGuiButton(
                                0,
                                ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 100,
                                ((WrappedGuiScreen) this).representedScreen.getHeight() / 4 + 120,
                                "Back"));

        this.usernameField = MinecraftInstance.classProvider.createGuiTextField(2, FontCatalog.and, ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 100, 60, 200, 20);

        this.usernameField.setFocused(true);

        this.usernameField.setMaxStringLength(Integer.MAX_VALUE);

        this.passwordField =
                MinecraftInstance.classProvider.createGuiPasswordField(3, FontCatalog.and, ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 100, 85, 200, 20);

        this.passwordField.setMaxStringLength(Integer.MAX_VALUE);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float f) {
        String statusMessage;

        ((WrappedGuiScreen) this).representedScreen.drawBackground(0);

        RenderUtilities.the(30, 30, ((WrappedGuiScreen) this).representedScreen.getWidth() - 30, ((WrappedGuiScreen) this).representedScreen.getHeight() - 30, Integer.MIN_VALUE);

        FontCatalog.and.drawCenteredString("Add Account", (float)((WrappedGuiScreen) this).representedScreen.getWidth() / 2.0f, 34.0F, 0xFFFFFF);

        if (this.statusMessage == null) {
            statusMessage = "";
        } else {
            statusMessage = this.statusMessage;
        }

        FontCatalog.be.drawCenteredString(
                statusMessage,
                (float) ((WrappedGuiScreen) this).representedScreen.getWidth() / 2.0f,
                (float) ((WrappedGuiScreen) this).representedScreen.getHeight() / 4.0F + 60.0F,
                0xFFFFFF);

        this.usernameField.drawTextBox();

        this.passwordField.drawTextBox();

        if (this.usernameField.getText().isEmpty() && !this.usernameField.isFocused()) {
            FontCatalog.and.drawCenteredString("§7Username / E-Mail", ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 55, 66.0F, 0xFFFFFF);
        }

        if (this.passwordField.getText().isEmpty() && !this.passwordField.isFocused()) {
            FontCatalog.and.drawCenteredString("§7Password", ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 74, 91.0F, 0xFFFFFF);
        }
        super.drawScreen(mouseX, mouseY, f);
    }

    @Override
    public void actionPerformed(IGuiButton iGuiButton) {
        UnsupportedFlavorException unsupportedFlavorException;

        if (!iGuiButton.getEnabled()) {
            return;
        }

        switch (iGuiButton.getId()) {
            default:
                {
                    return;
                }
            case 0:
                {
                    AltAccountManagerScreen person2 = this.the;
                    MinecraftInstance.mc.displayGuiScreen(((WrappedGuiScreen) person2).representedScreen);
                    return;
                }
            case 1:
                {
                    FileManager must2 = LiquidBounce.it;

                    String text = this.usernameField.getText();

                    if (!must2.have.containsUsername(text)) {
                        this.the(this.usernameField.getText(), this.passwordField.getText());
                        return;
                    }

                    this.statusMessage = "§cThe account has already been added.";
                    return;
                }
            case 2:
        }
        try {
            Toolkit toolkit = Toolkit.getDefaultToolkit();
            DataFlavor dataFlavor = DataFlavor.stringFlavor;

            String data = (String) toolkit.getSystemClipboard().getData(dataFlavor);

            String[] stringArray = data.split(":", 2);

            if (data.contains(":") && stringArray.length == 2) {
                this.the(stringArray[0], stringArray[1]);
                return;
            }

            this.statusMessage = "§cInvalid clipboard data. (Use: E-Mail:Password)";
            return;
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        } catch (UnsupportedFlavorException unsupportedFlavorException2) {
            unsupportedFlavorException = unsupportedFlavorException2;

            this.statusMessage = "§cClipboard flavor unsupported!";
        }
        ClientUtils.getLogger().error("Failed to read data from clipboard.", (Throwable) unsupportedFlavorException);
    }

    @Override
    public void keyTyped(char c, int keyCode) {
        switch (keyCode) {
            case 15:
                {
                    TextFieldFocusCycler.focusNextTextField(this.usernameField, this.passwordField);
                    return;
                }
            case 28:
                {
                    IGuiButton iGuiButton = this.be;

                    try {
                        ((WrappedGuiScreen) this).actionPerformed(iGuiButton);
                    } catch (IOException exception) {
                        throw Throwables.rethrow(exception);
                    }
                    return;
                }
            default:
                {
                    if (this.usernameField.isFocused()) {
                        this.usernameField.textboxKeyTyped(c, keyCode);
                    }

                    if (this.passwordField.isFocused()) {
                        this.passwordField.textboxKeyTyped(c, keyCode);
                    }
                    try {
                        super.keyTyped(c, keyCode);
                    } catch (IOException exception) {
                        throw Throwables.rethrow(exception);
                    }
                    return;
                }
            case 1:
        }

        AltAccountManagerScreen person2 = this.the;
        MinecraftInstance.mc.displayGuiScreen(((WrappedGuiScreen) person2).representedScreen);
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        this.usernameField.mouseClicked(mouseX, mouseY, mouseButton);

        this.passwordField.mouseClicked(mouseX, mouseY, mouseButton);
        try {
            super.mouseClicked(mouseX, mouseY, mouseButton);
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    @Override
    public void updateScreen() {
        this.usernameField.updateCursorCounter();

        this.passwordField.updateCursorCounter();
        super.updateScreen();
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
    }

    private void the(String text, String text2) {
        if (!LiquidBounce.it.have.containsUsername(text)) {
            this.be.setEnabled(false);

            this.and.setEnabled(false);
            AccountCredential couple2 = new AccountCredential(text, text2);

            new Thread(
                            () -> {
                                AddAccountScreen workerArt = this;
                                FileManager workerMust = LiquidBounce.it;
                                AccountsConfig workerHome = workerMust.have;
                                workerHome.getAccounts().add(couple2);
                                FileManager must3 = LiquidBounce.it;
                                AccountsConfig home3 = must3.have;
                                FileManager must4 = LiquidBounce.it;
                                must4.be((FileConfigBase) home3);
                                String successMessage = "§aThe account has been added.";

                                this.statusMessage = successMessage;

                                String sessionStatus = this.statusMessage;
                                AltAccountManagerScreen person2 = this.the;
                                person2.statusMessage = sessionStatus;

                                AltAccountManagerScreen person3 = this.the;
                                MinecraftInstance.mc.displayGuiScreen(((WrappedGuiScreen) person3).representedScreen);
                            }).start();
            return;
        }

        this.statusMessage = "§cThe account has already been added.";
    }
}
