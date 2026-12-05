package net.ccbluex.liquidbounce.utils.system;

import java.awt.AWTException;
import java.awt.Component;
import java.awt.Desktop;
import java.awt.SystemTray;
import java.awt.Toolkit;
import java.awt.TrayIcon;
import java.awt.Window;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;

public final class SystemTrayNotifier extends MinecraftInstance {
    public static void the(String text, String text2) {
        JOptionPane.showMessageDialog(null, text2, text, 0);
    }

    public static void the(String text) {
        try {
            URI uRI = new URI(text);

            Desktop.getDesktop().browse(uRI);
            return;
        } catch (IOException | URISyntaxException exception) {
            Exception exception2;

            ((Throwable) (exception2 = exception)).printStackTrace();
            return;
        }
    }

    public static void the(String text, String text2, TrayIcon.MessageType messageType, Long l) {
        System.out.println(text2);
        if (!SystemTray.isSupported()) {
            ClientUtils.a("SystemTray isn't supported!");
            return;
        }

        Toolkit toolkit = Toolkit.getDefaultToolkit();
        TrayIcon trayIcon = new TrayIcon(toolkit.createImage("icon.png"), text);

        trayIcon.setImageAutoSize(true);
        try {
            SystemTray.getSystemTray().add(trayIcon);
        } catch (AWTException aWTException) {
            AWTException aWTException2 = aWTException;
            throw new RuntimeException(aWTException2);
        }

        trayIcon.displayMessage(text, text2, messageType);

        if (((Number) l).longValue() < 0L) return;

        new Thread(
                        () -> {
                            try {
                                Long delayValue = l;
                                Thread.sleep(((Number) delayValue).longValue());
                            } catch (InterruptedException interruptedException) {
                                InterruptedException interruptedException2;
                                InterruptedException interruptedException3 = interruptedException2 = interruptedException;
                                ((Throwable) interruptedException3).printStackTrace();
                            }
                            TrayIcon iconToRemove = trayIcon;
                            SystemTray systemTray = SystemTray.getSystemTray();
                            systemTray.remove(iconToRemove);
                        }).start();
    }

    public static File the() {
        if (MinecraftInstance.mc.isFullScreen()) {
            MinecraftInstance.mc.toggleFullscreen();
        }
        JFileChooser jFileChooser = new JFileChooser();
        JFrame jFrame = new JFrame();

        jFileChooser.setFileSelectionMode(0);

        ((Component) jFrame).setVisible(true);

        ((Window) jFrame).toFront();

        ((Component) jFrame).setVisible(false);

        int intValue = jFileChooser.showOpenDialog(jFrame);

        ((Window) jFrame).dispose();
        if (intValue != 0) return null;

        return jFileChooser.getSelectedFile();
    }

    public static File be() {
        if (MinecraftInstance.mc.isFullScreen()) {
            MinecraftInstance.mc.toggleFullscreen();
        }
        JFileChooser jFileChooser = new JFileChooser();
        JFrame jFrame = new JFrame();

        jFileChooser.setFileSelectionMode(0);

        ((Component) jFrame).setVisible(true);

        ((Window) jFrame).toFront();

        ((Component) jFrame).setVisible(false);

        int intValue = jFileChooser.showSaveDialog(jFrame);

        ((Window) jFrame).dispose();
        if (intValue != 0) {
            return null;
        }

        return jFileChooser.getSelectedFile();
    }
}
