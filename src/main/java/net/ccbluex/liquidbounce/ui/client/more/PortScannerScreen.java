package net.ccbluex.liquidbounce.ui.client.more;

import java.awt.Color;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.swing.JOptionPane;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiTextField;
import net.ccbluex.liquidbounce.api.util.WrappedGuiScreen;
import net.ccbluex.liquidbounce.ui.client.accounts.TextFieldFocusCycler;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.system.SystemTrayNotifier;
import org.lwjgl.input.Keyboard;

public class PortScannerScreen extends WrappedGuiScreen {
    private final IGuiScreen the;
    private final List<Integer> be;
    private IGuiTextField and;
    private IGuiTextField of;
    private IGuiTextField a;
    private IGuiTextField in;
    private IGuiButton to;
    private boolean have;
    private String it;
    private String I;
    private int that;
    private int recoveredField_c714413fc60b;
    private int you;
    private int he;

    public PortScannerScreen(IGuiScreen iGuiScreen) {
        this.be = new ArrayList<Integer>();
        this.it = "§7Waiting...";
        this.the = iGuiScreen;
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);

        this.and = MinecraftInstance.classProvider.createGuiTextField(0, FontCatalog.and, ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 100, 60, 200, 20);

        this.and.setFocused(true);

        this.and.setMaxStringLength(Integer.MAX_VALUE);

        this.and.setText("localhost");

        this.of = MinecraftInstance.classProvider.createGuiTextField(1, FontCatalog.and, ((WrappedGuiScreen) this).representedScreen.getHeight() / 2 - 100, 90, 90, 20);

        this.of.setMaxStringLength(5);

        this.of.setText(String.valueOf(1));

        this.a = MinecraftInstance.classProvider.createGuiTextField(2, FontCatalog.and, ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 + 10, 90, 90, 20);

        this.a.setMaxStringLength(5);

        this.a.setText(String.valueOf(65535));

        this.in = MinecraftInstance.classProvider.createGuiTextField(3, FontCatalog.and, ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 100, 120, 200, 20);

        this.in.setMaxStringLength(Integer.MAX_VALUE);

        this.in.setText(String.valueOf(500));

        IGuiButton iGuiButton =
                MinecraftInstance.classProvider.createGuiButton(
                        1,
                        ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 100,
                        ((WrappedGuiScreen) this).representedScreen.getHeight() / 4 + 95,
                        !this.have ? "Start" : "Stop");

        this.to = iGuiButton;
        ((WrappedGuiScreen) this).representedScreen.getButtonList().add(iGuiButton);

        ((WrappedGuiScreen) this).representedScreen.getButtonList().add(
                        MinecraftInstance.classProvider.createGuiButton(
                                0,
                                ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 100,
                                ((WrappedGuiScreen) this).representedScreen.getHeight() / 4 + 120,
                                "Back"));

        ((WrappedGuiScreen) this).representedScreen.getButtonList().add(
                        MinecraftInstance.classProvider.createGuiButton(
                                2,
                                ((WrappedGuiScreen) this).representedScreen.getWidth() / 2 - 100,
                                ((WrappedGuiScreen) this).representedScreen.getHeight() / 4 + 155,
                                "Export"));
        super.initGui();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void drawScreen(int mouseX, int mouseY, float f) {
        String text;

        ((WrappedGuiScreen) this).representedScreen.drawBackground(0);

        FontCatalog.and.drawCenteredString("Port Scanner", (float)((WrappedGuiScreen) this).representedScreen.getWidth() / 2.0f, 34.0F, 0xFFFFFF);

        if (this.have) {
            text = "§7" + this.he + " §8/ §7" + this.recoveredField_c714413fc60b;
        } else {
            if (this.it == null) {
                text = "";
            } else {
                text = this.it;
            }
        }

        FontCatalog.be.drawCenteredString(
                text,
                (float) ((WrappedGuiScreen) this).representedScreen.getWidth() / 2.0f,
                (float) ((WrappedGuiScreen) this).representedScreen.getHeight() / 4.0F + 80.0F,
                0xFFFFFF);

        this.to.setDisplayString(!this.have ? "Start" : "Stop");

        this.and.drawTextBox();

        this.of.drawTextBox();

        this.a.drawTextBox();

        this.in.drawTextBox();
        FontCatalog.and.drawString("§c§lPorts:", 2, 2, ((Object) Color.WHITE).hashCode());

        List<Integer> list = this.be;
        synchronized (list) {
            try {
                int intValue = 12;

                Iterator iterator2 = this.be.iterator();
                while (iterator2.hasNext()) {
                    Integer intValue2 = (Integer) iterator2.next();
                    FontCatalog.be.drawString(String.valueOf(intValue2), 2, intValue, ((Object) Color.WHITE).hashCode());
                    intValue += FontCatalog.be.getFontHeight();
                }
            } catch (Throwable throwable) {
                Throwable throwable2 = throwable;
                throw Throwables.rethrow(throwable2);
            }
        }
        super.drawScreen(mouseX, mouseY, f);
    }

    @Override
    public void actionPerformed(IGuiButton button) {
        int intValue = button.getId();

        switch (intValue) {
            case 0:
                MinecraftInstance.mc.displayGuiScreen(this.the);
                break;
            case 1:
                if (this.have) {
                    this.have = false;
                } else {
                    this.I = this.and.getText();

                    if (this.I.isEmpty()) {
                        this.it = "§cInvalid host";
                        return;
                    }

                    try {
                        this.you = Integer.parseInt(this.of.getText());
                    } catch (NumberFormatException numberFormatException) {
                        this.it = "§cInvalid min port";
                        return;
                    }

                    try {
                        this.recoveredField_c714413fc60b = Integer.parseInt(this.a.getText());
                    } catch (NumberFormatException numberFormatException2) {
                        this.it = "§cInvalid max port";
                        return;
                    }

                    int intValue2;
                    try {
                        intValue2 = Integer.parseInt(this.in.getText());
                    } catch (NumberFormatException numberFormatException3) {
                        this.it = "§cInvalid threads";
                        return;
                    }

                    this.be.clear();

                    this.that = this.you - 1;

                    this.he = this.you;

                    for (int intValue3 = 0; intValue3 < intValue2; intValue3++) {
                        new Thread(this::the).start();
                    }

                    this.have = true;
                }

                String displayString;
                {
                    if (!this.have && !this.have) {
                        displayString = "Start";
                    } else {
                        displayString = "Stop";
                    }
                }

                this.to.setDisplayString(displayString);
                break;
            case 2:
                File file = SystemTrayNotifier.be();
                if (file == null || file.isDirectory()) {
                    return;
                }

                try {
                    if (!file.exists()) {
                        file.createNewFile();
                    }

                    FileWriter fileWriter = new FileWriter(file);

                    fileWriter.write("Portscan\r\n");

                    fileWriter.write("Host: " + this.I + "\r\n\r\n");

                    fileWriter.write("Ports (" + this.you + " - " + this.recoveredField_c714413fc60b + "):\r\n");

                    for (Integer intValue4 : this.be) {
                        fileWriter.write("" + intValue4 + "\r\n");
                    }

                    fileWriter.flush();
                    fileWriter.close();
                    JOptionPane.showMessageDialog(null, "Exported successfully!", "Port Scanner", 1);
                } catch (Exception exception) {
                    exception.printStackTrace();

                    StringBuilder textBuilder = new StringBuilder().append("Exception class: ");
                    Class type = exception.getClass();

                    SystemTrayNotifier.the("Error", textBuilder.append(type.getName()).append("\nMessage: ").append(exception.getMessage()).toString());
                }
        }

        try {
            super.actionPerformed(button);
        } catch (IOException error) {
            throw Throwables.rethrow(error);
        }
    }

    @Override
    public void keyTyped(char c, int keyCode) {
        if (1 == keyCode) {
            MinecraftInstance.mc.displayGuiScreen(this.the);
            return;
        }

        if (15 == keyCode) {
            TextFieldFocusCycler.focusNextTextField(this.and, this.of, this.a);
        }

        if (this.have) {
            return;
        }

        if (this.and.isFocused()) {
            this.and.textboxKeyTyped(c, keyCode);
        }

        if (this.of.isFocused() && !Character.isLetter(c)) {
            this.of.textboxKeyTyped(c, keyCode);
        }

        if (this.a.isFocused() && !Character.isLetter(c)) {
            this.a.textboxKeyTyped(c, keyCode);
        }

        if (this.in.isFocused() && !Character.isLetter(c)) {
            this.in.textboxKeyTyped(c, keyCode);
        }
        try {
            super.keyTyped(c, keyCode);
        } catch (IOException error) {
            throw Throwables.rethrow(error);
        }
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        this.and.mouseClicked(mouseX, mouseY, mouseButton);

        this.of.mouseClicked(mouseX, mouseY, mouseButton);

        this.a.mouseClicked(mouseX, mouseY, mouseButton);

        this.in.mouseClicked(mouseX, mouseY, mouseButton);
        try {
            super.mouseClicked(mouseX, mouseY, mouseButton);
        } catch (IOException error) {
            throw Throwables.rethrow(error);
        }
    }

    @Override
    public void updateScreen() {
        this.and.updateCursorCounter();

        this.of.updateCursorCounter();

        this.a.updateCursorCounter();

        this.in.updateCursorCounter();
        super.updateScreen();
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);

        this.have = false;
        super.onGuiClosed();
    }

    private void the() {
        try {
            while (this.have && this.that < this.recoveredField_c714413fc60b) {
                final int port = ++this.that;
                try {
                    final Socket socket = new Socket();
                    socket.connect(new InetSocketAddress(this.I, port), 500);
                    socket.close();
                    final List<Integer> results = this.be;
                    synchronized (results) {
                        if (!this.be.contains(port)) this.be.add(port);
                    }
                } catch (Exception ignored) {
                }
                if (this.he < port) this.he = port;
            }
            this.have = false;
            this.to.setDisplayString("Start");
        } catch (Exception error) {
            this.it = "§a§l" + error.getClass().getSimpleName() + ": §c" + error.getMessage();
        }
    }
}
