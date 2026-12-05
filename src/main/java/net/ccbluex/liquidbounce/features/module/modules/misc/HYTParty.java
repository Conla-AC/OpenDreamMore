package net.ccbluex.liquidbounce.features.module.modules.misc;

import com.google.gson.JsonParser;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.ui.client.ListSwitcher;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.CPacketCustomPayload;
import net.minecraft.network.play.server.SPacketCustomPayload;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "HYTParty",
        description = "Party.",
        category = ModuleCategory.MISC,
        array = false)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class HYTParty extends Module {
    private static final BoolValue debugValue;
    private static final JsonParser jsonParser;
    @NotNull public static final String the;
    private static final String a;
    public static final HYTParty be;

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        try {
            Object value;
            Object value2;
            Object value3;

            Intrinsics.checkParameterIsNotNull(packetEvent, "");
            IPacket iPacket = packetEvent.getPacket();
            if (iPacket == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.PacketImpl<*>");
            }
            Object t = ((PacketImpl) iPacket).getWrapped();
            if (!(t instanceof SPacketCustomPayload)) {
                return;
            }
            byte[] packetBytes = new byte[((SPacketCustomPayload) t).func_180735_b().readableBytes()];
            ((SPacketCustomPayload) t).func_180735_b().readBytes(packetBytes);
            String decodedText;
            try {
                decodedText = this.decode(packetBytes);
            } catch (Exception exception) {
                value2 = exception;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ((OutputStream) byteArrayOutputStream).write(packetBytes);

                String text = byteArrayOutputStream.toString("UTF-8");
                Intrinsics.checkExpressionValueIsNotNull(text, "");
                decodedText = text;
            }
            String decodedText2 = decodedText;
            if (!Intrinsics.areEqual(((SPacketCustomPayload) t).func_149169_c(), "VexView")) {
                String text2 = ((SPacketCustomPayload) t).func_149169_c();
                Intrinsics.checkExpressionValueIsNotNull(text2, "");

                if (!StringsKt__StringsKt.contains((CharSequence) text2, "germ", false)) {
                    ClientUtils.the((Object)("" + ((SPacketCustomPayload) t).func_149169_c() + ' ' + decodedText2));
                    return;
                }
                String text3 = ((SPacketCustomPayload) t).func_149169_c();

                ClientUtils.getLogger().info("" + text3 + " Received:" + decodedText2);
                return;
            }
            ClientUtils.getLogger().info("Received:" + decodedText2);
            if (Intrinsics.areEqual(((HYTParty$VexViewPacketReader)(value3 = new HYTParty$VexViewPacketReader(decodedText2))).be(), "hud")) {
                ((CancellableEvent) packetEvent).be();
                return;
            }
            if (((Boolean) ((Value) debugValue).get()).booleanValue()) {
                ClientUtils.the(
                        (Object)
                                ("PacketSubType:"
                                        + ((HYTParty$VexViewPacketReader) value3).the()
                                        + " PacketData:"
                                        + ((HYTParty$VexViewPacketReader) value3).getPacketData()
                                        + " PacketType:"
                                        + ((HYTParty$VexViewPacketReader) value3).be()));
            }
            if (Intrinsics.areEqual(((HYTParty$VexViewPacketReader) value3).be(), "ver")) {
                if (Intrinsics.areEqual(((HYTParty$VexViewPacketReader) value3).the(), "get")) {
                    ClientUtils.the((Object) "����VexView�汾���ݰ�.");
                    List list = CollectionsKt__CollectionsKt.arrayListOf("post", "2.6.10", "ver");

                    this.sendDebugPacket(list);
                    return;
                }
                if (!Intrinsics.areEqual(((HYTParty$VexViewPacketReader) value3).the(), "ok")) {
                    return;
                }
                ClientUtils.and("VexView�汾Ч��ɹ�!");
                return;
            }

            if (Intrinsics.areEqual(((HYTParty$VexViewPacketReader) value3).be(), "gui")) {
                ClientUtils.the((Object) "======VexView���Դ�һ��GUI======");

                value2 = Unpooled.wrappedBuffer(this.encode("{\"packet_sub_type\":\"null\",\"packet_data\":\"null\",\"packet_type\":\"opengui\"}"));
                Minecraft minecraft = MinecraftInstance.mc2;
                Intrinsics.checkExpressionValueIsNotNull(minecraft, "");
                NetHandlerPlayClient netHandlerPlayClient = minecraft.func_147114_u();
                if (netHandlerPlayClient == null) {
                    Intrinsics.throwNpe();
                }
                netHandlerPlayClient.func_147297_a(new CPacketCustomPayload("VexView", new PacketBuffer((ByteBuf) value2)));

                Map map = ((HYTParty$VexViewPacketReader) value3).getButtonList();

                Iterator iterator2 = map.entrySet().iterator();
                while (true) {
                    if (!iterator2.hasNext()) {
                        Object value4 = value3;
                        MinecraftInstance.mc2.func_147108_a(new ListSwitcher(((HYTParty$VexViewPacketReader) value4).getButtonList()));
                        break;
                    }
                    value = (Map.Entry) iterator2.next();

                    ClientUtils.the((Object)("" + (String)((Map.Entry) value).getKey() + ": " + (String)((Map.Entry) value).getValue()));
                }
            }

            if (!Intrinsics.areEqual(((HYTParty$VexViewPacketReader) value3).be(), "flowview")) {
                return;
            }

            ClientUtils.displayChatMessage(((HYTParty$VexViewPacketReader) value3).getPacketData().getAsString());
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    public final void sendDebugPacket(@NotNull List list) {
        Intrinsics.checkParameterIsNotNull(list, "");
        if (list.size() >= 3) {
            ByteBuf byteBuf =
                    Unpooled.wrappedBuffer(
                            this.encode(
                                    "{\"packet_sub_type\":\""
                                            + (String) list.get(0)
                                            + "\",\"packet_data\":\""
                                            + (String) list.get(1)
                                            + "\",\"packet_type\":\""
                                            + (String) list.get(2)
                                            + "\"}"));
            Minecraft minecraft = MinecraftInstance.mc2;
            Intrinsics.checkExpressionValueIsNotNull(minecraft, "");
            NetHandlerPlayClient netHandlerPlayClient = minecraft.func_147114_u();
            if (netHandlerPlayClient == null) {
                Intrinsics.throwNpe();
            }
            netHandlerPlayClient.func_147297_a(new CPacketCustomPayload("VexView", new PacketBuffer(byteBuf)));
            return;
        }
        ClientUtils.a("�������ȴ���!");
    }

    private final String decode(byte[] byArray) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(byArray));
            byte[] byArray2 = new byte[256];
            Ref.IntRef intRef = new Ref.IntRef();
            while (true) {
                int intValue = ((InputStream) gZIPInputStream).read(byArray2);

                intRef.element = intValue;
                if (intValue < 0) {
                    String text = byteArrayOutputStream.toString("UTF-8");
                    Intrinsics.checkExpressionValueIsNotNull(text, "");
                    return text;
                }

                int element = intRef.element;

                ((OutputStream) byteArrayOutputStream).write(byArray2, 0, element);
            }
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    @NotNull
    public final byte[] encode(@NotNull String text) {
        try {
            int intValue;
            Object value;
            Intrinsics.checkParameterIsNotNull(text, "");

            Object value2;
            Object value3 = "UTF-8";

            Charset charset = Charset.forName((String) value3);
            Intrinsics.checkExpressionValueIsNotNull(charset, "");
            value3 = value = charset;

            byte[] byArray = text.getBytes((Charset) value3);
            Intrinsics.checkExpressionValueIsNotNull(byArray, "");
            Object value4 = value = (Object) byArray;
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[]) value4);
            value2 = new ByteArrayOutputStream();
            value3 = new GZIPOutputStream((OutputStream) value2);
            byte[] byArray2 = new byte[256];
            Ref.IntRef intRef = new Ref.IntRef();
            boolean flag = true;
            do {
                if (!flag || (flag = false) || !true) {
                    int element = intRef.element;

                    ((OutputStream) value3).write(byArray2, 0, element);
                }

                intValue = ((InputStream) byteArrayInputStream).read(byArray2);

                int intValue2 = intValue;

                intRef.element = intValue2;
            } while (intValue >= 0);
            ((GZIPOutputStream) value3).close();

            ((DeflaterOutputStream) value3).finish();

            byte[] byArray5 = ((ByteArrayOutputStream) value2).toByteArray();
            Intrinsics.checkExpressionValueIsNotNull(byArray5, "");
            return byArray5;
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    private HYTParty() {}

    static {
        a = "{\"packet_sub_type\":\"null\",\"packet_data\":\"null\",\"packet_type\":\"opengui\"}";
        the = "{\"packet_sub_type\":\"null\",\"packet_data\":\"null\",\"packet_type\":\"gui_close\"}";

        HYTParty hYTParty = new HYTParty();
        be = hYTParty;
        debugValue = new BoolValue("Debug", true);
        jsonParser = new JsonParser();
    }

    public static final JsonParser the(HYTParty hYTParty) {

        return jsonParser;
    }
}
