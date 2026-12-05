package net.ccbluex.liquidbounce.ui.client;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.awt.Color;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.misc.HYTParty;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.CPacketCustomPayload;
import org.jetbrains.annotations.NotNull;

public final class ListSwitcher extends GuiScreen {
    private boolean pressed;
    @NotNull private String id;
    @NotNull private final HashMap<String, String> map;

    public final boolean getPressed() {
        return this.pressed;
    }

    public final void setPressed(boolean flag) {
        this.pressed = flag;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final void setId(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");

        this.id = text;
    }

    public void drawScreen(int intValue, int intValue2, float f) {
        Color color = new Color(0, 0, 0, 50);
        RenderUtilities.of(0.0f, 0.0f, ((GuiScreen) this).field_146294_l, ((GuiScreen) this).field_146295_m, color.getRGB());

        int intValue3 = ((GuiScreen) this).field_146294_l / 2 - 50;

        int intValue4 = ((GuiScreen) this).field_146295_m / 2 - this.map.size() * 10;

        Color color2 = new Color(0, 0, 0, 200);
        RenderUtilities.and((double) intValue3, (double) intValue4, (double) intValue3 + 100.0D, (double) intValue4 + (double) this.map.size() * 20.0D, color2.getRGB());
        int intValue5 = 0;

        Map map = this.map;

        Iterator iterator2 = map.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry entry = (Map.Entry) iterator2.next();
            Color color3 = new Color(255, 255, 255, 200);
            FontCatalog.n.drawString((String) entry.getKey(), intValue3, intValue4 + intValue5, color3.getRGB());
            int intValue6 = intValue;
            if (intValue3 <= intValue6 && intValue3 + 100 >= intValue6) {
                intValue6 = intValue2;
                if (intValue4 + intValue5 <= intValue6
                        && intValue4 + intValue5 + 20 >= intValue6
                        && this.pressed) {
                    if (StringsKt__StringsKt.contains((CharSequence) entry.getKey(), "输入", false)) {
                        this.id = (String) entry.getValue();

                        LiquidBounce.INSTANCE.getCommandManager().setSwitcher(this);
                        ClientUtils.the((Object) "请输入.khparty <输入的内容>来进行内容输入");

                        ((GuiScreen) this).field_146297_k.func_147108_a(null);
                        return;
                    }

                    List<String> list = CollectionsKt__CollectionsKt.listOf(new String[] {(String) entry.getValue(), "null", "button"});

                    HYTParty.be.sendDebugPacket(list);

                    ByteBuf byteBuf = Unpooled.wrappedBuffer(HYTParty.be.encode("{\"packet_sub_type\":\"null\",\"packet_data\":\"null\",\"packet_type\":\"gui_close\"}"));
                    Minecraft minecraft = Minecraft.func_71410_x();
                    Intrinsics.checkExpressionValueIsNotNull(minecraft, "");
                    NetHandlerPlayClient netHandlerPlayClient = minecraft.func_147114_u();
                    if (netHandlerPlayClient != null) {
                        netHandlerPlayClient.func_147297_a(new CPacketCustomPayload("VexView", new PacketBuffer(byteBuf)));
                    }

                    ((GuiScreen) this).field_146297_k.func_147108_a(null);
                    return;
                }
            }
            intValue5 += 20;
        }
        return;
    }

    protected void the(int intValue, int intValue2, int intValue3) {
        this.pressed = true;
        try {
            super.func_73864_a(intValue, intValue2, intValue3);
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
    }

    protected void be(int intValue, int intValue2, int intValue3) {
        this.pressed = false;
        super.func_146286_b(intValue, intValue2, intValue3);
    }

    @NotNull
    public final HashMap getMap() {
        return this.map;
    }

    public ListSwitcher(@NotNull HashMap hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "");
        this.map = hashMap;
        this.id = "";
    }

    @Override public void func_73863_a(int mouseX, int mouseY, float partialTicks) { this.drawScreen(mouseX, mouseY, partialTicks); }
    @Override public void func_73864_a(int mouseX, int mouseY, int button) { this.the(mouseX, mouseY, button); }
    @Override public void func_146286_b(int mouseX, int mouseY, int button) { this.be(mouseX, mouseY, button); }
}
