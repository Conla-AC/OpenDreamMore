package net.ccbluex.liquidbounce.features.module.modules.misc;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.misc.hytjoin.packets.ClientHandshakeSignal;
import net.ccbluex.liquidbounce.network.custom.CustomPayloadHandler;
import net.ccbluex.liquidbounce.network.custom.JoinVersionPacketHandler;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.CryptoUtils;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.system.HardwareIdUtils;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLEventChannel;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "HYTJoin4v4", description = "IDK.", category = ModuleCategory.MISC)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class HYTJoin4v4 extends Module {
    private static FMLEventChannel channel;
    private boolean listenersRegistered;
    @NotNull private static final HashMap<Integer, CustomPayloadHandler> packetMap;
    private static String baseCode;
    public static final HYTJoin4v4 the;

    @NotNull
    public final HashMap getPacketMap() {
        return packetMap;
    }

    @Override
    public void onEnable() {
        if (this.listenersRegistered) return;
        // Forge retains registered channels after a module is disabled.
        if (channel == null) {
            channel = NetworkRegistry.INSTANCE.newEventDrivenChannel("germplugin-netease");
        }
        init();
        this.listenersRegistered = true;
        channel.register(this);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @Override
    public void onDisable() {
        if (!this.listenersRegistered) return;
        if (channel != null) channel.unregister(this);
        MinecraftForge.EVENT_BUS.unregister(this);
        this.listenersRegistered = false;
    }

    @JvmStatic
    public static final void init() {
        CustomPayloadHandler special2 = new JoinVersionPacketHandler();

        the.the(special2);
        CustomPayloadHandler special3 = new ClientHandshakeSignal();

        the.the(special3);
    }

    public final void the(@NotNull CustomPayloadHandler special2) {
        Intrinsics.checkParameterIsNotNull(special2, "");
        ((Map) packetMap).put(special2.be(), special2);
    }

    private final char[] getCodeList() {
        int index;
        Object cArray82;
        Object value;
        Object value2;
        Object value3;
        char[] cArray;

        cArray = new char[] {49, 50, 51};
        String text = CryptoUtils.the(this.listCode().toString());
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        value3 = text;

        value2 = value3;
        if (value2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        try {
            char[] cArray3 = ((String) value2).toCharArray();
            Intrinsics.checkExpressionValueIsNotNull(cArray3, "");
            cArray = cArray3;
        } catch (Exception exception) {
            ((Throwable) (value3 = exception)).printStackTrace();
        }

        value3 = new char[] {52, 53, 54};
        try {
            String text2 = CryptoUtils.the(HardwareIdUtils.the());
            Intrinsics.checkExpressionValueIsNotNull(text2, "");
            value = text2;

            Object value4 = value;
            if (value4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            char[] cArray5 = ((String) value4).toCharArray();
            Intrinsics.checkExpressionValueIsNotNull(cArray5, "");
            value3 = cArray5;
        } catch (Exception exception) {
            ((Throwable) (value = exception)).printStackTrace();
        }

        value = new char[] {55, 56, 57};
        try {
            String text3 = CryptoUtils.the(HardwareIdUtils.be());
            Intrinsics.checkExpressionValueIsNotNull(text3, "");
            cArray82 = text3;
            index = 0;
            String text4 = (String) cArray82;
            if (text4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            char[] cArray7 = text4.toCharArray();
            Intrinsics.checkExpressionValueIsNotNull(cArray7, "");
            value = cArray7;
        } catch (Exception exception) {
            ((Throwable) exception).printStackTrace();
        }
        char[] cArray8 = CryptoUtils.the(cArray, (char[]) value3, (char[]) value);
        Intrinsics.checkExpressionValueIsNotNull(cArray8, "");
        cArray82 = cArray8;
        index = 0;
        int length = ((char[]) cArray82).length;
        for (; (index < length); ++index) {
            ((char[]) cArray82)[index] = Character.toUpperCase(((char[]) cArray82)[index]);
        }
        return (char[]) cArray82;
    }

    private final List listCode() {
        ArrayList addresses = new ArrayList();
        StringBuilder formatted = new StringBuilder();
        try {
            Enumeration interfaces = NetworkInterface.getNetworkInterfaces();
            while (interfaces.hasMoreElements()) {
                NetworkInterface networkInterface = (NetworkInterface) interfaces.nextElement();
                Intrinsics.checkExpressionValueIsNotNull(networkInterface, "");
                Iterator iterator = networkInterface.getInterfaceAddresses().iterator();
                while (iterator.hasNext()) {
                    // Preserve the additional original enumeration read; changing it is a separate
                    // bug fix.
                    Intrinsics.checkExpressionValueIsNotNull((NetworkInterface) interfaces.nextElement(), "");
                    InetAddress address = ((InterfaceAddress) iterator.next()).getAddress();
                    Intrinsics.checkExpressionValueIsNotNull(address, "");
                    if (address.isLinkLocalAddress()) {
                        continue;
                    }
                    NetworkInterface owner = NetworkInterface.getByInetAddress(address);
                    Intrinsics.checkExpressionValueIsNotNull(owner, "");
                    if (owner != null) {
                        byte[] hardwareAddress = owner.getHardwareAddress();
                        Intrinsics.checkExpressionValueIsNotNull(hardwareAddress, "");
                        if (hardwareAddress != null) {
                            formatted.delete(0, formatted.length());
                            for (int index = 0; index < hardwareAddress.length; index++) {
                                Object[] values = new Object[] { hardwareAddress[index], index < hardwareAddress.length - 1 ? "-" : "" };
                                String value = String.format("%02X%s", Arrays.copyOf(values, values.length));
                                Intrinsics.checkExpressionValueIsNotNull(value, "");
                                formatted.append(value);
                            }
                            if (!addresses.contains(formatted.toString())) {
                                addresses.add(formatted.toString());
                            }
                        }
                    }
                }
            }
        } catch (Exception failure) {
            failure.printStackTrace();
        }
        return addresses;
    }

    @Nullable
    public final String getBasePacket() {
        if (baseCode == null) {
            String text;
            char[] cArray = this.getCodeList();
            Base64.Encoder encoder = Base64.getEncoder();

            Object byArray2 = new String(cArray);
            String text2 = StringsKt__StringsJVMKt.replace((String) byArray2, "\r\n", "", false);
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkExpressionValueIsNotNull(charset, "");

            if (text2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            byte[] byArray = text2.getBytes(charset);
            Intrinsics.checkExpressionValueIsNotNull(byArray, "");
            Object value = byArray2 = (Object) byArray;

            baseCode = text = encoder.encodeToString((byte[]) value);
        }
        return baseCode;
    }

    @SubscribeEvent
    public final void onPacket(
            @NotNull FMLNetworkEvent.ClientCustomPacketEvent clientCustomPacketEvent) {
        Intrinsics.checkParameterIsNotNull(clientCustomPacketEvent, "");
        ByteBuf byteBuf = clientCustomPacketEvent.getPacket().payload();
        Intrinsics.checkExpressionValueIsNotNull(byteBuf, "");
        this.writePacket(byteBuf);
    }

    private final void writePacket(ByteBuf byteBuf) {
        PacketBuffer packetBuffer = new PacketBuffer(byteBuf);
        int intValue = packetBuffer.readInt();

        ClientUtils.the((Object) ("Packet write, Id:" + intValue));
        CustomPayloadHandler special2 = (CustomPayloadHandler) packetMap.get(intValue);

        if (special2 == null) {
            Intrinsics.throwNpe();
        }
        special2.be(packetBuffer);
        special2.the();
    }

    public final void be(@NotNull CustomPayloadHandler special2) {
        Intrinsics.checkParameterIsNotNull(special2, "");
        PacketBuffer packetBuffer = new PacketBuffer(Unpooled.buffer());
        packetBuffer.writeInt(special2.be());
        special2.the(packetBuffer);

        ClientUtils.the((Object) ("Packet send, Id:" + special2.be()));
        FMLProxyPacket fMLProxyPacket = new FMLProxyPacket(packetBuffer, "germmod-netease");
        FMLEventChannel fMLEventChannel = channel;
        if (fMLEventChannel == null) return;
        fMLEventChannel.sendToServer(fMLProxyPacket);
    }

    private HYTJoin4v4() {}

    static {
        HYTJoin4v4 hYTJoin4v4;
        the = hYTJoin4v4 = new HYTJoin4v4();

        packetMap = new HashMap();
    }
}
