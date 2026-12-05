package net.ccbluex.liquidbounce.ui.client.accounts;

import java.io.IOException;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiTextField;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.event.SessionEvent;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import org.lwjgl.input.Keyboard;

public class ChangeNameScreen extends WrappedGuiScreen {
    private final AltAccountManagerScreen the;
    private IGuiTextField usernameField;
    private String statusMessage;

    public ChangeNameScreen(AltAccountManagerScreen person2) {
        this.the = person2;
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);

        ((WrappedGuiScreen) this).representedScreen.getButtonList().add(
                        MinecraftInstance.classProvider.createGuiButton(
                                1,
                                ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 100,
                                ((WrappedGuiScreen) this).representedScreen.getHeight() / 4 + 96,
                                "Change"));

        ((WrappedGuiScreen) this).representedScreen.getButtonList().add(
                        MinecraftInstance.classProvider.createGuiButton(
                                0,
                                ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 100,
                                ((WrappedGuiScreen) this).representedScreen.getHeight() / 4 + 120,
                                "Back"));

        this.usernameField = MinecraftInstance.classProvider.createGuiTextField(2, FontCatalog.and, ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 100, 60, 200, 20);

        this.usernameField.setFocused(true);

        this.usernameField.setText(MinecraftInstance.mc.getSession().getUsername());

        this.usernameField.setMaxStringLength(16);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float f) {
        String statusMessage;

        ((WrappedGuiScreen) this).representedScreen.drawBackground(0);

        RenderUtilities.the(30, 30, ((WrappedGuiScreen) this).representedScreen.getWidth() - 30, ((WrappedGuiScreen) this).representedScreen.getHeight() - 30, Integer.MIN_VALUE);

        FontCatalog.and.drawCenteredString("Change Name", (float)((WrappedGuiScreen) this).representedScreen.getWidth() / 2.0f, 34.0F, 0xFFFFFF);

        if (this.statusMessage == null) {
            statusMessage = "";
        } else {
            statusMessage = this.statusMessage;
        }

        FontCatalog.and.drawCenteredString(
                statusMessage,
                (float) ((WrappedGuiScreen) this).representedScreen.getWidth() / 2.0f,
                (float) ((WrappedGuiScreen) this).representedScreen.getHeight() / 4.0F + 84.0F,
                0xFFFFFF);

        this.usernameField.drawTextBox();

        if (this.usernameField.getText().isEmpty() && !this.usernameField.isFocused()) {
            FontCatalog.and.drawCenteredString("§7Username", (float)((WrappedGuiScreen) this).representedScreen.getWidth() / 2.0f - 74.0F, 66.0F, 0xFFFFFF);
        }
        super.drawScreen(mouseX, mouseY, f);
    }

    @Override
    public void actionPerformed(IGuiButton iGuiButton) {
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
        }

        if (this.usernameField.getText().isEmpty()) {
            this.statusMessage = "§cEnter a name!";
            return;
        }

        String username = MinecraftInstance.mc.getSession().getUsername();

        if (!this.usernameField.getText().equalsIgnoreCase(username)) {
            this.statusMessage = "§cJust change the upper and lower case!";
            return;
        }

        MinecraftInstance.mc.setSession(
                MinecraftInstance.classProvider.createSession(
                        this.usernameField.getText(),
                        MinecraftInstance.mc.getSession().getPlayerId(),
                        MinecraftInstance.mc.getSession().getToken(),
                        MinecraftInstance.mc.getSession().getSessionType()));
        SessionEvent sessionEvent = new SessionEvent();

        LiquidBounce.eventManager.callEvent(sessionEvent);

        this.statusMessage = "§aChanged name to §7" + this.usernameField.getText() + "§c.";

        String statusMessage = this.statusMessage;
        AltAccountManagerScreen person3 = this.the;
        person3.statusMessage = statusMessage;

        AltAccountManagerScreen person4 = this.the;
        MinecraftInstance.mc.displayGuiScreen(((WrappedGuiScreen) person4).representedScreen);
    }

    @Override
    public void keyTyped(char c, int keyCode) {
        if (1 != keyCode) {
            if (this.usernameField.isFocused()) {
                this.usernameField.textboxKeyTyped(c, keyCode);
            }
            try {
                super.keyTyped(c, keyCode);
            } catch (IOException exception) {
                throw Throwables.rethrow(exception);
            }
            return;
        }

        AltAccountManagerScreen person2 = this.the;
        MinecraftInstance.mc.displayGuiScreen(((WrappedGuiScreen) person2).getRepresentedScreen());
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        this.usernameField.mouseClicked(mouseX, mouseY, mouseButton);
        try {
            super.mouseClicked(mouseX, mouseY, mouseButton);
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    @Override
    public void updateScreen() {
        this.usernameField.updateCursorCounter();
        super.updateScreen();
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
        super.onGuiClosed();
    }
}
