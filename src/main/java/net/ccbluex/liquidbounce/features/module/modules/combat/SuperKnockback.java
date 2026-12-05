package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketEntityAction;
import net.ccbluex.liquidbounce.event.AttackEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.CPacketEntityAction;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(name = "StrongKnockback", category = ModuleCategory.COMBAT, description = "fdp")
public final class SuperKnockback extends Module {
    private final IntegerValue hurtTimeValue;
    private final ListValue modeValue;
    private final IntegerValue wTapDelayValue;
    private final BoolValue onlyMoveValue;
    private final BoolValue onlyGroundValue;
    private final IntegerValue delayValue;
    private int ticks;
    @NotNull private final Stopwatch have;

    @NotNull
    public final Stopwatch the() {
        return this.have;
    }

    @EventTarget
    public final void onAttack(@NotNull AttackEvent attackEvent) {
        Intrinsics.checkParameterIsNotNull(attackEvent, "");
        if (!(attackEvent.getTargetEntity() instanceof EntityLivingBase)) {
            return;
        }
        Number number = (Number) ((Value) this.hurtTimeValue).get();
        if (((EntityLivingBase) ((Object) attackEvent.getTargetEntity())).field_70737_aN
                > number.intValue()) {
            return;
        }
        long l = ((Number) ((Value) this.delayValue).get()).intValue();
        if (!this.have.the(l)) {
            return;
        }
        if (!MovementUtils.of() && ((Boolean) ((Value) this.onlyMoveValue).get()).booleanValue()) {
            return;
        }
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (!player.getOnGround() && !!(((Boolean) ((Value) this.onlyGroundValue).get()))) {
            return;
        }
        String mode = (String) ((Value) this.modeValue).get();
        String text = mode;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        mode = text2;
        switch (mode) {
            case "extrapacket":
                {
                    EntityPlayerSP entityPlayerSP4 = MinecraftInstance.mc2.field_71439_g;
                    Intrinsics.checkExpressionValueIsNotNull(entityPlayerSP4, "");
                    if (entityPlayerSP4.func_70051_ag()) {
                        EntityPlayerSP entityPlayerSP2 = MinecraftInstance.mc2.field_71439_g;
                        Intrinsics.checkExpressionValueIsNotNull(entityPlayerSP2, "");
                        entityPlayerSP2.func_70031_b(true);
                    }
                    IINetHandlerPlayClient iINetHandlerPlayClient6 = MinecraftInstance.mc.getNetHandler();
                    IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                    if (player2 == null) {
                        Intrinsics.throwNpe();
                    }
                    iINetHandlerPlayClient6.addToSendQueue(MinecraftInstance.classProvider.createCPacketEntityAction(player2, ICPacketEntityAction.WAction.STOP_SPRINTING));
                    IINetHandlerPlayClient iINetHandlerPlayClient2 = MinecraftInstance.mc.getNetHandler();
                    IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                    if (player3 == null) {
                        Intrinsics.throwNpe();
                    }
                    iINetHandlerPlayClient2.addToSendQueue(MinecraftInstance.classProvider.createCPacketEntityAction(player3, ICPacketEntityAction.WAction.START_SPRINTING));
                    IINetHandlerPlayClient iINetHandlerPlayClient3 = MinecraftInstance.mc.getNetHandler();
                    IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                    if (player4 == null) {
                        Intrinsics.throwNpe();
                    }
                    iINetHandlerPlayClient3.addToSendQueue(MinecraftInstance.classProvider.createCPacketEntityAction(player4, ICPacketEntityAction.WAction.STOP_SPRINTING));
                    IINetHandlerPlayClient iINetHandlerPlayClient4 = MinecraftInstance.mc.getNetHandler();
                    IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                    if (player5 == null) {
                        Intrinsics.throwNpe();
                    }
                    iINetHandlerPlayClient4.addToSendQueue(MinecraftInstance.classProvider.createCPacketEntityAction(player5, ICPacketEntityAction.WAction.START_SPRINTING));
                    IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                    if (player6 == null) {
                        Intrinsics.throwNpe();
                    }
                    player6.setServerSprintState(true);
                    break;
                }
            case "huayuting":
                {
                    EntityPlayerSP entityPlayerSP5 = MinecraftInstance.mc2.field_71439_g;
                    Intrinsics.checkExpressionValueIsNotNull(entityPlayerSP5, "");
                    if (entityPlayerSP5.func_70051_ag()) {
                        Minecraft minecraft8 = MinecraftInstance.mc2;
                        Intrinsics.checkExpressionValueIsNotNull(minecraft8, "");
                        NetHandlerPlayClient netHandlerPlayClient8 = minecraft8.func_147114_u();
                        if (netHandlerPlayClient8 == null) {
                            Intrinsics.throwNpe();
                        }
                        netHandlerPlayClient8.func_147297_a(new CPacketEntityAction(MinecraftInstance.mc2.field_71439_g, CPacketEntityAction.Action.STOP_SPRINTING));
                    }
                    Minecraft minecraft9 = MinecraftInstance.mc2;
                    Intrinsics.checkExpressionValueIsNotNull(minecraft9, "");
                    NetHandlerPlayClient netHandlerPlayClient9 = minecraft9.func_147114_u();
                    if (netHandlerPlayClient9 == null) {
                        Intrinsics.throwNpe();
                    }
                    netHandlerPlayClient9.func_147297_a(new CPacketEntityAction(MinecraftInstance.mc2.field_71439_g, CPacketEntityAction.Action.START_SPRINTING));
                    Minecraft minecraft2 = MinecraftInstance.mc2;
                    Intrinsics.checkExpressionValueIsNotNull(minecraft2, "");
                    NetHandlerPlayClient netHandlerPlayClient2 = minecraft2.func_147114_u();
                    if (netHandlerPlayClient2 == null) {
                        Intrinsics.throwNpe();
                    }
                    netHandlerPlayClient2.func_147297_a(new CPacketEntityAction(MinecraftInstance.mc2.field_71439_g, CPacketEntityAction.Action.STOP_SPRINTING));
                    Minecraft minecraft3 = MinecraftInstance.mc2;
                    Intrinsics.checkExpressionValueIsNotNull(minecraft3, "");
                    NetHandlerPlayClient netHandlerPlayClient3 = minecraft3.func_147114_u();
                    if (netHandlerPlayClient3 == null) {
                        Intrinsics.throwNpe();
                    }
                    netHandlerPlayClient3.func_147297_a(new CPacketEntityAction(MinecraftInstance.mc2.field_71439_g, CPacketEntityAction.Action.START_SPRINTING));
                    Minecraft minecraft4 = MinecraftInstance.mc2;
                    Intrinsics.checkExpressionValueIsNotNull(minecraft4, "");
                    NetHandlerPlayClient netHandlerPlayClient4 = minecraft4.func_147114_u();
                    if (netHandlerPlayClient4 == null) {
                        Intrinsics.throwNpe();
                    }
                    netHandlerPlayClient4.func_147297_a(new CPacketEntityAction(MinecraftInstance.mc2.field_71439_g, CPacketEntityAction.Action.STOP_SPRINTING));
                    Minecraft minecraft5 = MinecraftInstance.mc2;
                    Intrinsics.checkExpressionValueIsNotNull(minecraft5, "");
                    NetHandlerPlayClient netHandlerPlayClient5 = minecraft5.func_147114_u();
                    if (netHandlerPlayClient5 == null) {
                        Intrinsics.throwNpe();
                    }
                    netHandlerPlayClient5.func_147297_a(new CPacketEntityAction(MinecraftInstance.mc2.field_71439_g, CPacketEntityAction.Action.START_SPRINTING));
                    Minecraft minecraft6 = MinecraftInstance.mc2;
                    Intrinsics.checkExpressionValueIsNotNull(minecraft6, "");
                    NetHandlerPlayClient netHandlerPlayClient6 = minecraft6.func_147114_u();
                    if (netHandlerPlayClient6 == null) {
                        Intrinsics.throwNpe();
                    }
                    netHandlerPlayClient6.func_147297_a(new CPacketEntityAction(MinecraftInstance.mc2.field_71439_g, CPacketEntityAction.Action.STOP_SPRINTING));
                    Minecraft minecraft7 = MinecraftInstance.mc2;
                    Intrinsics.checkExpressionValueIsNotNull(minecraft7, "");
                    NetHandlerPlayClient netHandlerPlayClient7 = minecraft7.func_147114_u();
                    if (netHandlerPlayClient7 == null) {
                        Intrinsics.throwNpe();
                    }
                    netHandlerPlayClient7.func_147297_a(new CPacketEntityAction(MinecraftInstance.mc2.field_71439_g, CPacketEntityAction.Action.START_SPRINTING));
                    IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                    if (player7 == null) {
                        Intrinsics.throwNpe();
                    }
                    player7.setSprinting(true);
                    IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                    if (player8 == null) {
                        Intrinsics.throwNpe();
                    }
                    player8.setServerSprintState(true);
                    break;
                }
            case "wtap":
                {
                    this.ticks = 0;
                    break;
                }
            case "packet":
                {
                    EntityPlayerSP entityPlayerSP6 = MinecraftInstance.mc2.field_71439_g;
                    Intrinsics.checkExpressionValueIsNotNull(entityPlayerSP6, "");

                    if (entityPlayerSP6.func_70051_ag()) {
                        EntityPlayerSP entityPlayerSP3 = MinecraftInstance.mc2.field_71439_g;
                        Intrinsics.checkExpressionValueIsNotNull(entityPlayerSP3, "");
                        entityPlayerSP3.func_70031_b(true);
                    }
                    IINetHandlerPlayClient iINetHandlerPlayClient7 = MinecraftInstance.mc.getNetHandler();
                    IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
                    if (player9 == null) {
                        Intrinsics.throwNpe();
                    }
                    iINetHandlerPlayClient7.addToSendQueue(MinecraftInstance.classProvider.createCPacketEntityAction(player9, ICPacketEntityAction.WAction.STOP_SPRINTING));
                    IINetHandlerPlayClient iINetHandlerPlayClient5 = MinecraftInstance.mc.getNetHandler();
                    IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
                    if (player10 == null) {
                        Intrinsics.throwNpe();
                    }
                    iINetHandlerPlayClient5.addToSendQueue(MinecraftInstance.classProvider.createCPacketEntityAction(player10, ICPacketEntityAction.WAction.START_SPRINTING));
                    IEntityPlayerSP player11 = MinecraftInstance.mc.getThePlayer();
                    if (player11 == null) {
                        Intrinsics.throwNpe();
                    }
                    player11.setServerSprintState(true);

                    break;
                }
            default:
                {
                    if (((mode.hashCode() == -2117036904)) || ((mode.hashCode() == -995865464))) {}

                    break;
                }
        }
        this.have.the();
        return;
    }

    @EventTarget
    public final void be() {
        this.ticks = this.ticks + 1;

        if (!ListValue.the(this.modeValue, "WTap", false, 2, null)) {
            return;
        }

        Number number = (Number) ((Value) this.wTapDelayValue).get();
        if (this.ticks <= number.intValue()) {
            MinecraftInstance.mc.getGameSettings().getKeyBindForward().setPressed(false);
            return;
        }

        Number number2 = (Number) ((Value) this.wTapDelayValue).get();
        if (this.ticks != number2.intValue() + 1) return;
        MinecraftInstance.mc.getGameSettings().getKeyBindForward().setPressed(true);
    }

    @EventTarget
    public final void and() {
        if (!ListValue.the(this.modeValue, "WTap", false, 2, null)) {
            return;
        }

        Number number = (Number) ((Value) this.wTapDelayValue).get();
        if (this.ticks <= number.intValue()) {
            MinecraftInstance.mc.getGameSettings().getKeyBindForward().setPressed(false);
            return;
        }

        Number number2 = (Number) ((Value) this.wTapDelayValue).get();
        if (this.ticks != number2.intValue() + 1) return;
        MinecraftInstance.mc.getGameSettings().getKeyBindForward().setPressed(true);
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public SuperKnockback() {
        this.hurtTimeValue = new IntegerValue("HurtTime", 10, 0, 10);
        String[] stringArray = new String[] {"ExtraPacket", "WTap", "Packet", "HuaYuTing"};

        this.modeValue = new ListValue("Mode", stringArray, "ExtraPacket");
        this.wTapDelayValue = new IntegerValue("WTapDelay", 6, 1, 10);
        this.onlyMoveValue = new BoolValue("OnlyMove", false);
        this.onlyGroundValue = new BoolValue("OnlyGround", false);
        this.delayValue = new IntegerValue("Delay", 0, 0, 500);
        this.have = new Stopwatch();
    }
}
