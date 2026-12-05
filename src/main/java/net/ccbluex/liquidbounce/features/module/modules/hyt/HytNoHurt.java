package net.ccbluex.liquidbounce.features.module.modules.hyt;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.file.configs.FileManager;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "HytNoHurt", description = "How dare are you", category = ModuleCategory.HYT)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class HytNoHurt extends Module {
    private final BoolValue debugValue;
    private final ListValue mode;

    @Override
    public void onDisable() {
        this.the();
        super.onDisable();
    }

    @Override
    @NotNull
    public String getTag() {
        return "Normal";
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        Matcher matcher;
        String text;
        String text2;
        Matcher matcher2;
        Matcher matcher3;
        IPacket iPacket;
        Matcher matcher4;
        String text3;
        String text4;
        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        iPacket = packetEvent.getPacket();
        if (!MinecraftInstance.classProvider.isSPacketChat(iPacket)) {
            return;
        }
        String text5 = (String) ((Value) this.mode).get();
        String text6 = text5;
        if (text6 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text7 = text6.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text7, "");
        text5 = text7;
        switch (text5) {
            case "32/64":
                {
                    break;
                }
            case "16v16":
                {
                    CharSequence charSequence5 = iPacket.asSPacketChat().getChatComponent().func_150260_c();
                    matcher3 = Pattern.compile("击败了 (.*?)!").matcher(charSequence5);
                    CharSequence charSequence3 = iPacket.asSPacketChat().getChatComponent().func_150260_c();
                    matcher2 = Pattern.compile("玩家 (.*?)死了！").matcher(charSequence3);
                    if (matcher3.find()) {
                        String text14 = matcher3.group(1);
                        Intrinsics.checkExpressionValueIsNotNull(text14, "");
                        text2 = text14;

                        String text15 = text2;
                        if (text15 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        text = ((Object) StringsKt__StringsKt.trim((CharSequence) text15)).toString();
                        if (Intrinsics.areEqual(text, "") ^ true) {
                            FileManager must4 = LiquidBounce.INSTANCE.to();
                            String text16 = text;

                            must4.it.addFriendWithoutAlias(text16);

                            if (((Boolean) ((Value) this.debugValue).get()).booleanValue()) {
                                ClientUtils.displayChatMessage("§8[§c§lMore提醒您§8]§c§d添加无敌人：" + text);
                            }

                            new Thread(new HytNoHurtFriendExpiry10sTaskPrimary(this, text)).start();
                        }
                    }
                    if (!(matcher = matcher2).find()) {
                        return;
                    }
                    String text17 = matcher2.group(1);
                    Intrinsics.checkExpressionValueIsNotNull(text17, "");
                    text2 = text17;
                    String text18 = text2;
                    if (text18 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    text = ((Object) StringsKt__StringsKt.trim((CharSequence) text18)).toString();
                    if (!(Intrinsics.areEqual(text, "") ^ true)) {
                        return;
                    }
                    FileManager must5 = LiquidBounce.INSTANCE.to();
                    String text19 = text;
                    must5.it.addFriendWithoutAlias(text19);
                    if (((Boolean) ((Value) this.debugValue).get()).booleanValue()) {
                        ClientUtils.displayChatMessage("§8[§c§lMore提醒您§8]§c§d添加无敌人：" + text);
                    }
                    new Thread(new HytNoHurtFriendExpiry10sTaskSecondary(this, text)).start();
                    return;
                }
            case "4v4/1v1":
                {
                    break;
                }
            default:
                {
                    {
                        // Preserve unequal strings that collide with an original hash bucket.
                        if (text5.hashCode() == 48636014) {

                            return;
                        }
                        if (text5.hashCode() == 46976214) {

                            return;
                        }
                        if (text5.hashCode() == -1961702257) {

                            return;
                        }

                        return;
                    }
                }
        }

        CharSequence charSequence4 = iPacket.asSPacketChat().getChatComponent().func_150260_c();

        Matcher matcher5 = Pattern.compile("杀死了 (.*?)\\(").matcher(charSequence4);
        CharSequence charSequence2 = iPacket.asSPacketChat().getChatComponent().func_150260_c();

        Matcher matcher6 = Pattern.compile("起床战争>> (.*?) (\\((((.*?)死了!)))").matcher(charSequence2);

        if (matcher5.find()) {
            String text8 = matcher5.group(1);
            Intrinsics.checkExpressionValueIsNotNull(text8, "");
            text4 = text8;

            String text9 = text4;
            if (text9 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            text3 = ((Object) StringsKt__StringsKt.trim((CharSequence) text9)).toString();
            if (Intrinsics.areEqual(text3, "") ^ true) {
                FileManager must2 = LiquidBounce.INSTANCE.to();
                String text10 = text3;

                must2.it.addFriendWithoutAlias(text10);

                if (((Boolean) ((Value) this.debugValue).get()).booleanValue()) {
                    ClientUtils.displayChatMessage("§8[§c§lMore§8]§c§d添加无敌人：" + text3);
                }

                new Thread(new HytNoHurtFriendExpiry5sTaskPrimary(this, text3)).start();
            }
        }
        if (!(matcher4 = matcher6).find()) {
            return;
        }
        String text11 = matcher6.group(1);
        Intrinsics.checkExpressionValueIsNotNull(text11, "");
        text4 = text11;

        String text12 = text4;
        if (text12 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        text3 = ((Object) StringsKt__StringsKt.trim((CharSequence) text12)).toString();
        if (!(Intrinsics.areEqual(text3, "") ^ true)) {
            return;
        }

        FileManager must3 = LiquidBounce.INSTANCE.to();
        String text13 = text3;

        must3.it.addFriendWithoutAlias(text13);

        if (((Boolean) ((Value) this.debugValue).get()).booleanValue()) {
            ClientUtils.displayChatMessage("§8[§c§lMore提醒您§8]§c§d添加无敌人：" + text3);
        }

        new Thread(new HytNoHurtFriendExpiry5sTaskSecondary(this, text3)).start();
        return;
    }

    @EventTarget
    public final void onWorld(@Nullable WorldEvent worldEvent) {
        this.the();
    }

    private final void the() {
        LiquidBounce.INSTANCE.to().it.in();
    }

    public HytNoHurt() {
        this.debugValue = new BoolValue("Debug", true);
        String[] stringArray = new String[] {"4V4/1V1", "32/64", "16V16"};

        this.mode = new ListValue("GetNameMode", stringArray, "4V4/1V1");
    }

    public static final BoolValue the(HytNoHurt hytNoHurt) {
        return hytNoHurt.debugValue;
    }
}
