package net.ccbluex.liquidbounce.features.module.modules.render;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.ui.client.hud.element.NotificationStatus;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Notification;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.TextValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.network.play.server.SPacketChat;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "AutoGG", category = ModuleCategory.PLAYER, description = "Auto GG")
public final class AutoGG extends Module {
    private final ListValue serverValue;
    private final BoolValue be;
    private final BoolValue sendMessageValue;
    private final BoolValue playSoundValue;
    private final TextValue textValue;
    private final TextValue text2Value;
    private int to;
    private int have;

    public final int the() {
        return this.to;
    }

    public final void the(int intValue) {
        this.to = intValue;
    }

    public final int be() {
        return this.have;
    }

    public final void be(int intValue) {
        this.have = intValue;
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Object value;
        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        value = packetEvent.getPacket();
        Object t = ((PacketImpl) value).getWrapped();
        if (!(t instanceof SPacketChat)) {
            return;
        }
        ITextComponent iTextComponent = ((SPacketChat) t).func_148915_c();
        Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "");
        value = iTextComponent.func_150260_c();
        String server = (String) ((Value) this.serverValue).get();
        int intValue;
        String text = server;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        server = text2;
        switch (server) {
            case "huayutingsw":
                {
                    Object value4 = value;
                    Intrinsics.checkExpressionValueIsNotNull(value4, "");
                    if (!StringsKt__StringsKt.contains((CharSequence) value4, "你现在是观察者状态. 按E打开菜单.", true)) {
                        return;
                    }
                    LiquidBounce he7 = LiquidBounce.INSTANCE;
                    Notification notification5 = new Notification("AutoGG", "Game Over", NotificationStatus.INFO, 0, 0, 24, null);
                    he7.getHud().the(notification5);
                    if (((Boolean) ((Value) this.sendMessageValue).get()).booleanValue()) {
                        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                        if (player3 == null) {
                            Intrinsics.throwNpe();
                        }

                        player3.sendChatMessage("" + (!((Boolean)((Value) this.be).get()) ? "" : "@") + (String)((Value) this.textValue).get());
                    }
                    if (!((Boolean) ((Value) this.playSoundValue).get()).booleanValue()) {
                        return;
                    }
                    LiquidBounce.INSTANCE.I().and().the();
                    return;
                }
            case "huayutingbw":
                {
                    break;
                }
            case "huayuting16":
                {
                    Object value3 = value;
                    Intrinsics.checkExpressionValueIsNotNull(value3, "");
                    if (!StringsKt__StringsKt.contains((CharSequence) value3, "[起床战争] Game 结束！感谢您的参与！", true)) {
                        return;
                    }
                    LiquidBounce he5 = LiquidBounce.INSTANCE;
                    Notification notification4 = new Notification("AutoGG", "Game Over", NotificationStatus.INFO, 0, 0, 24, null);

                    he5.getHud().the(notification4);

                    if (((Boolean) ((Value) this.sendMessageValue).get()).booleanValue()) {
                        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                        if (player2 == null) {
                            Intrinsics.throwNpe();
                        }

                        player2.sendChatMessage("" + (!((Boolean)((Value) this.be).get()) ? "" : "@") + (String)((Value) this.textValue).get());
                    }

                    if (!((Boolean) ((Value) this.playSoundValue).get()).booleanValue()) {
                        return;
                    }

                    LiquidBounce.INSTANCE.I().and().the();
                    return;
                }
            default:
                {
                    if (server.hashCode() == 1660684514
                            || server.hashCode() == 1660683987
                            || server.hashCode() == 1660682403) {

                        return;
                    }
                    break;
                }
        }

        Object value2 = value;
        Intrinsics.checkExpressionValueIsNotNull(value2, "");

        if (StringsKt__StringsKt.contains((CharSequence) value2, "      喜欢      一般      不喜欢", true)) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }

            player.sendChatMessage("" + (!((Boolean)((Value) this.be).get()).booleanValue() ? "" : "@") + (String)((Value) this.textValue).get());

            this.have = this.have + 1;

            if (((Boolean) ((Value) this.sendMessageValue).get()).booleanValue()) {
                LiquidBounce he2 = LiquidBounce.INSTANCE;
                Notification notification2 = new Notification("AutoGG", "恭喜胜利！", NotificationStatus.INFO, 0, 0, 24, null);

                he2.getHud().the(notification2);
            }

            if (((Boolean) ((Value) this.playSoundValue).get()).booleanValue()) {
                LiquidBounce.INSTANCE.I().and().the();
            }
        }
        if (!StringsKt__StringsKt.contains((CharSequence) value, "起床战争>> 游戏开始 ...", true)) {
            return;
        }

        intValue = this.to;

        this.to = intValue + 1;
        LiquidBounce he4 = LiquidBounce.INSTANCE;
        Notification notification3 = new Notification("AutoGG", "游戏开始！！", NotificationStatus.INFO, 0, 0, 24, null);

        he4.getHud().the(notification3);
        return;
    }

    @Override
    public boolean handleEvents() {
        return true;
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.serverValue).get();
    }

    public AutoGG() {
        String[] stringArray = new String[] {"HuaYuTingBW", "HuaYuTingSw", "HuaYuTing16"};

        this.serverValue = new ListValue("Server", stringArray, "HuaYuTingBW");
        this.be = new BoolValue("@", true);
        this.sendMessageValue = new BoolValue("SendMessage", true);
        this.playSoundValue = new BoolValue("PlaySound", true);
        this.textValue = new TextValue("Text", "[More]GG");
        this.text2Value = new TextValue("Text2", "@我正在使用More");
    }
}
