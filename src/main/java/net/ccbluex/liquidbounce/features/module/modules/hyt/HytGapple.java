package net.ccbluex.liquidbounce.features.module.modules.hyt;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IClassProvider;
import net.ccbluex.liquidbounce.api.enums.ItemType;
import net.ccbluex.liquidbounce.api.enums.WEnumHand;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.network.IINetHandlerPlayClient;
import net.ccbluex.liquidbounce.api.minecraft.item.IItem;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.ItemImpl;
import net.ccbluex.liquidbounce.utils.InventoryUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(name = "HytGapple", category = ModuleCategory.HYT, description = "修复版")
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class HytGapple extends Module {
    @NotNull private final ListValue modeValue;
    private final FloatValue healthValue;
    private final IntegerValue delayValue;
    private final BoolValue noAbsorptionValue;
    private final Stopwatch a;
    private int eating;

    @NotNull
    public final ListValue getModeValue() {
        return this.modeValue;
    }

    @Override
    public void onEnable() {
        this.eating = -1;
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        int intValue;
        String mode = (String) ((Value) this.modeValue).get();
        String text = mode;
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text2 = text.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        mode = text2;
        switch (mode) {
            default:
                {
                    return;
                }
            case "head":
                {
                    long l2 = ((Number) ((Value) this.delayValue).get()).intValue();

                    if (!this.a.the(l2)) {
                        return;
                    }
                    IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                    if (player == null) {
                        Intrinsics.throwNpe();
                    }

                    Number number2 = (Number) ((Value) this.healthValue).get();
                    if (!(player.getHealth() <= number2.floatValue())) {
                        return;
                    }

                    intValue = InventoryUtils.the(36, 45, MinecraftInstance.classProvider.getItemEnum(ItemType.SKULL));
                    if (intValue == -1) return;
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(intValue - 36));
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketTryUseItem(WEnumHand.OFF_HAND));
                    IINetHandlerPlayClient iINetHandlerPlayClient2 = MinecraftInstance.mc.getNetHandler();
                    IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                    if (player2 == null) {
                        Intrinsics.throwNpe();
                    }
                    iINetHandlerPlayClient2.addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(player2.getInventory().getCurrentItem()));
                    HytGapple hytGapple6 = this;
                    Stopwatch evidence3 = hytGapple6.a;
                    evidence3.the();
                    return;
                }
            case "auto":
                {
                    long l3 = ((Number) ((Value) this.delayValue).get()).intValue();

                    if (!this.a.the(l3)) return;
                    IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                    if (player3 == null) {
                        Intrinsics.throwNpe();
                    }

                    Number number3 = (Number) ((Value) this.healthValue).get();
                    if (!(player3.getHealth() <= number3.floatValue())) {
                        return;
                    }
                    this.doEat(false);

                    this.a.the();
                    return;
                }
            case "once":
                {
                    this.doEat(true);

                    ((Module) this).setState(false);
                    return;
                }
            case "legitauto":
                {
                    if (this.eating == -1) {
                        Item item = Items.field_151153_ao;
                        Intrinsics.checkExpressionValueIsNotNull(item, "");

                        IItem iItem = new ItemImpl<Item>(item);
                        intValue = InventoryUtils.the(36, 45, iItem);
                        if (intValue == -1) {
                            return;
                        }
                    } else {
                        if (this.eating <= 35) return;
                        IINetHandlerPlayClient iINetHandlerPlayClient3 = MinecraftInstance.mc.getNetHandler();
                        IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                        if (player4 == null) {
                            Intrinsics.throwNpe();
                        }
                        iINetHandlerPlayClient3.addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(player4.getInventory().getCurrentItem()));

                        this.a.the();
                        return;
                    }
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(intValue - 36));
                    MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerBlockPlacement(WEnumHand.MAIN_HAND));
                    this.eating = 0;
                    return;
                }
        }
    }

    private final void doEat(boolean flag) {
        if ((Boolean) this.noAbsorptionValue.get() && !flag) {
            EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
            Intrinsics.checkExpressionValueIsNotNull(player, "");

            if ((float) Math.round(player.func_110139_bj() * 10.0D / 10.0F) > 0) {
                return;
            }
        }

        Item field_151153_ao = Items.field_151153_ao;
        Intrinsics.checkExpressionValueIsNotNull(Items.field_151153_ao, "");

        byte byteValue = 45;
        byte byteValue2 = 36;

        IItem iItem = new ItemImpl<>(field_151153_ao);
        int intValue = InventoryUtils.the(byteValue2, byteValue, iItem);
        if (intValue != -1) {
            IINetHandlerPlayClient netHandler = MinecraftInstance.mc.getNetHandler();

            netHandler.addToSendQueue(MinecraftInstance.classProvider.createCPacketHeldItemChange(intValue - 36));
            MinecraftInstance.mc.getNetHandler().addToSendQueue(MinecraftInstance.classProvider.createCPacketPlayerBlockPlacement(WEnumHand.MAIN_HAND));

            byte byteValue3 = 35;

            int intValue2;
            intValue2 = 0;

            for (byte byteValue4 = byteValue3; intValue2 < byteValue4; intValue2++) {

                while (true) {
                    netHandler = MinecraftInstance.mc.getNetHandler();
                    IClassProvider classProvider = MinecraftInstance.classProvider;
                    IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                    if (player2 == null) {
                        Intrinsics.throwNpe();
                    }

                    netHandler.addToSendQueue(classProvider.createCPacketPlayer(player2.getOnGround()));

                    break;
                }
            }

            netHandler = MinecraftInstance.mc.getNetHandler();
            IClassProvider classProvider2 = MinecraftInstance.classProvider;
            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
            if (player3 == null) {
                Intrinsics.throwNpe();
            }

            netHandler.addToSendQueue(classProvider2.createCPacketHeldItemChange(player3.getInventory().getCurrentItem()));
        }
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    public HytGapple() {
        String[] stringArray = new String[] {"Auto", "LegitAuto", "Once", "Head"};

        this.modeValue = new ListValue("Mode", stringArray, "Once");
        this.healthValue = new FloatValue("Health", 10.0F, 1.0f, 20.0F);
        this.delayValue = new IntegerValue("Delay", 150, 0, 1000);
        this.noAbsorptionValue = new BoolValue("NoAbsorption", true);
        this.a = new Stopwatch();
        this.eating = -1;
    }
}
