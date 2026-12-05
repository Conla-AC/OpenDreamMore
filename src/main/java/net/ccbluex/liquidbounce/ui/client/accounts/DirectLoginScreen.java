package net.ccbluex.liquidbounce.ui.client.accounts;

import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiTextField;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.features.account.AccountCredential;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import org.lwjgl.input.Keyboard;

public class DirectLoginScreen extends WrappedGuiScreen {
    private final IGuiScreen the;
    private IGuiButton be;
    private IGuiButton and;
    private IGuiTextField usernameField;
    private IGuiTextField passwordField;
    private String statusMessage;

    public DirectLoginScreen(AltAccountManagerScreen person2) {
        this.statusMessage = "§7Idle...";

        this.the = ((WrappedGuiScreen) person2).representedScreen;
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);

        IGuiButton iGuiButton =
                MinecraftInstance.classProvider.createGuiButton(
                        1,
                        ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2 - 100,
                        ((WrappedGuiScreen) this).getRepresentedScreen().getHeight() / 4 + 72,
                        "Login");

        this.be = iGuiButton;
        ((WrappedGuiScreen) this).getRepresentedScreen().getButtonList().add(iGuiButton);

        IGuiButton iGuiButton2 =
                MinecraftInstance.classProvider.createGuiButton(
                        2,
                        ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2 - 100,
                        ((WrappedGuiScreen) this).getRepresentedScreen().getHeight() / 4 + 96,
                        "Clipboard Login");

        this.and = iGuiButton2;
        ((WrappedGuiScreen) this).getRepresentedScreen().getButtonList().add(iGuiButton2);

        ((WrappedGuiScreen) this).getRepresentedScreen().getButtonList().add(
                        MinecraftInstance.classProvider.createGuiButton(
                                0,
                                ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2
                                        - 100,
                                ((WrappedGuiScreen) this).getRepresentedScreen().getHeight() / 4
                                        + 120,
                                "Back"));

        this.usernameField =
                MinecraftInstance.classProvider.createGuiTextField(2, FontCatalog.and, ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2 - 100, 60, 200, 20);

        this.usernameField.setFocused(true);

        this.usernameField.setMaxStringLength(Integer.MAX_VALUE);

        this.passwordField =
                MinecraftInstance.classProvider.createGuiPasswordField(3, FontCatalog.and, ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2 - 100, 85, 200, 20);

        this.passwordField.setMaxStringLength(Integer.MAX_VALUE);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float f) {
        String statusMessage;

        ((WrappedGuiScreen) this).getRepresentedScreen().drawBackground(0);

        RenderUtilities.the(
                30,
                30,
                ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() - 30,
                ((WrappedGuiScreen) this).getRepresentedScreen().getHeight() - 30,
                Integer.MIN_VALUE);

        FontCatalog.and.drawCenteredString("Direct Login", (float)((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2.0f, 34.0F, 0xFFFFFF);

        if (this.statusMessage != null) {
            statusMessage = this.statusMessage;
        } else {
            statusMessage = "";
        }

        FontCatalog.be.drawCenteredString(
                statusMessage,
                (float) ((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2.0f,
                (float) ((WrappedGuiScreen) this).getRepresentedScreen().getHeight() / 4.0F + 60.0F,
                0xFFFFFF);

        this.usernameField.drawTextBox();

        this.passwordField.drawTextBox();

        if (this.usernameField.getText().isEmpty() && !this.usernameField.isFocused()) {
            FontCatalog.and.drawCenteredString("§7Username / E-Mail", (float)((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2.0f - 55.0F, 66.0F, 0xFFFFFF);
        }

        if (this.passwordField.getText().isEmpty() && !this.passwordField.isFocused()) {
            FontCatalog.and.drawCenteredString("§7Password", (float)((WrappedGuiScreen) this).getRepresentedScreen().getWidth() / 2.0f - 74.0F, 91.0F, 0xFFFFFF);
        }
        super.drawScreen(mouseX, mouseY, f);
    }

    @Override
    public void actionPerformed(IGuiButton guiButton) {
        int intValue = guiButton.getEnabled() ? 1 : 0;
        if (intValue != 0) {
            intValue = guiButton.getId();

            switch (intValue) {
                case 2:
                    try {
                        String data = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);

                        byte byteValue = 2;

                        String[] stringArray = data.split(":", byteValue);

                        if (data.contains(":") && stringArray.length == 2) {
                            this.be.setEnabled(false);
                            this.and.setEnabled(false);

                            new Thread(() -> this.the(stringArray)).start();
                            break;
                        }

                        this.statusMessage = "§cInvalid clipboard data. (Use: E-Mail:Password)";
                        return;
                    } catch (UnsupportedFlavorException unsupportedFlavorException) {
                        this.statusMessage = "§cClipboard flavor unsupported!";
                        ClientUtils.getLogger().error("Failed to read data from clipboard.", (Throwable) unsupportedFlavorException);
                    } catch (IOException ioException) {
                        this.statusMessage = "§cUnknown error! (See log)";
                        ClientUtils.getLogger().error(ioException);
                    }
                    break;
                case 1:
                    String text = this.usernameField.getText();
                    if (text.isEmpty()) {
                        this.statusMessage = "§cYou have to fill in both fields!";
                        return;
                    }

                    this.be.setEnabled(false);
                    this.and.setEnabled(false);
                    Thread thread = new Thread(this::the);
                    thread.start();
                    break;
                case 0:
                    MinecraftInstance.mc.displayGuiScreen(this.the);
            }

            return;
        }
    }

    @Override
    public void keyTyped(char c, int keyCode) {
        switch (keyCode) {
            case 1:
                {
                    MinecraftInstance.mc.displayGuiScreen(this.the);
                    return;
                }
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
        }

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
        super.onGuiClosed();
    }

    private void the(String[] stringArray) {
        this.statusMessage = "§aLogging in...";

        this.statusMessage = AltAccountManagerScreen.the(new AccountCredential(stringArray[0], stringArray[1]));

        this.be.setEnabled(true);

        this.and.setEnabled(true);
    }

    private void the() {
        this.statusMessage = "§aLogging in...";

        if (this.passwordField.getText().isEmpty()) {
            this.statusMessage = AltAccountManagerScreen.the(new AccountCredential(ColorUtils.be(this.usernameField.getText())));
        } else {
            this.statusMessage = AltAccountManagerScreen.the(new AccountCredential(this.usernameField.getText(), this.passwordField.getText()));
        }

        this.be.setEnabled(true);

        this.and.setEnabled(true);
    }
}
