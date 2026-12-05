package net.ccbluex.liquidbounce.features.social;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.injection.backend.PacketImplKt;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;
import net.minecraft.network.handshake.client.C00Handshake;

public class MoreIrcClient implements Listenable {
    public static boolean running;
    public static Socket socket;
    public static OutputStreamWriter outputWriter;
    public static InputStreamReader inputReader;
    public static PrintWriter lineWriter;
    public static BufferedReader lineReader;
    private static String handshakeHost;

    private static void logChatMessage(String text) {
        ClientUtils.displayChatMessage("§f[§bMore IRC§f] " + text);
    }

    public static void connect() {
        running = false;
        socket = null;
        outputWriter = null;
        inputReader = null;
        lineWriter = null;
        lineReader = null;
    }

    private static void readMessages() {}

    public static String encodeBase64(String text) {
        byte[] byArray = text.getBytes(StandardCharsets.UTF_8);

        return Base64.getEncoder().encodeToString(byArray);
    }

    public static String decodeBase64(String text) {
        byte[] byArray = Base64.getDecoder().decode(text);
        return new String(byArray, StandardCharsets.UTF_8);
    }

    public static void sendEncodedLine(String text) {}

    public static void sendChatMessage(String text) {
        logChatMessage("Offline build: legacy IRC is disabled.");
    }

    public static void disconnect() {
        running = false;
        socket = null;
        outputWriter = null;
        inputReader = null;
        lineWriter = null;
        lineReader = null;
    }

    public static String getServerLabel() {
        Minecraft minecraft;

        minecraft = Minecraft.func_71410_x();
        if (minecraft.field_71441_e == null) {
            return "SingleWorld";
        }

        if (!minecraft.field_71441_e.field_72995_K) {
            return "SingleWorld";
        }
        if (minecraft.func_147104_D() == null) {
            return "SingleWorld";
        }

        if (minecraft.func_147104_D().field_78845_b.contains("hyt")) {
            return "hytpc.mc.netease.com";
        }

        if (MoreIrcClient.handshakeHost.equals("127.0.0.1")) {
            return "hytpc.mc.netease.com";
        }

        if (MoreIrcClient.handshakeHost.equalsIgnoreCase("localhost")) {
            return "hytpc.mc.netease.com";
        }

        return minecraft.func_147104_D().field_78845_b;
    }

    public static String getPlayerLabel() {
        if (Minecraft.func_71410_x().field_71439_g == null) {
            return "NULL";
        }

        if (MoreIrcClient.getServerLabel().contains("hyt"))
            return Minecraft.func_71410_x().field_71439_g.getDisplayNameString();
        return Minecraft.func_71410_x().field_71439_g.func_70005_c_();
    }

    @EventTarget
    public void onPacket(PacketEvent packetEvent) {
        String field_149598_b;

        Packet<?> packet = PacketImplKt.unwrap(packetEvent.getPacket());
        if (!(packet instanceof C00Handshake)) {
            return;
        }
        MoreIrcClient.handshakeHost = field_149598_b = ((C00Handshake) packet).field_149598_b;
    }

    @Override
    public boolean handleEvents() {
        return false;
    }

    static {
        String text;
        MoreIrcClient.running = false;
        MoreIrcClient.handshakeHost = text = "SingleWorld";
    }
}
