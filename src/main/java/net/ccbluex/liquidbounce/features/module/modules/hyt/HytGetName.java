package net.ccbluex.liquidbounce.features.module.modules.hyt;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.file.configs.FileManager;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.network.play.server.SPacketChat;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "HytGetName", description = "已修复:)", category = ModuleCategory.HYT)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class HytGetName extends Module {
    private final ListValue mode;

    @Override
    public void onDisable() {
        this.the();
        super.onDisable();
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        String text;

        String text2;

        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        Object value = packetEvent.getPacket();

        Object t = ((PacketImpl) value).getWrapped();
        if (!(t instanceof SPacketChat)) return;

        value = (String) ((Value) this.mode).get();

        Object value2 = value;
        if (value2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text3 = ((String) value2).toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text3, "");
        value = text3;
        switch ((String) value) {
            case "32/64":
                {
                    {
                        String text4;

                        String text5;

                        Pattern pattern = Pattern.compile("杀死了 (.*?)\\(");
                        ITextComponent iTextComponent = ((SPacketChat) t).func_148915_c();
                        Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "");
                        CharSequence charSequence = iTextComponent.func_150260_c();

                        Matcher matcher = pattern.matcher(charSequence);
                        Pattern pattern3 = Pattern.compile("起床战争>> (.*?) (\\((((.*?)死了!)))");
                        ITextComponent iTextComponent2 = ((SPacketChat) t).func_148915_c();
                        Intrinsics.checkExpressionValueIsNotNull(iTextComponent2, "");
                        CharSequence charSequence2 = iTextComponent2.func_150260_c();

                        Matcher matcher2 = pattern3.matcher(charSequence2);

                        if (matcher.find()) {
                            String text6 = matcher.group(1);
                            Intrinsics.checkExpressionValueIsNotNull(text6, "");
                            text5 = text6;

                            String text7 = text5;
                            if (text7 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                            }
                            text4 = ((Object) StringsKt__StringsKt.trim((CharSequence) text7)).toString();
                            if (Intrinsics.areEqual(text4, "") ^ true) {
                                FileManager must2 = LiquidBounce.INSTANCE.to();
                                String text8 = text4;

                                must2.it.addFriendWithoutAlias(text8);

                                ClientUtils.displayChatMessage("§7[§8§6More§7]§fAdd HYT Bot:" + text4);

                                new Thread(new HytFriendExpiry10sTaskPrimary(text4)).start();
                            }
                        }

                        if (!matcher2.find()) {
                            return;
                        }
                        String text9 = matcher2.group(1);
                        Intrinsics.checkExpressionValueIsNotNull(text9, "");
                        text5 = text9;

                        String text10 = text5;
                        if (text10 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        text4 = ((Object) StringsKt__StringsKt.trim((CharSequence) text10)).toString();
                        if (!(Intrinsics.areEqual(text4, "") ^ true)) {
                            return;
                        }

                        FileManager must3 = LiquidBounce.INSTANCE.to();
                        String text11 = text4;

                        must3.it.addFriendWithoutAlias(text11);

                        ClientUtils.displayChatMessage("§7[§8§6More§7]§fAdd HYT Bot:" + text4);

                        new Thread(new HytFriendExpiry10sTaskSecondary(text4)).start();
                        return;
                    }
                }
            case "16v16":
                {
                    {
                        String text12;

                        String text13;

                        Pattern pattern = Pattern.compile("击败了 (.*?)!");
                        ITextComponent iTextComponent = ((SPacketChat) t).func_148915_c();
                        Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "");
                        CharSequence charSequence = iTextComponent.func_150260_c();

                        Matcher matcher = pattern.matcher(charSequence);
                        Pattern pattern6 = Pattern.compile("玩家 (.*?)死了！");
                        ITextComponent iTextComponent3 = ((SPacketChat) t).func_148915_c();
                        Intrinsics.checkExpressionValueIsNotNull(iTextComponent3, "");
                        CharSequence charSequence3 = iTextComponent3.func_150260_c();

                        Matcher matcher5 = pattern6.matcher(charSequence3);

                        if (matcher.find()) {
                            String text14 = matcher.group(1);
                            Intrinsics.checkExpressionValueIsNotNull(text14, "");
                            text13 = text14;

                            String text15 = text13;
                            if (text15 == null) {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                            }
                            text12 = ((Object) StringsKt__StringsKt.trim((CharSequence) text15)).toString();
                            if (Intrinsics.areEqual(text12, "") ^ true) {
                                FileManager must4 = LiquidBounce.INSTANCE.to();
                                String text16 = text12;

                                must4.it.addFriendWithoutAlias(text16);

                                ClientUtils.displayChatMessage("§7[§8§6More§7]§fAdd HYT Bot:" + text12);

                                new Thread(new HytFriendExpiry10sTaskTertiary(text12)).start();
                            }
                        }

                        if (!matcher5.find()) {
                            return;
                        }
                        String text17 = matcher5.group(1);
                        Intrinsics.checkExpressionValueIsNotNull(text17, "");
                        text13 = text17;

                        String text18 = text13;
                        if (text18 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        text12 = ((Object) StringsKt__StringsKt.trim((CharSequence) text18)).toString();
                        if (!(Intrinsics.areEqual(text12, "") ^ true)) {
                            return;
                        }

                        FileManager must5 = LiquidBounce.INSTANCE.to();
                        String text19 = text12;

                        must5.it.addFriendWithoutAlias(text19);

                        ClientUtils.displayChatMessage("§7[§8§6More§7]§fAdd HYT Bot:" + text12);

                        new Thread(new HytBotExpiryNotice10sTask(text12)).start();
                        return;
                    }
                }
            default:
                {
                    // Preserve unequal strings that collide with an original hash bucket.
                    if (((String) value).hashCode() == 48636014) {

                        return;
                    }
                    if (((String) value).hashCode() == 46976214) {

                        return;
                    }
                    if (((String) value).hashCode() == -1961702257) {
                        break;
                    }

                    return;
                }
        }
        if (!value.equals("4v4/1v1")) {
            return;
        }
        Pattern pattern = Pattern.compile("杀死了 (.*?)\\(");
        ITextComponent iTextComponent = ((SPacketChat) t).func_148915_c();
        Intrinsics.checkExpressionValueIsNotNull(iTextComponent, "");
        CharSequence charSequence = iTextComponent.func_150260_c();

        Matcher matcher = pattern.matcher(charSequence);
        Pattern pattern9 = Pattern.compile("起床战争>> (.*?) (\\((((.*?)死了!)))");
        ITextComponent iTextComponent4 = ((SPacketChat) t).func_148915_c();
        Intrinsics.checkExpressionValueIsNotNull(iTextComponent4, "");
        CharSequence charSequence4 = iTextComponent4.func_150260_c();

        Matcher matcher8 = pattern9.matcher(charSequence4);

        if (matcher.find()) {
            String text20 = matcher.group(1);
            Intrinsics.checkExpressionValueIsNotNull(text20, "");
            text2 = text20;

            String text21 = text2;
            if (text21 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            text = ((Object) StringsKt__StringsKt.trim((CharSequence) text21)).toString();
            if (Intrinsics.areEqual(text, "") ^ true) {
                FileManager must6 = LiquidBounce.INSTANCE.to();
                String text22 = text;

                must6.it.addFriendWithoutAlias(text22);

                ClientUtils.displayChatMessage("§7[§8§6More§7]§fAdd HYT Bot:" + text);

                new Thread(new HytFriendExpiry5sTaskPrimary(text)).start();
            }
        }

        if (!matcher8.find()) {
            return;
        }
        String text23 = matcher8.group(1);
        Intrinsics.checkExpressionValueIsNotNull(text23, "");
        text2 = text23;

        String text24 = text2;
        if (text24 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        text = ((Object) StringsKt__StringsKt.trim((CharSequence) text24)).toString();
        if (!(Intrinsics.areEqual(text, "") ^ true)) return;

        FileManager must7 = LiquidBounce.INSTANCE.to();
        String text25 = text;

        must7.it.addFriendWithoutAlias(text25);

        ClientUtils.displayChatMessage("§7[§8§6More§7]§fAdd HYT Bot:" + text);

        new Thread(new HytFriendExpiry5sTaskSecondary(text)).start();
    }

    @EventTarget
    public final void onWorld(@Nullable WorldEvent worldEvent) {
        this.the();
    }

    private final void the() {
        LiquidBounce.INSTANCE.to().it.in();
    }

    public HytGetName() {
        String[] stringArray = new String[] {"4V4/1V1", "32/64", "16V16"};

        this.mode = new ListValue("GetNameMode", stringArray, "4V4/1V1");
    }
}
