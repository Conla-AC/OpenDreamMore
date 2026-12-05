package net.ccbluex.liquidbounce.features.module.modules.movement;

import kotlin.TypeCastException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction.WAction;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.internal.synthetic.EnumSwitchMappingsForSneakPhase;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "Sneak",
        description = "Automatically sneaks all the time.",
        category = ModuleCategory.MOVEMENT)
public final class Sneak extends Module {
    @JvmField @NotNull public final ListValue modeValue;
    @JvmField @NotNull public final BoolValue stopMoveValue;
    private boolean sneaked;

    @Override
    public void onEnable() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (!StringsKt__StringsJVMKt.equals("vanilla", (String)((Value) this.modeValue).get(), true)) {
            return;
        }
        MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketEntityAction(player, ICPacketEntityAction.WAction.START_SNEAKING));
    }

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkParameterIsNotNull(motionEvent, "");

        if ((Boolean) this.stopMoveValue.get() && MovementUtils.of()) {
            if (this.sneaked) {
                this.onDisable();

                this.sneaked = false;
            }
        } else {
            this.sneaked = true;

            String mode = (String) this.modeValue.get();

            if (mode == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String text = mode.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            mode = text;
            int intValue = mode.hashCode();

            switch (intValue) {
                case -889473228:
                    boolean flag = mode.equals("switch");
                    byte byteValue = 0;
                    if (flag) {

                        EventState eventState = motionEvent.be();
                        int intValue2 = EnumSwitchMappingsForSneakPhase.the[eventState.ordinal()];

                        switch (intValue2) {
                            case 2:
                                IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();
                                IClassProvider classProvider = MinecraftInstance.classProvider;
                                IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                                if (player == null) {
                                    Intrinsics.throwNpe();
                                }

                                netHandler.addToSendQueue(classProvider.createCPacketEntityAction(player, WAction.STOP_SNEAKING));
                                IINetHandlerPlayClient netHandler2 = MinecraftInstance.mc.getNetHandler();
                                IClassProvider classProvider2 = MinecraftInstance.classProvider;
                                IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                                if (player2 == null) {
                                    Intrinsics.throwNpe();
                                }

                                netHandler2.addToSendQueue(classProvider2.createCPacketEntityAction(player2, WAction.START_SNEAKING));
                            default:
                                boolean flag2 = false;
                                break;
                            case 1:
                                boolean flag3 = MovementUtils.of();
                                ;
                                String text2 = "-19nmqs7";
                                byte byteValue2 = 32;
                                ;
                                String text3 = "g6jg8eb";
                                byte byteValue3 = 21;
                                byteValue = 4;
                                if (!flag3) {
                                    return;
                                }

                                IINetHandlerPlayClient netHandler3 = MinecraftInstance.mc.getNetHandler();
                                IClassProvider classProvider3 = MinecraftInstance.classProvider;
                                IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                                if (player3 == null) {
                                    Intrinsics.throwNpe();
                                }

                                netHandler3.addToSendQueue(classProvider3.createCPacketEntityAction(player3, WAction.START_SNEAKING));
                                IINetHandlerPlayClient netHandler4 = MinecraftInstance.mc.getNetHandler();
                                IClassProvider classProvider4 = MinecraftInstance.classProvider;
                                IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                                if (player4 == null) {
                                    Intrinsics.throwNpe();
                                }

                                netHandler4.addToSendQueue(classProvider4.createCPacketEntityAction(player4, WAction.STOP_SNEAKING));
                                boolean flag4 = false;
                        }
                    }
                    break;
                case 518567306:
                    boolean flag5 = mode.equals("minesecure");
                    byte byteValue4 = 0;
                    if (flag5) {

                        if (motionEvent.be() == EventState.PRE) {
                            return;
                        }

                        IINetHandlerPlayClient netHandler5 = MinecraftInstance.mc.getNetHandler();
                        IClassProvider classProvider5 = MinecraftInstance.classProvider;
                        IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                        if (player5 == null) {
                            Intrinsics.throwNpe();
                        }

                        netHandler5.addToSendQueue(classProvider5.createCPacketEntityAction(player5, WAction.START_SNEAKING));
                    }
                    break;
                case 102851513:
                    boolean flag6 = mode.equals("legit");
                    byte byteValue5 = 0;
                    if (flag6) {

                        MinecraftInstance.mc.getGameSettings().getKeyBindSneak().setPressed(true);
                    }
            }
        }
    }

    @Override
    public void onDisable() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            String mode = (String) this.modeValue.get();

            if (mode == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String text = mode.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            mode = text;
            int intValue = mode.hashCode();
            switch (intValue) {
                case -889473228:
                    {
                        boolean flag = mode.equals("switch");
                        boolean flag2;
                        if (((flag))) {

                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketEntityAction(player, WAction.STOP_SNEAKING));
                        }
                        break;
                    }
                case 518567306:
                    {
                        boolean flag3 = mode.equals("minesecure");
                        boolean flag4;
                        if (((flag3))) {

                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketEntityAction(player, WAction.STOP_SNEAKING));
                        }
                        break;
                    }
                case 102851513:
                    {
                        boolean flag5 = mode.equals("legit");

                        if (!((!((flag5)))
                                || ((MinecraftInstance.mc.getGameSettings().isKeyDown(MinecraftInstance.mc.getGameSettings().getKeyBindSneak()))))) {

                            MinecraftInstance.mc.getGameSettings().getKeyBindSneak().setPressed(false);
                        }
                        break;
                    }
                case 233102203:
                    {
                        boolean flag6 = mode.equals("vanilla");

                        if ((flag6)) {

                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketEntityAction(player, WAction.STOP_SNEAKING));
                        }
                        break;
                    }
                default:
                    {
                        break;
                    }
            }

            super.onDisable();
        }
    }

    public Sneak() {
        String[] stringArray = new String[] {"Legit", "Vanilla", "Switch", "MineSecure"};

        this.modeValue = new ListValue("Mode", stringArray, "MineSecure");
        this.stopMoveValue = new BoolValue("StopMove", false);
    }
}
