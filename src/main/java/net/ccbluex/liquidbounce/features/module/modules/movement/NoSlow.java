package net.ccbluex.liquidbounce.features.module.modules.movement;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.EnumFacingType;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerBlockPlacement;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging.WAction;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerTryToUseItem;
import net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos.Companion;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventState;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MotionEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.SlowDownEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.utils.PacketUtils;
import net.ccbluex.liquidbounce.utils.misc.RandomUtils;
import net.ccbluex.liquidbounce.utils.render.FirstPersonArmTransform;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.item.ItemSword;
import net.minecraft.network.Packet;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.play.client.CPacketAnimation;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketHeldItemChange;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "NoSlow", category = ModuleCategory.MOVEMENT, description = "Bypass")
public final class NoSlow extends Module {
    private final ListValue modeValue;
    private final FloatValue blockForwardMultiplierValue;
    private final FloatValue blockStrafeMultiplierValue;
    private final FloatValue consumeForwardMultiplierValue;
    private final FloatValue consumeStrafeMultiplierValue;
    private final FloatValue bowForwardMultiplierValue;
    private final FloatValue bowStrafeMultiplierValue;
    private final BoolValue customOnGroundValue;
    private final IntegerValue customDelayValue;
    private final BoolValue debugValue;
    @NotNull private final BoolValue rendererValue;
    @NotNull private final BoolValue soulsandValue;
    @NotNull private final Stopwatch you;
    private final Stopwatch he;
    private boolean with;
    private final Stopwatch on;
    private boolean recoveredField_ff20985d518a;
    private LinkedList<Packet<INetHandlerPlayServer>> packetBuf;
    private boolean recoveredField_ea994f04dc20;
    private boolean they;
    private boolean at;
    private final KillAura killAura;

    @NotNull
    public final BoolValue getRendererValue() {
        return this.rendererValue;
    }

    @NotNull
    public final BoolValue getSoulsandValue() {
        return this.soulsandValue;
    }

    @NotNull
    public final Stopwatch and() {
        return this.you;
    }

    public final boolean of() {
        Boolean flag = FirstPersonArmTransform.the;
        Intrinsics.checkExpressionValueIsNotNull(flag, "");

        if (!!((flag))) return true;

        return this.killAura.you();
    }

    public final boolean fuckKotline(int intValue) {
        return intValue == 1;
    }

    private final boolean be(MotionEvent motionEvent) {
        return motionEvent.be() == EventState.PRE;
    }

    private final boolean and(MotionEvent motionEvent) {
        return motionEvent.be() == EventState.POST;
    }

    private final boolean a() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        if (!player.isUsingItem()) {
            LiquidBounce he2 = LiquidBounce.INSTANCE;
            Class<KillAura> type = KillAura.class;

            Module module2 = he2.getModuleManager().getModule(type);
            if (module2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
            }

            if (!((KillAura) module2).you()) {
                return false;
            }
        }
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        if (player2.getHeldItem() == null) {
            return false;
        }
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }
        IItemStack iItemStack = player3.getHeldItem();
        if (iItemStack == null) {
            Intrinsics.throwNpe();
        }

        return iItemStack.getItem() instanceof ItemSword;
    }

    @Override
    public void onDisable() {
        this.he.the();

        this.on.the();

        this.with = false;

        this.recoveredField_ff20985d518a = false;

        this.packetBuf.clear();

        this.recoveredField_ea994f04dc20 = false;

        this.they = false;
    }

    private final void sendPacket(
            MotionEvent motionEvent,
            boolean flag,
            boolean flag2,
            boolean flag3,
            long longValue,
            boolean flag4,
            boolean flag5) {
        byte byteValue = -1;

        Module killAuraModule = LiquidBounce.INSTANCE.getModuleManager().getModule(KillAura.class);
        if (killAuraModule == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
        }

        KillAura killAuraModule2 = (KillAura) killAuraModule;
        IClassProvider classProvider = MinecraftInstance.classProvider;
        WAction wAction = WAction.RELEASE_USE_ITEM;
        WBlockPos blockPos = new WBlockPos((int) byteValue, (int) byteValue, (int) byteValue);
        if (EnumFacing.DOWN == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing");
        }

        IPacket packet = classProvider.createCPacketPlayerDigging(wAction, blockPos, (IEnumFacing)(Object) EnumFacing.DOWN);
        ICPacketPlayerTryToUseItem icPacketPlayerTryToUseItem = MinecraftInstance.classProvider.createCPacketPlayerBlockPlacement(WEnumHand.MAIN_HAND);
        IClassProvider classProvider2 = MinecraftInstance.classProvider;
        WBlockPos blockPos2 = new WBlockPos((int) byteValue, (int) byteValue, (int) byteValue);
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        ICPacketPlayerBlockPlacement icPacketPlayerBlockPlacement;

        icPacketPlayerBlockPlacement =
                classProvider2.createCPacketPlayerBlockPlacement(blockPos2, 255, (IItemStack)(Object) player.getInventory().getCurrentItem(), 0.0F, 0.0F, 0.0F);
        if (flag4) {
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }

            if (!player2.getOnGround()) {
                return;
            }
        }

        if (flag && this.be(motionEvent)) {
            if (flag3 && this.he.the(longValue)) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(packet);

            } else {
                if (!flag3) {
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(packet);
                }
            }
        }

        if (flag2 && this.and(motionEvent)) {

            if (flag3 && this.he.the(longValue) && !flag5) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(icPacketPlayerTryToUseItem);

                this.he.the();
                return;
            }

            if (!flag3 && !flag5) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(icPacketPlayerTryToUseItem);
                return;
            }

            if (flag5) {
                MinecraftInstance.mc.getNetHandler().addToSendQueue(icPacketPlayerBlockPlacement);
            }
        }
    }

    static void the(
            NoSlow noSlow,
            MotionEvent motionEvent,
            boolean flag,
            boolean flag2,
            boolean flag3,
            long l,
            boolean flag4,
            boolean flag5,
            int intValue,
            Object value) {
        if ((intValue & 0x40) != 0) {
            flag5 = false;
        }
        noSlow.sendPacket(motionEvent, flag, flag2, flag3, l, flag4, flag5);
    }

    @EventTarget
    public final void onMotion(@NotNull MotionEvent motionEvent) {

        byte byteValue = 3;
        String text;
        byte byteValue2 = -1;
        Intrinsics.checkParameterIsNotNull(motionEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }

            this.fuckKotline(player2.getTicksExisted() & 1);
            player.getHeldItem();
            if (!(MovementUtils.of() && (player.isBlocking() || player.isUsingItem()))) {
                if (!MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().isKeyDown()) {
                    return;
                }

                IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                if (player3 == null) {
                    Intrinsics.throwNpe();
                }

                if (player3.getHeldItem() == null) {
                    return;
                }

                IClassProvider classProvider = MinecraftInstance.classProvider;
                player2 = MinecraftInstance.mc.getThePlayer();
                if (player2 == null) {
                    Intrinsics.throwNpe();
                }

                IItemStack itemStack2 = player2.getHeldItem();
                if (itemStack2 == null) {
                    Intrinsics.throwNpe();
                }

                if (!classProvider.isItemSword(itemStack2.getItem())) {
                    return;
                }
            }

            if ((Boolean) this.debugValue.get()) {
                ClientUtils.displayChatMessage("NoSlow -> " + String.valueOf(RandomUtils.nextInt(-9999, 9999)));
            }

            String mode = (String) this.modeValue.get();

            if (mode == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            text = mode.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            mode = text;

            switch (mode) {
                case "grimbasic":
                    {
                        if (motionEvent.be() == EventState.PRE) {
                            IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();
                            Companion Companion2 = WBlockPos.Companion;
                            netHandler.addToSendQueue(
                                    MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                            WAction.RELEASE_USE_ITEM,
                                            Companion2.getORIGIN(),
                                            MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                        } else {
                            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerBlockPlacement(WEnumHand.MAIN_HAND));
                        }
                    }
                    break;
                case "hytlatest":
                    {
                        if (isHytConsumable(motionEvent)) {

                            IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                            if (player7 == null) {
                                Intrinsics.throwNpe();
                            }

                            if (player7.isUsingItem()) {
                                IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                                if (player8 == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (player8.getItemInUseCount() >= 1) {
                                    Minecraft mc2 = MinecraftInstance.mc2;
                                    Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc2, "");
                                    NetHandlerPlayClient netHandlerPlayClient = mc2.func_147114_u();
                                    if (netHandlerPlayClient == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    int field_70461_c = MinecraftInstance.mc2.field_71439_g.field_71071_by.field_70461_c + 1;

                                    netHandlerPlayClient.func_147297_a(new CPacketHeldItemChange(field_70461_c % 9));
                                    Minecraft mc22 = MinecraftInstance.mc2;
                                    Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc2, "");
                                    NetHandlerPlayClient netHandlerPlayClient2 = mc22.func_147114_u();
                                    if (netHandlerPlayClient2 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    netHandlerPlayClient2.func_147297_a(new CPacketHeldItemChange(MinecraftInstance.mc2.field_71439_g.field_71071_by.field_70461_c));
                                }
                            }
                        }

                        IClassProvider classProvider4 = MinecraftInstance.classProvider;
                        player2 = MinecraftInstance.mc.getThePlayer();
                        if (player2 == null) {
                            Intrinsics.throwNpe();
                        }

                        IItemStack itemStack6 = player2.getHeldItem();
                        if ((classProvider4.isItemSword(itemStack6 != null ? itemStack6.getItem() : null)
                                        || MinecraftInstance.mc.getGameSettings().getKeyBindUseItem().isKeyDown())
                                && motionEvent.be() == EventState.PRE) {
                            IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
                            if (player9 == null) {
                                Intrinsics.throwNpe();
                            }

                            if (!player9.getOnGround()) {
                                Minecraft mc23 = MinecraftInstance.mc2;
                                Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc2, "");
                                NetHandlerPlayClient netHandlerPlayClient3 = mc23.func_147114_u();
                                if (netHandlerPlayClient3 == null) {
                                    Intrinsics.throwNpe();
                                }

                                int field_70461_c2 = MinecraftInstance.mc2.field_71439_g.field_71071_by.field_70461_c + 1;

                                netHandlerPlayClient3.func_147297_a(new CPacketHeldItemChange(field_70461_c2 % 9));
                                Minecraft mc24 = MinecraftInstance.mc2;
                                Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc2, "");
                                NetHandlerPlayClient netHandlerPlayClient4 = mc24.func_147114_u();
                                if (netHandlerPlayClient4 == null) {
                                    Intrinsics.throwNpe();
                                }

                                netHandlerPlayClient4.func_147297_a(new CPacketHeldItemChange(MinecraftInstance.mc2.field_71439_g.field_71071_by.field_70461_c));
                            } else {
                                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                                MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                                                WAction.RELEASE_USE_ITEM,
                                                                new WBlockPos((int) byteValue2, (int) byteValue2, (int) byteValue2),
                                                                MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                            }
                        }
                    }
                    break;
                case "vanilla":
                    {
                        IEntityPlayerSP player10 = MinecraftInstance.mc.getThePlayer();
                        if (player10 == null) {
                            Intrinsics.throwNpe();
                        }

                        player2 = MinecraftInstance.mc.getThePlayer();
                        if (player2 == null) {
                            Intrinsics.throwNpe();
                        }

                        player10.setMotionX(player2.getMotionX());
                        IEntityPlayerSP player11 = MinecraftInstance.mc.getThePlayer();
                        if (player11 == null) {
                            Intrinsics.throwNpe();
                        }

                        player2 = MinecraftInstance.mc.getThePlayer();
                        if (player2 == null) {
                            Intrinsics.throwNpe();
                        }

                        player11.setMotionY(player2.getMotionY());
                        IEntityPlayerSP player12 = MinecraftInstance.mc.getThePlayer();
                        if (player12 == null) {
                            Intrinsics.throwNpe();
                        }

                        player2 = MinecraftInstance.mc.getThePlayer();
                        if (player2 == null) {
                            Intrinsics.throwNpe();
                        }

                        player12.setMotionZ(player2.getMotionZ());
                    }
                    break;
                case "aac5":
                    {
                        IEntityPlayerSP player13 = MinecraftInstance.mc.getThePlayer();
                        if (player13 == null) {
                            Intrinsics.throwNpe();
                        }

                        if (!player13.isUsingItem()) {
                            IEntityPlayerSP player14 = MinecraftInstance.mc.getThePlayer();
                            if (player14 == null) {
                                Intrinsics.throwNpe();
                            }

                            if (!player14.isBlocking() && !this.of()) {
                                return;
                            }
                        }

                        IINetHandlerPlayClient netHandler2 = MinecraftInstance.mc.getNetHandler();
                        player2 = MinecraftInstance.mc.getThePlayer();
                        if (player2 == null) {
                            Intrinsics.throwNpe();
                        }

                        player2.getInventory().getCurrentItemInHand();
                        WEnumHand wEnumHand = WEnumHand.MAIN_HAND;
                        IINetHandlerPlayClient iiNetHandlerPlayClient = netHandler2;

                        IPacket packet = WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand);
                        iiNetHandlerPlayClient.addToSendQueue(packet);
                        IINetHandlerPlayClient netHandler3 = MinecraftInstance.mc.getNetHandler();
                        player2 = MinecraftInstance.mc.getThePlayer();
                        if (player2 == null) {
                            Intrinsics.throwNpe();
                        }

                        player2.getInventory().getCurrentItemInHand();
                        wEnumHand = WEnumHand.OFF_HAND;
                        iiNetHandlerPlayClient = netHandler3;

                        packet = WrapperImpl.INSTANCE.getClassProvider().createCPacketTryUseItem(wEnumHand);
                        iiNetHandlerPlayClient.addToSendQueue(packet);
                    }
                    break;
                case "aac":
                    {
                        IEntityPlayerSP player15 = MinecraftInstance.mc.getThePlayer();
                        if (player15 == null) {
                            Intrinsics.throwNpe();
                        }

                        if (player15.getTicksExisted() % byteValue != 0) {
                            the(this, motionEvent, false, true, false, 0L, false, false, 64, null);
                        } else {
                            the(this, motionEvent, true, false, false, 0L, false, false, 64, null);
                        }
                    }
                    break;
                case "grimtest":
                    {
                        IEntityPlayerSP player16 = MinecraftInstance.mc.getThePlayer();
                        if (player16 == null) {
                            Intrinsics.throwNpe();
                        }

                        IItemStack itemStack9 = player16.getHeldItem();
                        IItem item = itemStack9 != null ? itemStack9.getItem() : null;
                        if (motionEvent.be() == EventState.PRE
                                        && MinecraftInstance.classProvider.isItemFood(item)
                                || MinecraftInstance.classProvider.isItemPotion(item)
                                || MinecraftInstance.classProvider.isItemBucketMilk(item)) {
                            IEntityPlayerSP player17 = MinecraftInstance.mc.getThePlayer();
                            if (player17 == null) {
                                Intrinsics.throwNpe();
                            }

                            int currentItem = player17.getInventory().getCurrentItem();
                            byte byteValue3 = currentItem != 0 ? byteValue2 : 1;
                            PacketUtils.be(new CPacketHeldItemChange(currentItem + byteValue3));
                            PacketUtils.be(new CPacketHeldItemChange(currentItem));
                        }
                    }
                    break;
                case "custom":
                    {
                        long longValue = ((Number) this.customDelayValue.get()).intValue();

                        Boolean customOnGround = (Boolean) this.customOnGroundValue.get();
                        the(this, motionEvent, true, true, true, longValue, customOnGround, false, 64, null);
                    }
                    break;
                case "grimac":
                    {
                        if (isHytConsumable(motionEvent)) {

                            IEntityPlayerSP player21 = MinecraftInstance.mc.getThePlayer();
                            if (player21 == null) {
                                Intrinsics.throwNpe();
                            }

                            if (player21.isUsingItem()) {
                                IEntityPlayerSP player22 = MinecraftInstance.mc.getThePlayer();
                                if (player22 == null) {
                                    Intrinsics.throwNpe();
                                }

                                if (player22.getItemInUseCount() >= 1) {
                                    Minecraft mc25 = MinecraftInstance.mc2;
                                    Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc2, "");
                                    NetHandlerPlayClient netHandlerPlayClient5 = mc25.func_147114_u();
                                    if (netHandlerPlayClient5 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    int field_70461_c3 = MinecraftInstance.mc2.field_71439_g.field_71071_by.field_70461_c + 1;

                                    netHandlerPlayClient5.func_147297_a(new CPacketHeldItemChange(field_70461_c3 % 9));
                                    Minecraft mc26 = MinecraftInstance.mc2;
                                    Intrinsics.checkExpressionValueIsNotNull(MinecraftInstance.mc2, "");
                                    NetHandlerPlayClient netHandlerPlayClient6 = mc26.func_147114_u();
                                    if (netHandlerPlayClient6 == null) {
                                        Intrinsics.throwNpe();
                                    }

                                    netHandlerPlayClient6.func_147297_a(new CPacketHeldItemChange(MinecraftInstance.mc2.field_71439_g.field_71071_by.field_70461_c));
                                }
                            }
                        }

                        if (motionEvent.be() == EventState.PRE) {
                            IClassProvider classProvider7 = MinecraftInstance.classProvider;
                            player2 = MinecraftInstance.mc.getThePlayer();
                            if (player2 == null) {
                                Intrinsics.throwNpe();
                            }

                            IItemStack itemStack13 = player2.getHeldItem();
                            if (itemStack13 == null) {
                                Intrinsics.throwNpe();
                            }

                            if (classProvider7.isItemSword(itemStack13.getItem())) {
                                IINetHandlerPlayClient netHandler4 = MinecraftInstance.mc.getNetHandler();
                                Companion Companion3 = WBlockPos.Companion;
                                netHandler4.addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                                WAction.RELEASE_USE_ITEM,
                                                Companion3.getORIGIN(),
                                                MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                            }
                        }
                    }
                    break;
                case "hauyuting":
                    if (motionEvent.be() == EventState.PRE) {
                        IINetHandlerPlayClient netHandler5 = MinecraftInstance.mc.getNetHandler();
                        Companion Companion4 = WBlockPos.Companion;
                        netHandler5.addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                        WAction.RELEASE_USE_ITEM,
                                        Companion4.getORIGIN(),
                                        MinecraftInstance.classProvider.getEnumFacing(EnumFacingType.DOWN)));
                    }
            }
        }
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {

        Object t;
        int intValue;

        intValue = 2;
        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        t = ((PacketImpl) packetEvent.getPacket()).getWrapped();
        if (!ListValue.the(this.modeValue, "Matrix", false, intValue, null)) {
            if (ListValue.the(this.modeValue, "Vulcan", false, intValue, null)
                    && this.recoveredField_ea994f04dc20) {
                if (!(!(t instanceof CPacketPlayerDigging)
                                && !(t instanceof CPacketPlayerTryUseItem)
                        || !this.a())) {

                    ((CancellableEvent) packetEvent).be();
                }
                ((CancellableEvent) packetEvent).be();
                return;
            }
        } else {
            if (!(!(t instanceof CPacketPlayerDigging) && !(t instanceof CPacketPlayerTryUseItem)
                    || !this.a())) {

                ((CancellableEvent) packetEvent).be();
            }
            ((CancellableEvent) packetEvent).be();
            return;
        }

        if (!(t instanceof CPacketPlayer
                        || t instanceof CPacketAnimation
                        || t instanceof CPacketEntityAction
                        || t instanceof CPacketUseEntity
                        || t instanceof CPacketPlayerDigging)
                && !(t instanceof CPacketPlayerTryUseItem)) {
            return;
        }

        if (ListValue.the(this.modeValue, "Vulcan", false, intValue, null)
                && this.they
                && t instanceof CPacketPlayer) {
            this.they = false;
            return;
        }

        this.packetBuf.add((Packet<INetHandlerPlayServer>) t);
    }

    @EventTarget
    public final void onUpdate(@NotNull UpdateEvent updateEvent) {
        int intValue;
        int intValue2;

        intValue2 = 2;
        intValue = -1;
        Intrinsics.checkParameterIsNotNull(updateEvent, "");
        if (!ListValue.the(this.modeValue, "Matrix", false, intValue2, null)
                && !ListValue.the(this.modeValue, "Vulcan", false, intValue2, null)) {
            return;
        }
        if (!this.at && !this.a()) {
            return;
        }
        if (this.on.the(230L) && this.recoveredField_ea994f04dc20) {
            this.recoveredField_ea994f04dc20 = false;
            EnumFacing enumFacing = EnumFacing.DOWN;
            if (enumFacing == null) {
                throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.api.minecraft.util.IEnumFacing");
            }
            MinecraftInstance.mc.getNetHandler().addToSendQueue(
                            MinecraftInstance.classProvider.createCPacketPlayerDigging(
                                    ICPacketPlayerDigging.WAction.RELEASE_USE_ITEM,
                                    new WBlockPos(intValue, intValue, intValue),
                                    (IEnumFacing) ((Object) enumFacing)));
            Collection collection = this.packetBuf;
            if (!collection.isEmpty()) {
                int intValue3 = 0;
                Iterator iterator2 = this.packetBuf.iterator();
                while (true) {
                    Packet packet;

                    if (!iterator2.hasNext()) {
                        this.packetBuf.clear();
                        break;
                    }
                    packet = (Packet) iterator2.next();

                    if (packet instanceof CPacketPlayer) {
                        intValue3 = 1;
                    }

                    if (!(!(packet instanceof CPacketPlayer)
                                    && !(packet instanceof CPacketAnimation))
                            && intValue3 == 0) {
                        continue;
                    }
                    Packet packet2 = packet;
                    Intrinsics.checkExpressionValueIsNotNull(packet2, "");
                    PacketUtils.be(packet2);
                }
            }
        }

        if (this.recoveredField_ea994f04dc20) {
            return;
        }

        this.at = this.a();
        if (!this.a()) {
            return;
        }
        IINetHandlerPlayClient iINetHandlerPlayClient = MinecraftInstance.mc.getNetHandler();
        WBlockPos blockPos = new WBlockPos(intValue, intValue, intValue);
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        iINetHandlerPlayClient.addToSendQueue(
                MinecraftInstance.classProvider.createCPacketPlayerBlockPlacement(
                        blockPos,
                        255,
                        (IItemStack)
                                ((Object) Integer.valueOf(player.getInventory().getCurrentItem())),
                        0.0f,
                        0.0f,
                        0.0f));

        this.recoveredField_ea994f04dc20 = true;

        this.they = ListValue.the(this.modeValue, "Vulcan", false, intValue2, null);

        this.on.the();
    }

    @EventTarget
    public final void onSlowDown(@NotNull SlowDownEvent slowDownEvent) {
        Intrinsics.checkParameterIsNotNull(slowDownEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        IItemStack iItemStack = player.getHeldItem();
        IItem iItem = iItemStack != null ? iItemStack.getItem() : null;

        slowDownEvent.be(this.getMultiplier(iItem, true));

        slowDownEvent.the(this.getMultiplier(iItem, false));
    }

    private final float getMultiplier(IItem iItem, boolean flag) {
        float f;

        if (!MinecraftInstance.classProvider.isItemFood(iItem)
                && !MinecraftInstance.classProvider.isItemPotion(iItem)
                && !(MinecraftInstance.classProvider.isItemBucketMilk(iItem)
                        && (flag ? 1 : 0) >= 0)) {
            if (MinecraftInstance.classProvider.isItemSword(iItem)) {
                if (flag) {
                    f = ((Number) ((Value) this.blockForwardMultiplierValue).get()).floatValue();
                    return f;
                }

            } else {
                if (!MinecraftInstance.classProvider.isItemBow(iItem)) {
                    f = 0.2F;
                    return f;
                }
                if (!flag) {
                    f = ((Number) ((Value) this.bowStrafeMultiplierValue).get()).floatValue();
                    return f;
                }
                f = ((Number) ((Value) this.bowForwardMultiplierValue).get()).floatValue();
                return f;
            }
        } else {
            if (!flag) {
                f = ((Number) ((Value) this.consumeStrafeMultiplierValue).get()).floatValue();
                return f;
            }
            f = ((Number) ((Value) this.consumeForwardMultiplierValue).get()).floatValue();
            return f;
        }

        f = ((Number) ((Value) this.blockStrafeMultiplierValue).get()).floatValue();
        return f;
    }

    @Override
    @Nullable
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public NoSlow() {
        String[] stringArray =
                new String[] {
                    "None",
                    "HYTLatest",
                    "GrimAC",
                    "GrimBasic",
                    "GrimTest",
                    "HuaYuTing",
                    "Vanilla",
                    "NoPacket",
                    "AAC",
                    "AAC5",
                    "Matrix",
                    "Vulcan",
                    "Custom"
                };

        this.modeValue = new ListValue("PacketMode", stringArray, "None");
        this.blockForwardMultiplierValue = new FloatValue("BlockForwardMultiplier", 1.0f, 0.2F, 1.0f);
        this.blockStrafeMultiplierValue = new FloatValue("BlockStrafeMultiplier", 1.0f, 0.2F, 1.0f);
        this.consumeForwardMultiplierValue = new FloatValue("ConsumeForwardMultiplier", 1.0f, 0.2F, 1.0f);
        this.consumeStrafeMultiplierValue = new FloatValue("ConsumeStrafeMultiplier", 1.0f, 0.2F, 1.0f);
        this.bowForwardMultiplierValue = new FloatValue("BowForwardMultiplier", 1.0f, 0.2F, 1.0f);
        this.bowStrafeMultiplierValue = new FloatValue("BowStrafeMultiplier", 1.0f, 0.2F, 1.0f);
        this.customOnGroundValue = new BoolValue("CustomOnGround", false);
        this.customDelayValue = new IntegerValue("CustomDelay", 60, 10, 200);
        this.debugValue = new BoolValue("Debug", false);
        this.rendererValue = new BoolValue("Renderer", true);
        this.soulsandValue = new BoolValue("Soulsand", true);
        this.you = new Stopwatch();
        this.he = new Stopwatch();
        this.on = new Stopwatch();
        this.packetBuf = new LinkedList();
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<KillAura> type = KillAura.class;

        Module module2 = he2.getModuleManager().getModule(type);
        if (module2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
        }
        this.killAura = (KillAura) module2;
    }

    private boolean isHytConsumable(MotionEvent motionEvent) {
        IEntityPlayerSP player2;
        if (motionEvent.be() == EventState.PRE) {

            IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
            if (player4 == null) {
                Intrinsics.throwNpe();
            }

            if (player4.getItemInUse() != null) {

                IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                if (player5 == null) {
                    Intrinsics.throwNpe();
                }

                IItemStack itemStack3 = player5.getItemInUse();
                if (itemStack3 == null) {
                    Intrinsics.throwNpe();
                }

                if (itemStack3.getItem() != null) {

                    IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                    if (player6 == null) {
                        Intrinsics.throwNpe();
                    }

                    if (!player6.isBlocking()) {

                        IClassProvider classProvider2 = MinecraftInstance.classProvider;
                        player2 = MinecraftInstance.mc.getThePlayer();
                        if (player2 == null) {
                            Intrinsics.throwNpe();
                        }

                        IItemStack itemStack4 = player2.getHeldItem();
                        if (itemStack4 == null) {
                            Intrinsics.throwNpe();
                        }

                        if (classProvider2.isItemFood(itemStack4.getItem())) {

                            return true;
                        }
                    }
                }
            }
        }

        IClassProvider classProvider3 = MinecraftInstance.classProvider;
        player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }

        IItemStack itemStack5 = player2.getHeldItem();
        if (itemStack5 == null) {
            Intrinsics.throwNpe();
        }

        return (classProvider3.isItemPotion(itemStack5.getItem()));
    }
}
