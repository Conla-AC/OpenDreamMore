package net.ccbluex.liquidbounce.utils;

import com.google.gson.JsonObject;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.INetworkManager;
import net.ccbluex.liquidbounce.api.minecraft.network.login.server.ISPacketEncryptionRequest;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@SideOnly(value = Side.CLIENT)
public final class ClientUtils extends MinecraftInstance {
    private static final Logger the;

    public static Logger getLogger() {
        return the;
    }

    public static void be() {
        LiquidBounce.wrapper.getFunctions().disableFastRender();
    }

    public static void the(
            INetworkManager iNetworkManager,
            SecretKey secretKey,
            PublicKey publicKey,
            ISPacketEncryptionRequest iSPacketEncryptionRequest) {
        iNetworkManager.sendPacket(
                MinecraftInstance.classProvider.createCPacketEncryptionResponse(secretKey, publicKey, iSPacketEncryptionRequest.getVerifyToken()),
                () -> {
                    iNetworkManager.enableEncryption(secretKey);
                    return null;
                });
    }

    public static void the(Object value) {
        the.info("[More] " + value);
    }

    public static void be(Object value) {
        the.debug("[More] " + value);
    }

    public static void and(Object value) {
        the.fatal("[More] " + value);
    }

    public static void of(Object value) {
        the.warn("[More] " + value);
    }

    public static void a(Object value) {
        the.error("[More] " + value);
    }

    public static WVec3 the(float f, float floatValue) {
        float floatValue2 = (float) Math.cos(-floatValue * 0.017453292F - 3.1415927F);
        float floatValue3 = (float) Math.sin(-floatValue * 0.017453292F - 3.1415927F);
        float floatValue4 = (float) Math.cos(-f * 0.017453292F);
        float floatValue5 = (float) Math.sin(-f * 0.017453292F);
        return new WVec3(floatValue3 * floatValue4, floatValue5, floatValue2 * floatValue4);
    }

    public static void displayChatMessage(String text) {
        if (MinecraftInstance.mc.getThePlayer() == null) {
            ClientUtils.getLogger().info("(MCChat)" + text);
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("text", text);
        MinecraftInstance.mc.getThePlayer().addChatMessage(LiquidBounce.wrapper.getFunctions().jsonToComponent(jsonObject.toString()));
    }

    static {
        the = LogManager.getLogger("LiquidBounce");
    }
}
