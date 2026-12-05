package net.ccbluex.liquidbounce.features.module.modules.player;

import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.auth.RemoteCredentialValidator;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.TextValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "AutoL", description = "AutoL. ", category = ModuleCategory.PLAYER)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class AutoL extends Module {
    @NotNull private final ListValue modeValue;
    @NotNull private final TextValue textValue;
    private final BoolValue prefix;
    private final IntegerValue delayValue;
    private int a;
    @NotNull private Random R;
    @NotNull private String[] to;
    @NotNull private String[] have;
    private IEntity target;
    private int I;
    @NotNull private final Stopwatch that;

    @NotNull
    public final ListValue getModeValue() {
        return this.modeValue;
    }

    @NotNull
    public final TextValue getLobbyValue() {
        return this.textValue;
    }

    public final int and() {
        return this.a;
    }

    public final void the(int intValue) {
        this.a = intValue;
    }

    @NotNull
    public final Random getR() {
        return this.R;
    }

    public final void setR(@NotNull Random random) {
        Intrinsics.checkParameterIsNotNull(random, "");

        this.R = random;
    }

    @NotNull
    public final String[] a() {
        return this.to;
    }

    public final void the(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");

        this.to = stringArray;
    }

    @NotNull
    public final String[] in() {
        return this.have;
    }

    public final void be(@NotNull String[] stringArray) {
        Intrinsics.checkParameterIsNotNull(stringArray, "");

        this.have = stringArray;
    }

    public final int to() {
        return this.I;
    }

    public final void be(int intValue) {
        this.I = intValue;
    }

    @NotNull
    public final Stopwatch have() {
        return this.that;
    }

    public final void it() {
        ((Module) this).setState(true);
    }

    @EventTarget
    public final void onAttack(@NotNull AttackEvent attackEvent) {
        Intrinsics.checkParameterIsNotNull(attackEvent, "");

        this.target = attackEvent.getTargetEntity();
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        if (this.target != null) {
            if (this.target == null) {
                Intrinsics.throwNpe();
            }

            if (this.target.isDead()) {
                Stopwatch that = this.that;

                long longValue = ((Number) this.delayValue.get()).intValue();

                if (!that.the(longValue)) {
                    return;
                }

                int intValue = this.a;

                this.a = this.a + 1;

                String mode = (String) this.modeValue.get();
                int intValue2 = mode.hashCode();
                int length;

                switch (intValue2) {
                    case 60895824:
                        boolean flag = mode.equals("English");
                        boolean flag2 = false;
                        if (flag) {

                            this.I = this.I + 1;
                            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                            if (player == null) {
                                Intrinsics.throwNpe();
                            }

                            StringBuilder textBuilder = new StringBuilder().append(!((Boolean) this.prefix.get()) ? "" : "@").append("  ");
                            int length2 = this.have.length;
                            Random random = this.R;

                            player.sendChatMessage(textBuilder.append(this.have[random.nextInt(length2)]).toString());

                            this.target = (IEntity) null;
                        }
                        break;
                    case 76:
                        boolean flag3 = mode.equals("L");
                        byte byteValue = 0;
                        if (flag3) {

                            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                            if (player2 == null) {
                                Intrinsics.throwNpe();
                            }

                            StringBuilder textBuilder2 = new StringBuilder().append(!((Boolean) this.prefix.get()) ? "" : "@").append(" L ");
                            if (this.target == null) {
                                Intrinsics.throwNpe();
                            }

                            player2.sendChatMessage(textBuilder2.append(this.target.getName()).toString());

                            this.I = this.I + 1;

                            this.target = (IEntity) null;
                        }
                        break;
                    case 2281307:
                        boolean flag4 = mode.equals("Ikun");
                        byte byteValue2 = 0;
                        if (flag4) {
                            int length3;

                            length3 = RemoteCredentialValidator.and.length;

                            if (this.a > length3) {
                                byte byteValue3 = 0;
                                this.a = byteValue3;
                            }

                            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                            if (player3 == null) {
                                Intrinsics.throwNpe();
                            }

                            player3.sendChatMessage("" + (!((Boolean) this.prefix.get()) ? "" : "@") + " " + RemoteCredentialValidator.and[this.a]);

                            this.I = this.I + 1;

                            this.target = (IEntity) null;
                        }
                        break;
                    case 2603341:
                        boolean flag5 = mode.equals("Text");
                        byte byteValue4 = 0;
                        if (!flag5) {
                            break;
                        }

                        String text = "3";
                        byte byteValue5 = 35;
                        byte byteValue6 = 3;
                        String text2 = "i72";
                        byte byteValue7 = 26;
                        byteValue4 = 6;
                        IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                        if (player4 == null) {
                            Intrinsics.throwNpe();
                        }

                        StringBuilder textBuilder3 = new StringBuilder();
                        BoolValue prefix = this.prefix;
                        Boolean flag6 = (Boolean) prefix.get();
                        String text3 = flag6 ? "@" : "";
                        StringBuilder textBuilder4 = textBuilder3;
                        StringBuilder textBuilder5 = textBuilder4.append(text3);
                        TextValue textValue = this.textValue;
                        String text4 = (String) textValue.get();
                        StringBuilder textBuilder6 = textBuilder5;
                        StringBuilder textBuilder7 = textBuilder6.append(text4);
                        String text5 = " [";
                        StringBuilder textBuilder8 = textBuilder7;
                        StringBuilder textBuilder9 = textBuilder8.append(text5);
                        if (this.target == null) {
                            Intrinsics.throwNpe();
                        }

                        String name = this.target.getName();
                        StringBuilder textBuilder10 = textBuilder9;
                        StringBuilder textBuilder11 = textBuilder10.append(name);
                        String text6 = "]";
                        StringBuilder textBuilder12 = textBuilder11;
                        player4.sendChatMessage(textBuilder12.append(text6).toString());
                        int intValue3 = this.I + 1;
                        this.I = intValue3;
                        IEntity entity = (IEntity) null;
                        this.target = entity;
                        break;
                    case 2433880:
                        boolean flag7 = mode.equals("None");
                        byte byteValue8 = 0;
                        if (flag7) {

                            this.I = this.I + 1;

                            this.target = (IEntity) null;
                        }
                        break;
                    case 370702756:
                        boolean flag8 = mode.equals("YuJiangJun");
                        byte byteValue9 = 0;
                        if (flag8) {

                            length = RemoteCredentialValidator.the.length;

                            if (this.a > length) {
                                byte byteValue10 = 0;
                                this.a = byteValue10;
                            }

                            IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                            if (player5 == null) {
                                Intrinsics.throwNpe();
                            }

                            player5.sendChatMessage("" + (!((Boolean) this.prefix.get()) ? "" : "@") + " " + RemoteCredentialValidator.the[this.a]);

                            this.I = this.I + 1;

                            this.target = (IEntity) null;
                        }
                        break;
                    case 454896168:
                        boolean flag9 = mode.equals("yurluMessage");
                        byte byteValue11 = 0;
                        if (flag9) {

                            length = RemoteCredentialValidator.of.length;

                            if (this.a > length) {
                                byte byteValue12 = 0;
                                this.a = byteValue12;
                            }

                            IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                            if (player6 == null) {
                                Intrinsics.throwNpe();
                            }

                            player6.sendChatMessage("" + (!((Boolean) this.prefix.get()) ? "" : "@") + " " + RemoteCredentialValidator.of[this.a]);

                            this.I = this.I + 1;

                            this.target = (IEntity) null;
                        }
                        break;
                    case 907717587:
                        boolean flag10 = mode.equals("zhuboMessage");
                        byte byteValue13 = 0;
                        if (flag10) {
                            int length4;

                            length4 = RemoteCredentialValidator.be.length;

                            if (this.a > length4) {
                                byte byteValue14 = 0;
                                this.a = byteValue14;
                            }

                            IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                            if (player7 == null) {
                                Intrinsics.throwNpe();
                            }

                            player7.sendChatMessage("" + (((Boolean) this.prefix.get()) ? "@" : "") + " " + RemoteCredentialValidator.be[this.a]);

                            this.I = this.I + 1;

                            this.target = (IEntity) null;
                        }
                        break;
                    case -1883983667:
                        boolean flag11 = mode.equals("Chinese");
                        byte byteValue15 = 0;
                        if (flag11) {

                            IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                            if (player8 == null) {
                                Intrinsics.throwNpe();
                            }

                            StringBuilder textBuilder13 = new StringBuilder().append(!((Boolean) this.prefix.get()) ? "" : "@").append(":");
                            int length5 = this.to.length;
                            Random random2 = this.R;

                            player8.sendChatMessage(textBuilder13.append(this.to[random2.nextInt(length5)]).toString());

                            this.I = this.I + 1;

                            this.target = (IEntity) null;
                        }
                }

                this.that.the();
            }
        }
    }

    @Override
    @NotNull
    public String getTag() {
        return "Kills%" + this.I;
    }

    public AutoL() {
        String[] stringArray = new String[] { "Chinese", "English", "zhuboMessage", "yurluMessage", "YuJiangJun", "Ikun", "L", "None", "Text" };

        this.modeValue = new ListValue("Mode", stringArray, "None");
        this.textValue = new TextValue("Text", "More 2022/Genuine edition");
        this.prefix = new BoolValue("@", true);
        this.delayValue = new IntegerValue("Delay", 100, 0, 2000);
        this.R = new Random();
        this.to = new String[] {"More 2022/Genuine edition"};
        this.have = new String[] {"You are loser"};
        this.that = new Stopwatch();
    }
}
